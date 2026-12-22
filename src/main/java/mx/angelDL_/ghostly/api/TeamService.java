package mx.angelDL_.ghostly.api;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Stable
public interface TeamService {
    WriteResult<GhostlyTeam> create(TeamSpec spec) throws GhostlyException;     // mínimo 2 miembros si es STATIC
    WriteResult<Boolean> delete(UUID teamId);
    WriteResult<Void> addMember(UUID teamId, UUID playerId);
    WriteResult<Void> addMembers(UUID teamId, Collection<UUID> playerIds);
    WriteResult<Void> removeMember(UUID teamId, UUID playerId);
    WriteResult<Void> removeMembers(UUID teamId, Collection<UUID> playerIds);
    WriteResult<Void> setMembers(UUID teamId, Collection<UUID> playerIds);      // reemplaza la lista
    WriteResult<Void> setPriority(UUID teamId, int priority);                   // 0 = equipo normal
    WriteResult<Void> setRules(UUID teamId, List<VisibilityRule> rules);
    WriteResult<Void> addRule(UUID teamId, int index, VisibilityRule rule);
    WriteResult<Void> removeRule(UUID teamId, int index);
    WriteResult<Void> setPersistent(UUID teamId, boolean persistent);
    WriteResult<Void> setScope(UUID teamId, TeamScope scope);
    WriteResult<Void> setMetadata(UUID teamId, String key, String value);
    WriteResult<Void> setExpiration(UUID teamId, long expiresAtMillis);
    WriteResult<Void> transferOwnership(UUID teamId, String newOwner);
}
