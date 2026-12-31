package tangyuan.api;

import java.nio.FloatBuffer;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;

/**
 * Shader-agnostic submission queue backed by Tangyuan's shared EntityPipeline
 * (compileOnly MIT API stub). Runtime implementation is provided by the Tangyuan mod jar.
 */
public final class TangyuanQueue {
    TangyuanQueue(String name, DrawOrder order, boolean transformNormals, boolean frustumCull) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public boolean available() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public boolean isResident() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public boolean canSubmitProjection(Matrix4f projection) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Zero-allocation fast path for immutable prebuilt meshes. */
    public boolean submitMeshFast(
            RenderType material,
            TangyuanMesh mesh,
            Matrix4f projection,
            Matrix4f pose,
            float r, float g, float b, float a,
            int light, int overlay,
            long frameId
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Zero-allocation fast path for immutable prebuilt meshes with per-instance UV scroll offset. */
    public boolean submitMeshFastUv(
            RenderType material,
            TangyuanMesh mesh,
            Matrix4f projection,
            Matrix4f pose,
            float r, float g, float b, float a,
            int light, int overlay,
            float uOffset, float vOffset,
            long frameId
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Zero-allocation fast path for rigid-bone-palette skinned meshes. */
    public boolean submitRiggedFast(
            RenderType material,
            TangyuanRiggedMesh mesh,
            Matrix4f projection,
            Matrix4f rootPose,
            float[] boneMatrices,
            int boneCount,
            float r, float g, float b, float a,
            int light, int overlay,
            long frameId
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Submits a GPU-evaluated parametric kinetic instance group (API 1.2). */
    public boolean submitKineticGroup(
            RenderType material,
            TangyuanMesh mesh,
            TangyuanKineticGroup group,
            Matrix4f projection,
            Matrix4f baseOriginMat,
            Matrix4f frustumViewProj,
            float ox, float oy, float oz,
            float cullRadius,
            float renderTicks,
            float renderSeconds,
            boolean useLight,
            int bakedLight,
            boolean useOverlay,
            int noOverlay,
            boolean isShadow,
            float shadowMaxDist,
            long frameId
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Submits a dynamic interleaved FloatBuffer keyed by DynamicGeometryKey. */
    public boolean submitDynamicBuffer(
            DynamicGeometryKey key,
            RenderType material,
            FloatBuffer vertices,
            boolean dirty,
            Matrix4f projection,
            Matrix4f pose,
            float r, float g, float b, float a,
            int light
    ) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    /** Flushes pending draws and returns a FlushResult, or null when no pass was pending. */
    public FlushResult flush() {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }

    public void fail(Throwable error) {
        throw new UnsupportedOperationException("Tangyuan runtime mod is required");
    }
}
