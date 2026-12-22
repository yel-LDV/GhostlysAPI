package mx.angelDL_.ghostly.api;

@Stable
public enum StorageState {
    REDIS_ACTIVE,
    DEGRADED,
    FALLBACK_SQLITE,
    RECOVERING,
    MEMORY_ONLY
}
