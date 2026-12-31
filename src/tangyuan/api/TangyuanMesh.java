package tangyuan.api;

/**
 * Immutable opaque geometry handle exposed by Tangyuan's public API
 * (compileOnly MIT API stub). Runtime implementation is provided by the Tangyuan mod jar.
 */
public final class TangyuanMesh {
    private TangyuanMesh() {
    }

    public int vertexCount() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public boolean hasVertexColors() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public boolean hasVertexLights() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public long estimatedBytes() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Packs 8-bit channels into little-endian RGBA8 matching vertex buffer upload layout. */
    public static int packRgba(int r, int g, int b, int a) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Packs MC packed lightmap coords into 1 byte: {@code block(0..15) | (sky(0..15) << 4)}. */
    public static byte packLight8(int mcPackedLight) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Creates a mesh from interleaved triangle floats: [nx, ny, nz, u, v, x, y, z]. */
    public static TangyuanMesh fromTriangles(float[] interleaved8) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Creates a mesh with optional packed little-endian RGBA8 per-vertex colors. */
    public static TangyuanMesh fromColoredTriangles(float[] interleaved8, int[] packedRgba8) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Creates a mesh with optional per-vertex RGBA8 colors and packed 8-bit lightmap values. */
    public static TangyuanMesh fromLitTriangles(float[] interleaved8, int[] packedRgba8, byte[] packedLight8) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static Builder builder(int quadCapacity) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static final class Builder {
        Builder(int quadCapacity) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        /** Adds a unit-space quad (coordinates already in block units, no 1/16 scaling). */
        public Builder quadUnit(
                float nx, float ny, float nz,
                float x0, float y0, float z0, float u0, float v0,
                float x1, float y1, float z1, float u1, float v1,
                float x2, float y2, float z2, float u2, float v2,
                float x3, float y3, float z3, float u3, float v3
        ) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        /** Adds a unit-space quad with Forge packed per-vertex normals (low 24 bits, fallback to face normal). */
        public Builder quadUnitVertexNormals(
                float fnx, float fny, float fnz,
                float x0, float y0, float z0, float u0, float v0, int n0,
                float x1, float y1, float z1, float u1, float v1, int n1,
                float x2, float y2, float z2, float u2, float v2, int n2,
                float x3, float y3, float z3, float u3, float v3, int n3
        ) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        /** Adds a pixel-space quad (positions scaled by 1/16, matching ModelPart cubes). */
        public Builder quadPixels(
                float nx, float ny, float nz,
                float x0, float y0, float z0, float u0, float v0,
                float x1, float y1, float z1, float u1, float v1,
                float x2, float y2, float z2, float u2, float v2,
                float x3, float y3, float z3, float u3, float v3
        ) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        public TangyuanMesh build() {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }
    }
}
