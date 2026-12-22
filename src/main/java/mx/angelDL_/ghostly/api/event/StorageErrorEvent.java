package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Stable
public class StorageErrorEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final String backend;
    private final String operation;
    private final Throwable error;

    public StorageErrorEvent(String backend, String operation, Throwable error) {
        super(false);
        this.backend = backend;
        this.operation = operation;
        this.error = error;
    }

    public String getBackend() {
        return backend;
    }

    public String getOperation() {
        return operation;
    }

    public Throwable getError() {
        return error;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
