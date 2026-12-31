package tangyuan.api;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;

/**
 * Public facade for external adapters to submit 2D HUD geometry into Tangyuan's
 * GPU batch pipeline without touching internal packages (compileOnly MIT API stub).
 */
public final class HudApi {
    private HudApi() {
    }

    public static boolean isHudPipelineActive() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public static boolean submitFillFloat(
            PoseStack poseStack,
            RenderType rt,
            float x1, float y1, float x2, float y2, float z,
            int argb
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }
}
