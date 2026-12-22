package mx.angelDL_.ghostly.api.event;

import mx.angelDL_.ghostly.api.Stable;
import mx.angelDL_.ghostly.api.VisibilityRule;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Stable
public class TeamRulesChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID teamId;
    private final List<VisibilityRule> oldRules;
    private final List<VisibilityRule> newRules;

    public TeamRulesChangeEvent(UUID teamId, List<VisibilityRule> oldRules, List<VisibilityRule> newRules) {
        super(false);
        this.teamId = teamId;
        this.oldRules = oldRules == null ? Collections.<VisibilityRule>emptyList() : Collections.unmodifiableList(oldRules);
        this.newRules = newRules == null ? Collections.<VisibilityRule>emptyList() : Collections.unmodifiableList(newRules);
    }

    public UUID getTeamId() {
        return teamId;
    }

    public List<VisibilityRule> getOldRules() {
        return oldRules;
    }

    public List<VisibilityRule> getNewRules() {
        return newRules;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
