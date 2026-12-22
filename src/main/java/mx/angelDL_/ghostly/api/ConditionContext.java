package mx.angelDL_.ghostly.api;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Stable
public interface ConditionContext {
    UUID viewerId();
    UUID targetId();
    Set<UUID> viewerTeamIds();
    Set<UUID> targetTeamIds();
    boolean viewerIsOwner();
    int viewerMaxPriority();
    int viewerVanishLevel();
    int targetVanishLevel();
    String viewerWorld();
    String targetWorld();
    Optional<String> viewerAttribute(String key);
    Optional<String> targetAttribute(String key);
    boolean viewerHasPermission(String node);
    boolean viewerInTeamByKeyOrId(String teamIdOrKey);
}
