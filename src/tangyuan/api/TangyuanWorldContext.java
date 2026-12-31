package tangyuan.api;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;

/**
 * Shared world render context (compileOnly MIT API stub).
 * Runtime implementation is provided by the Tangyuan mod jar.
 */
public final class TangyuanWorldContext {
    private TangyuanWorldContext() {
    }

    public static boolean isWorldActive() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isMainBufferSource(MultiBufferSource bs) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static long frameId() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Monotonic Main Pass frame counter (not incremented by Shadow Pass). */
    public static long mainFrameId() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static Matrix4f projectionMatrix() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static Matrix4f viewMatrix() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static Matrix4f viewProjMatrix() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static PassKind passKind() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isShadowPass() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isInShadowPassScope() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isShaderPackActive() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isSeparateEntityDrawsActive() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isShaderInstancingActive() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static double cameraX() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static double cameraY() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static double cameraZ() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static float cameraYaw() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static float cameraPitch() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean hasWorldFrustum() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isWorldBoxVisible(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static RenderType resolveRenderType(VertexConsumer consumer) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Unwraps Oculus/Iris wrapper RenderTypes for classification while keeping the original as batch key. */
    public static RenderType unwrapRenderType(RenderType rt) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void computeModelViewPose(PoseStack.Pose pose, Matrix4f dst) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void clearConsumerCache() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void clearConsumerCacheIfIdle() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void beginWorldRender(Matrix4f projectionMatrix) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void beginWorldRender(Matrix4f projectionMatrix, Matrix4f viewMatrix, double camX, double camY, double camZ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void beginWorldRender(Matrix4f projectionMatrix, Matrix4f viewMatrix,
                                        double camX, double camY, double camZ,
                                        float camYaw, float camPitch) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void beginShadowPass(Matrix4f shadowProj, Matrix4f shadowView, MultiBufferSource.BufferSource shadowBs) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void endShadowPass() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void onOpaqueTerrainRendered() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void endWorldRender() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void onGetBuffer(MultiBufferSource.BufferSource bs, RenderType rt, VertexConsumer consumer) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void flushForBufferSource(MultiBufferSource.BufferSource bs) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void flushForBufferSourceWithType(MultiBufferSource.BufferSource bs, Object transparencyType) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void onReset() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }
}
