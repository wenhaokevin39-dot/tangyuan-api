package tangyuan.api;

/** Immutable summary returned by TangyuanQueue.flush(). */
public record FlushResult(
        long gpuDraws,
        long cpuDraws,
        long instances,
        long commands,
        long submitNs,
        long fastBindHits,
        long fullApplyCalls,
        long errors
) {}
