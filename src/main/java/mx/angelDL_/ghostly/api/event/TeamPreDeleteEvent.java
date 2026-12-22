package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.GhostlyTeam;
import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamPreDeleteEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final GhostlyTeam team;
    private boolean cancelled;

    public TeamPreDeleteEvent(GhostlyTeam team) {
        super(false);
        this.team = team;
    }

    public UUID getTeamId() {
        return team.getId();
    }

    public GhostlyTeam getTeam() {
        return team;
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
