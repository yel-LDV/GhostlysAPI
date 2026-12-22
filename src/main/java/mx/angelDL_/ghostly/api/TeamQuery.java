package mx.angelDL_.ghostly.api;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Stable
public interface TeamQuery {
    Optional<GhostlyTeam> get(UUID teamId);
    Optional<GhostlyTeam> getByKey(String key);
    List<GhostlyTeam> getTeamsOf(UUID playerId);                // por prioridad descendente
    Optional<GhostlyTeam> getPrimaryTeamOf(UUID playerId);
    Optional<GhostlyTeam> getOwnerTeam();                       // el equipo activo de mayor prioridad (1 o más)
    boolean isOwner(UUID playerId);
    boolean isStaff(UUID playerId);                             // pertenece a un equipo de prioridad 1 o más
    boolean isMember(UUID teamId, UUID playerId);
    Collection<GhostlyTeam> getAll();
    Collection<GhostlyTeam> getByOwner(String owner);
    Collection<GhostlyTeam> getByPriority(int priority);
    int count();
}
