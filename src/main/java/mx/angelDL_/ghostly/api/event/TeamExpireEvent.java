package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.GhostlyTeam;
import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamExpireEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final GhostlyTeam team;

    public TeamExpireEvent(GhostlyTeam team) {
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
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
