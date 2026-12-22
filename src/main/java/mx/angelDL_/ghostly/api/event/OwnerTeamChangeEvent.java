package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Optional;
import java.util.UUID;

@Stable
public class OwnerTeamChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID oldOwnerTeamId;
    private final UUID newOwnerTeamId;

    public OwnerTeamChangeEvent(UUID oldOwnerTeamId, UUID newOwnerTeamId) {
        super(false);
        this.oldOwnerTeamId = oldOwnerTeamId;
        this.newOwnerTeamId = newOwnerTeamId;
    }

    public Optional<UUID> getOldOwnerTeamId() {
        return Optional.ofNullable(oldOwnerTeamId);
    }

    public Optional<UUID> getNewOwnerTeamId() {
        return Optional.ofNullable(newOwnerTeamId);
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
