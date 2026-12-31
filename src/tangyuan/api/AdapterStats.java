package tangyuan.api;

/** Immutable diagnostics snapshot exposed by external TangyuanAdapter implementations. */
public record AdapterStats(
        String id,
        String displayName,
        boolean enabled,
        boolean latched,
        long submitted,
        long rejected,
        long gpuDraws,
        long cpuDraws,
        long instances,
        long commands,
        long submitNs,
        long fastBindHits,
        long fullApplyCalls,
        long errors,
        String extraSummary
) {}
