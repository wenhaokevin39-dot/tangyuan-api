package tangyuan.api;

/**
 * Immutable rigid-bone-palette skinned geometry handle exposed by Tangyuan's public API
 * (compileOnly MIT API stub). Each vertex carries an integer boneId indexing into a
 * per-instance mat4 palette stored in SSBO binding 7.
 */
public final class TangyuanRiggedMesh {
    private TangyuanRiggedMesh() {
    }

    public int vertexCount() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public int boneCount() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public long estimatedBytes() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Zeroes all 16 floats of a bone matrix so the bone collapses to degenerate hidden geometry. */
    public static void writeHiddenBone(float[] palette, int boneIndex) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Marks a bone as illuminated (full-bright UV2 = 240,240) via the reserved m03 flag slot. */
    public static void markBoneIlluminated(float[] palette, int boneIndex) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Clears a bone's illuminated flag. */
    public static void clearBoneIlluminated(float[] palette, int boneIndex) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static Builder builder(int quadCapacity, int boneCount) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static final class Builder {
        Builder(int quadCapacity, int boneCount) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        public Builder quadUnit(
                int boneId,
                float nx, float ny, float nz,
                float x0, float y0, float z0, float u0, float v0,
                float x1, float y1, float z1, float u1, float v1,
                float x2, float y2, float z2, float u2, float v2,
                float x3, float y3, float z3, float u3, float v3
        ) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        public Builder quadPixels(
                int boneId,
                float nx, float ny, float nz,
                float x0, float y0, float z0, float u0, float v0,
                float x1, float y1, float z1, float u1, float v1,
                float x2, float y2, float z2, float u2, float v2,
                float x3, float y3, float z3, float u3, float v3
        ) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        public Builder triangleUnit(
                int boneId,
                float nx0, float ny0, float nz0, float u0, float v0, float x0, float y0, float z0,
                float nx1, float ny1, float nz1, float u1, float v1, float x1, float y1, float z1,
                float nx2, float ny2, float nz2, float u2, float v2, float x2, float y2, float z2
        ) {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }

        public TangyuanRiggedMesh build() {
            throw new UnsupportedOperationException("Tangyuan runtime mod is required");
        }
    }
}
