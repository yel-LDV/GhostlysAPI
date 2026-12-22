package mx.angelDL_.ghostly.api;

import java.util.Optional;
import java.util.UUID;

@Stable
public final class VisibilityDecision {
    private final UUID viewerId;
    private final UUID targetId;
    private final VisibilityResult result;
    private final String step;
    private final String reason;
    private final UUID matchedTeamId;
    private final VisibilityRule matchedRule;
    private final boolean canSeeArmor;

    public VisibilityDecision(
            UUID viewerId,
            UUID targetId,
            VisibilityResult result,
            String step,
            String reason,
            UUID matchedTeamId,
            VisibilityRule matchedRule,
            boolean canSeeArmor) {
        this.viewerId = viewerId;
        this.targetId = targetId;
        this.result = result;
        this.step = step;
        this.reason = reason;
        this.matchedTeamId = matchedTeamId;
        this.matchedRule = matchedRule;
        this.canSeeArmor = canSeeArmor;
    }

    public UUID getViewerId() {
        return viewerId;
    }

    public UUID getTargetId() {
        return targetId;
    }

    public VisibilityResult getResult() {
        return result;
    }

    public String getStep() {
        return step;
    }

    public String getReason() {
        return reason;
    }

    public Optional<UUID> getMatchedTeamId() {
        return Optional.ofNullable(matchedTeamId);
    }

    public Optional<VisibilityRule> getMatchedRule() {
        return Optional.ofNullable(matchedRule);
    }

    public boolean canSeeArmor() {
        return canSeeArmor;
    }

    @Override
    public String toString() {
        return "VisibilityDecision{viewer=" + viewerId
                + ", target=" + targetId
                + ", result=" + result
                + ", step='" + step + '\''
                + ", reason='" + reason + '\''
                + ", matchedTeamId=" + matchedTeamId
                + ", canSeeArmor=" + canSeeArmor + '}';
    }
}
