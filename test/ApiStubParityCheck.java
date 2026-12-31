import java.io.InputStream;
import java.util.Enumeration;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/**
 * Verifies 100% public binary compatibility between tangyuan-api-1.3.jar and the
 * tangyuan/api/*.class surface inside a runtime tangyuan-*.jar, AND verifies that
 * tangyuan-api-1.3.jar contains zero references to any internal non-tangyuan.api package.
 */
public final class ApiStubParityCheck {
    private static Map<String, ClassNode> readApiClasses(String jarPath) throws Exception {
        Map<String, ClassNode> map = new TreeMap<>();
        try (JarFile jf = new JarFile(jarPath)) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry je = en.nextElement();
                String name = je.getName();
                if (!name.startsWith("tangyuan/api/") || !name.endsWith(".class")) {
                    continue;
                }
                try (InputStream in = jf.getInputStream(je)) {
                    ClassReader cr = new ClassReader(in.readAllBytes());
                    ClassNode cn = new ClassNode(Opcodes.ASM9);
                    cr.accept(cn, 0);
                    map.put(cn.name, cn);
                }
            }
        }
        return map;
    }

    private static void checkNoInternalRef(String ctx, String text) {
        if (text == null) return;
        int idx = 0;
        while ((idx = text.indexOf("tangyuan/", idx)) >= 0) {
            if (!text.startsWith("tangyuan/api/", idx)) {
                throw new AssertionError("Forbidden internal reference in " + ctx + ": " + text);
            }
            idx += "tangyuan/api/".length();
        }
    }

    private static void auditZeroInternalRefs(ClassNode cn) {
        checkNoInternalRef(cn.name + " super", cn.superName);
        if (cn.interfaces != null) {
            for (String i : cn.interfaces) checkNoInternalRef(cn.name + " iface", i);
        }
        if (cn.fields != null) {
            for (FieldNode f : cn.fields) {
                checkNoInternalRef(cn.name + "." + f.name + " desc", f.desc);
                checkNoInternalRef(cn.name + "." + f.name + " sig", f.signature);
            }
        }
        if (cn.methods != null) {
            for (MethodNode m : cn.methods) {
                String mc = cn.name + "." + m.name + m.desc;
                checkNoInternalRef(mc + " desc", m.desc);
                checkNoInternalRef(mc + " sig", m.signature);
                if (m.instructions != null) {
                    for (AbstractInsnNode insn : m.instructions) {
                        if (insn instanceof TypeInsnNode ti) {
                            checkNoInternalRef(mc, ti.desc);
                        } else if (insn instanceof FieldInsnNode fi) {
                            checkNoInternalRef(mc, fi.owner);
                            checkNoInternalRef(mc, fi.desc);
                        } else if (insn instanceof MethodInsnNode mi) {
                            checkNoInternalRef(mc, mi.owner);
                            checkNoInternalRef(mc, mi.desc);
                        } else if (insn instanceof InvokeDynamicInsnNode idi) {
                            checkNoInternalRef(mc, idi.desc);
                            if (idi.bsm != null) {
                                checkNoInternalRef(mc, idi.bsm.getOwner());
                                checkNoInternalRef(mc, idi.bsm.getDesc());
                            }
                        } else if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof org.objectweb.asm.Type t) {
                            checkNoInternalRef(mc, t.getDescriptor());
                        }
                    }
                }
            }
        }
    }

    private static Map<String, String> publicFields(ClassNode cn) {
        Map<String, String> out = new TreeMap<>();
        if (cn.fields == null) return out;
        for (FieldNode f : cn.fields) {
            if ((f.access & Opcodes.ACC_PUBLIC) != 0) {
                out.put(f.name + ":" + f.desc, f.access + "|" + Objects.toString(f.value, "<none>"));
            }
        }
        return out;
    }

    private static Set<String> publicMethods(ClassNode cn) {
        Set<String> out = new TreeSet<>();
        if (cn.methods == null) return out;
        for (MethodNode m : cn.methods) {
            if ((m.access & Opcodes.ACC_PUBLIC) != 0) {
                int sigFlags = m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_FINAL | Opcodes.ACC_ABSTRACT | Opcodes.ACC_VARARGS);
                out.add(m.name + m.desc + "#" + sigFlags);
            }
        }
        return out;
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            throw new IllegalArgumentException("Usage: ApiStubParityCheck <tangyuan-api.jar> <tangyuan-runtime.jar>");
        }
        Map<String, ClassNode> stubMap = readApiClasses(args[0]);
        Map<String, ClassNode> rtMap = readApiClasses(args[1]);

        if (stubMap.isEmpty()) throw new AssertionError("No tangyuan/api classes in stub jar");
        if (!stubMap.keySet().equals(rtMap.keySet())) {
            throw new AssertionError("API class set mismatch!\n  stub=" + stubMap.keySet() + "\n  runtime=" + rtMap.keySet());
        }

        int totalFields = 0;
        int totalMethods = 0;
        for (Map.Entry<String, ClassNode> e : stubMap.entrySet()) {
            String name = e.getKey();
            ClassNode stub = e.getValue();
            ClassNode rt = rtMap.get(name);

            auditZeroInternalRefs(stub);

            if ((stub.access & ~Opcodes.ACC_SUPER) != (rt.access & ~Opcodes.ACC_SUPER)) {
                throw new AssertionError("Class access mismatch for " + name + ": stub=" + stub.access + " rt=" + rt.access);
            }
            if (!Objects.equals(stub.superName, rt.superName)) {
                throw new AssertionError("Superclass mismatch for " + name + ": stub=" + stub.superName + " rt=" + rt.superName);
            }
            if (!new TreeSet<>(stub.interfaces).equals(new TreeSet<>(rt.interfaces))) {
                throw new AssertionError("Interfaces mismatch for " + name + ": stub=" + stub.interfaces + " rt=" + rt.interfaces);
            }

            Map<String, String> sf = publicFields(stub);
            Map<String, String> rf = publicFields(rt);
            if (!sf.equals(rf)) {
                throw new AssertionError("Public fields mismatch for " + name + ":\n  stub=" + sf + "\n  rt=" + rf);
            }
            totalFields += sf.size();

            Set<String> sm = publicMethods(stub);
            Set<String> rm = publicMethods(rt);
            if (!sm.equals(rm)) {
                throw new AssertionError("Public methods mismatch for " + name + ":\n  stub=" + sm + "\n  rt=" + rm);
            }
            totalMethods += sm.size();
        }

        System.out.println("ApiStubParityCheck PASSED: " + stubMap.size() + " classes, "
                + totalFields + " public fields/constants, "
                + totalMethods + " public methods/ctors match 100%, 0 internal refs");
    }
}
