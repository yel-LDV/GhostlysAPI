package mx.angelDL_.ghostly.api;

import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Stable
public interface VisibilityService {
    /** Devuelve la decisión efectiva; GHOST indica que el objetivo se muestra translúcido. */
    VisibilityResult resolve(UUID viewerId, UUID targetId);                     // usa la matriz; cualquier hilo
    VisibilityDecision explain(UUID viewerId, UUID targetId);                   // sin caché, con el motivo
    boolean canSee(UUID viewerId, UUID targetId);                               // true para VISIBLE, TAGGED o GHOST
    boolean canSeeArmor(UUID viewerId, UUID targetId);                          // aplica la política de armadura
    Set<UUID> getViewersWhoSee(UUID targetId);
    Map<UUID, VisibilityResult> getResultsFor(UUID viewerId);

    void setOverride(UUID viewerId, UUID targetId, VisibilityResult result, Duration duration);
    void clearOverride(UUID viewerId, UUID targetId);
    void setBypass(UUID playerId, boolean bypass);
    boolean hasBypass(UUID playerId);
    void refresh(UUID playerId);                                                // fuerza un recálculo
}
