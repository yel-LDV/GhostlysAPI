package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import mx.angelDL_.ghostly.api.VanishCause;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class VanishLevelChangeEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID playerId;
    private final int oldLevel;
    private int newLevel;
    private final VanishCause cause;
    private boolean cancelled;

    public VanishLevelChangeEvent(UUID playerId, int oldLevel, int newLevel, VanishCause cause) {
        super(false);
        this.playerId = playerId;
        this.oldLevel = oldLevel;
        this.newLevel = newLevel;
        this.cause = cause;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public int getOldLevel() {
        return oldLevel;
    }

    public int getNewLevel() {
        return newLevel;
    }

    public void setNewLevel(int newLevel) {
        this.newLevel = Math.max(0, newLevel);
    }

    public VanishCause getCause() {
        return cause;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
