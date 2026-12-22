package mx.angelDL_.ghostly.api;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Stable
public interface Batch {
    Batch create(TeamSpec spec);
    Batch delete(UUID teamId);
    Batch addMember(UUID teamId, UUID playerId);
    Batch addMembers(UUID teamId, Collection<UUID> playerIds);
    Batch removeMember(UUID teamId, UUID playerId);
    Batch removeMembers(UUID teamId, Collection<UUID> playerIds);
    Batch setMembers(UUID teamId, Collection<UUID> playerIds);
    Batch setPriority(UUID teamId, int priority);
    Batch setRules(UUID teamId, List<VisibilityRule> rules);
    Batch setPersistent(UUID teamId, boolean persistent);
    Batch setScope(UUID teamId, TeamScope scope);
    Batch setMetadata(UUID teamId, String key, String value);
    Batch setExpiration(UUID teamId, long expiresAtMillis);
    WriteResult<Void> execute() throws GhostlyException;
}
