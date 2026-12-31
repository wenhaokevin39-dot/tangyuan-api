package tangyuan.api;

/**
 * Identifies the active world rendering pass inside TangyuanWorldContext.
 * Keeps main-camera pipelines (Hi-Z, snapshots) strictly isolated from Oculus/Iris shadow passes.
 */
public enum PassKind {
    NONE,
    MAIN,
    SHADOW
}
