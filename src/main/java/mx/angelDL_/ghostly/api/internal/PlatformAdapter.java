package mx.angelDL_.ghostly.api.internal;

import mx.angelDL_.ghostly.api.Internal;

import java.util.Collection;
import java.util.UUID;

@Internal
public interface PlatformAdapter {
    String getAdapterName();
    boolean hasOffHandSupport();
    boolean hasItemInMainHand(UUID playerId);
    boolean hasItemInOffHand(UUID playerId);
    default boolean hasInvisibilityEffect(UUID playerId) { return false; }
    default InvisibilityEffectState getInvisibilityEffect(UUID playerId) { return null; }
    default void setInvisibilityEffect(UUID playerId, InvisibilityEffectState effect) { }
    default void removeInvisibilityEffect(UUID playerId) { }
    void hidePlayer(Object plugin, UUID viewerId, UUID targetId);
    void showPlayer(Object plugin, UUID viewerId, UUID targetId);
    boolean hasPermission(UUID playerId, String permission);
    void setCollidable(UUID playerId, boolean collidable);
    void runSync(Object plugin, Runnable task);
    void runAsync(Object plugin, Runnable task);
    int runTaskTimer(Object plugin, Runnable task, long delayTicks, long periodTicks);
    int runTaskTimerAsync(Object plugin, Runnable task, long delayTicks, long periodTicks);
    void cancelTask(int taskId);
    Collection<UUID> getOnlinePlayerIds();
    int getEntityId(UUID playerId);
    String getPlayerName(UUID playerId);
    String getWorldName(UUID playerId);
    double[] getPosition(UUID playerId);
}
