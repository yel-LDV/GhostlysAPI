package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import mx.angelDL_.ghostly.api.TeamState;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamStateChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID teamId;
    private final TeamState oldState;
    private final TeamState newState;

    public TeamStateChangeEvent(UUID teamId, TeamState oldState, TeamState newState) {
        super(false);
        this.teamId = teamId;
        this.oldState = oldState;
        this.newState = newState;
    }

    public UUID getTeamId() {
        return teamId;
    }

    public TeamState getOldState() {
        return oldState;
    }

    public TeamState getNewState() {
        return newState;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
