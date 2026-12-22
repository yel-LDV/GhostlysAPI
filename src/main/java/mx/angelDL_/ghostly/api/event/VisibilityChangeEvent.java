package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import mx.angelDL_.ghostly.api.VisibilityResult;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

@Stable
public class VisibilityChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID viewerId;
    private final UUID targetId;
    private final VisibilityResult oldResult;
    private final VisibilityResult newResult;

    public VisibilityChangeEvent(UUID viewerId, UUID targetId, VisibilityResult oldResult, VisibilityResult newResult) {
        super(false);
        this.viewerId = viewerId;
        this.targetId = targetId;
        this.oldResult = oldResult;
        this.newResult = newResult;
    }

    public UUID getViewerId() {
        return viewerId;
    }

    public UUID getTargetId() {
        return targetId;
    }

    public VisibilityResult getOldResult() {
        return oldResult;
    }

    public VisibilityResult getNewResult() {
        return newResult;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
