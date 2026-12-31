package tangyuan.api;

/**
 * Public API handle for a GPU-evaluated parametric kinetic instance group (API 1.2)
 * (compileOnly MIT API stub). Runtime implementation is provided by the Tangyuan mod jar.
 */
public final class TangyuanKineticGroup {
    public static final int MODE_SKIP = 0;
    public static final int MODE_ROTATING = 1;
    public static final int MODE_SCROLLING = 2;
    public static final int FLOATS_PER_INSTANCE = 20;

    private TangyuanKineticGroup() {
    }

    public static TangyuanKineticGroup create() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public void beginWrite(int capacity) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public void writeRotating(
            float x, float y, float z,
            float qx, float qy, float qz, float qw,
            float ax, float ay, float az,
            float offsetDeg, float speedDegPerSec,
            int rgba8, int light, int overlay
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public void writeScrolling(
            float x, float y, float z,
            float qx, float qy, float qz, float qw,
            float speedU, float speedV,
            float offsetU, float offsetV,
            float diffU, float diffV,
            float scaleU, float scaleV,
            int rgba8, int light, int overlay
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public void endWrite() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public int instanceCount() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public int version() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public void close() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }
}
