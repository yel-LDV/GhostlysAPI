package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamMemberRemoveEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID teamId;
    private final UUID playerId;

    public TeamMemberRemoveEvent(UUID teamId, UUID playerId) {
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
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
