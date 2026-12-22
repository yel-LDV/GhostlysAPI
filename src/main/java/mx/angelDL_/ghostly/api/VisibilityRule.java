package mx.angelDL_.ghostly.api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Stable
public final class VisibilityRule {
    private final TeamRelation relation; // null for global rules
    private final List<VisibilityCondition> conditions;
    private final VisibilityResult result;

    public VisibilityRule(TeamRelation relation, List<VisibilityCondition> conditions, VisibilityResult result) {
        if (result == null) {
            throw new GhostlyException(GhostlyException.Reason.INVALID_RULE, "VisibilityRule result cannot be null");
        }
        this.relation = relation;
        this.conditions = conditions == null || conditions.isEmpty()
                ? Collections.<VisibilityCondition>emptyList()
                : Collections.unmodifiableList(new ArrayList<VisibilityCondition>(conditions));
        this.result = result;
    }

    public static VisibilityRule of(TeamRelation relation, VisibilityResult result, VisibilityCondition... conditions) {
        return new VisibilityRule(relation, Arrays.asList(conditions), result);
    }

    public static VisibilityRule global(VisibilityResult result, VisibilityCondition... conditions) {
        return new VisibilityRule(null, Arrays.asList(conditions), result);
    }

    public TeamRelation getRelation() {
        return relation;
    }

    public List<VisibilityCondition> getConditions() {
        return conditions;
    }

    public VisibilityResult getResult() {
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VisibilityRule)) return false;
        VisibilityRule that = (VisibilityRule) o;
        return relation == that.relation
                && result == that.result
                && Objects.equals(conditions, that.conditions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(relation, conditions, result);
    }

    @Override
    public String toString() {
        return "VisibilityRule{relation=" + relation + ", conditions=" + conditions + ", result=" + result + '}';
    }
}
