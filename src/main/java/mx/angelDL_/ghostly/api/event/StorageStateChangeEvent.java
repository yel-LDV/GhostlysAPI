package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import mx.angelDL_.ghostly.api.StorageState;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Stable
public class StorageStateChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final StorageState oldState;
    private final StorageState newState;

    public StorageStateChangeEvent(StorageState oldState, StorageState newState) {
        super(false);
        this.oldState = oldState;
        this.newState = newState;
    }

    public StorageState getOldState() {
        return oldState;
    }

    public StorageState getNewState() {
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
