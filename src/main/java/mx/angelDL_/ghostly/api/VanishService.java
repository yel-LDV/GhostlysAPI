package mx.angelDL_.ghostly.api;

import java.time.Duration;
import java.util.Set;
import java.util.UUID;

@Stable
public interface VanishService {
    int getLevel(UUID playerId);                                                // 0 = visible
    boolean isVanished(UUID playerId);
    VanishState getState(UUID playerId);                                        // nivel, causa, desde cuándo, caducidad
    Set<UUID> getVanished();
    /** Activa el nivel indicado hasta que se quite explícitamente mediante esta API. */
    void setLevel(UUID playerId, int level, VanishCause cause);
    /**
     * Activa el nivel indicado durante la duración positiva. Una duración nula, cero o negativa
     * lo deja activo hasta que se quite explícitamente mediante esta API.
     */
    void setLevel(UUID playerId, int level, VanishCause cause, Duration duration);
    boolean toggle(UUID playerId, int level);                                   // devuelve el estado nuevo
}
