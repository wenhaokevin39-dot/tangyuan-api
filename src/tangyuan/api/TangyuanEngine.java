package tangyuan.api;

import java.util.List;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * Public entry point and adapter registry for Tangyuan 0.7.0+ (compileOnly MIT API stub).
 * Runtime implementation is provided by the Tangyuan mod jar.
 */
public final class TangyuanEngine {
    public static final String API_VERSION = "1.3";

    private TangyuanEngine() {
    }

    public static boolean isEngineEnabled() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean isGpuSupported() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static String unsupportedReason() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static TangyuanQueue createQueue(String name, DrawOrder order, boolean transformNormals, boolean frustumCull) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void registerAdapter(TangyuanAdapter adapter) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean unregisterAdapter(String id) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static List<TangyuanAdapter> adapters() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static TangyuanAdapter findAdapter(String id) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void registerShaderPrefix(String prefix) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void registerExcludedEntityNamespace(String namespace) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void recordError() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean anyAdapterNeedsBufferTracking() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void registerBlockEntitySkipFilter(BlockEntitySkipFilter filter) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean unregisterBlockEntitySkipFilter(BlockEntitySkipFilter filter) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean shouldSkipBlockEntity(BlockEntity be) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean anyAdapterEnabled() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchConfigSync() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchWorldFrameBegin(long frameId) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchShadowPassBegin(long frameId) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchFlushStage(FlushStage stage) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchWorldFrameEnd() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchResourceReset() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static void dispatchBeginWindow() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static List<AdapterStats> snapshotAdapters() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }
}
