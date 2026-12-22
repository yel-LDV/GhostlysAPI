package mx.angelDL_.ghostly.api;

import java.util.concurrent.CompletableFuture;

@Stable
public interface StorageInfo {
    StorageState getState();                                                    // REDIS_ACTIVE, FALLBACK_SQLITE, MEMORY_ONLY...
    String getBackend();                                                        // redis, sqlite o memory
    boolean isRedisAvailable();
    CompletableFuture<Void> flush();                                            // espera a que la cola de escritura quede vacía
}
