package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import mx.angelDL_.ghostly.api.TeamSpec;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamPreCreateEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final String owner;
    private final TeamSpec spec;
    private boolean cancelled;

    public TeamPreCreateEvent(String owner, TeamSpec spec) {
        super(false);
        this.owner = owner;
        this.spec = spec;
    }

    public String getOwner() {
        return owner;
    }

    public UUID getTeamId() {
        return spec.getId();
    }

    public TeamSpec getSpec() {
        return spec;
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
