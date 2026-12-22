package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class RemoteTeamChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final String sourceServerId;
    private final UUID teamId;
    private final String action;

    public RemoteTeamChangeEvent(String sourceServerId, UUID teamId, String action) {
        super(false);
        this.sourceServerId = sourceServerId;
        this.teamId = teamId;
        this.action = action;
    }

    public String getSourceServerId() {
        return sourceServerId;
    }

    public UUID getTeamId() {
        return teamId;
    }

    public String getAction() {
        return action;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
