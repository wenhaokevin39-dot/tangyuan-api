package tangyuan.api;

import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * Optional zero-overhead filter allowing adapters (API 1.3+) to skip dispatching
 * specific {@link BlockEntity} renders that are already handled by a GPU backend.
 */
@FunctionalInterface
public interface BlockEntitySkipFilter {
    /**
     * @param be           block entity about to be dispatched
     * @param isShadowPass {@code true} when currently inside Oculus/Iris shadow pass
     * @return {@code true} to cancel dispatch completely
     */
    boolean shouldSkip(BlockEntity be, boolean isShadowPass);
}
