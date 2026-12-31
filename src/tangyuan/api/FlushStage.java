package tangyuan.api;

/** World render flush stage dispatched by TangyuanWorldContext. */
public enum FlushStage {
    /** Flushed after vanilla opaque layers and baked models, before emissive/glint effects. */
    OPAQUE,
    /** Flushed at the end of the world pass after vanilla effect layers (eyes, glint, decal). */
    POST_OPAQUE_EFFECT
}
