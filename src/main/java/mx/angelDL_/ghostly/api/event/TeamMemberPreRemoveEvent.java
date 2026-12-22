package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamMemberPreRemoveEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID teamId;
    private final UUID playerId;
    private boolean cancelled;

    public TeamMemberPreRemoveEvent(UUID teamId, UUID playerId) {
        super(false);
        this.teamId = teamId;
        this.playerId = playerId;
    }

    public UUID getTeamId() {
        return teamId;
    }

    public UUID getPlayerId() {
        return playerId;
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
