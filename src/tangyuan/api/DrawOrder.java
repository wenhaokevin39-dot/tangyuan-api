package tangyuan.api;

/** Draw ordering policy for a TangyuanQueue. */
public enum DrawOrder {
    /** Order-independent opaque/cutout geometry; enables O(N) mesh bucketing and max instancing. */
    OPAQUE,
    /** Preserves first-seen material order and intra-material submission order. */
    ORDERED_MATERIAL
}
