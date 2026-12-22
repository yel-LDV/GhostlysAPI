package mx.angelDL_.ghostly.api;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Stable
public interface GhostlyTeam {
    UUID getId();
    String getKey();                                // clave opcional elegida al crear (puede ser null)
    Set<UUID> getMembers();                         // copia inmutable
    boolean hasMember(UUID playerId);
    int getPriority();                              // 0 = equipo normal
    TeamTier getTier();                             // OWNER, STAFF o NORMAL (se calcula)
    List<VisibilityRule> getRules();
    String getOwner();
    TeamScope getScope();                           // LOCAL o NETWORK
    boolean isPersistent();
    boolean isLocked();
    long getExpiresAt();                            // 0 = nunca
    long getVersion();
    TeamState getState();                           // ACTIVE, INACTIVE u ORPHANED
    Map<String, String> getMetadata();
}
