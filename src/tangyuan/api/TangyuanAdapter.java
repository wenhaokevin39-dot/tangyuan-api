package tangyuan.api;

/** Service Provider Interface for external rendering adapters built against Tangyuan. */
public interface TangyuanAdapter {
    String id();

    String displayName();

    default boolean needsWorldBufferTracking() { return false; }

    default boolean isEnabled() { return true; }

    default boolean isLatched() { return false; }

    /** Switches runtime enabled state. Returns true if a safety latch was cleared. */
    default boolean setRuntimeEnabled(boolean enabled) { return false; }

    default void resetCountersAndLatch() {}

    default void onConfigSync() {}

    default void onWorldFrameBegin(long frameId) {}

    default void onShadowPassBegin(long frameId) {}

    default void onFlushStage(FlushStage stage) {}

    default void onWorldFrameEnd() {}

    default void onResourceReset() {}

    default void onBeginWindow() {}

    AdapterStats snapshot();
}
