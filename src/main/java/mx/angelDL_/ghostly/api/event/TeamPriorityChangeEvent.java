package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class TeamPriorityChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID teamId;
    private final int oldPriority;
    private final int newPriority;

    public TeamPriorityChangeEvent(UUID teamId, int oldPriority, int newPriority) {
        super(false);
        this.teamId = teamId;
        this.oldPriority = oldPriority;
        this.newPriority = newPriority;
    }

    public UUID getTeamId() {
        return teamId;
    }

    public int getOldPriority() {
        return oldPriority;
    }

    public int getNewPriority() {
        return newPriority;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
