package mx.angelDL_.ghostly.api;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

@Stable
public final class VisibilityCondition {
    public static final String ALWAYS = "ALWAYS";
    public static final String BOTH_VANISHED = "BOTH_VANISHED";
    public static final String EITHER_VANISHED = "EITHER_VANISHED";
    public static final String VIEWER_IS_OWNER = "VIEWER_IS_OWNER";
    public static final String VIEWER_PRIORITY_MIN = "VIEWER_PRIORITY_MIN";
    public static final String VIEWER_PRIORITY_MAX = "VIEWER_PRIORITY_MAX";
    public static final String VIEWER_IN_TEAM = "VIEWER_IN_TEAM";
    public static final String VIEWER_NOT_IN_TEAM = "VIEWER_NOT_IN_TEAM";
    public static final String VIEWER_PERMISSION = "VIEWER_PERMISSION";
    public static final String VIEWER_VANISH_MIN = "VIEWER_VANISH_MIN";
    public static final String VIEWER_VANISH_MAX = "VIEWER_VANISH_MAX";
    public static final String TARGET_VANISH_MIN = "TARGET_VANISH_MIN";
    public static final String TARGET_VANISH_MAX = "TARGET_VANISH_MAX";
    public static final String SAME_WORLD = "SAME_WORLD";
    public static final String ATTRIBUTE_EQUALS = "ATTRIBUTE_EQUALS";

    private final String id;
    private final Map<String, String> params;

    public VisibilityCondition(String id, Map<String, String> params) {
        if (id == null || id.trim().isEmpty()) {
            throw new GhostlyException(GhostlyException.Reason.INVALID_RULE, "Condition id cannot be empty");
        }
        this.id = id.trim();
        this.params = params == null || params.isEmpty()
                ? Collections.<String, String>emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<String, String>(params));
    }

    public static VisibilityCondition of(String id) {
        return new VisibilityCondition(id, Collections.<String, String>emptyMap());
    }

    public static VisibilityCondition of(String id, String paramKey, String paramValue) {
        Map<String, String> map = new LinkedHashMap<String, String>();
        map.put(paramKey, paramValue);
        return new VisibilityCondition(id, map);
    }

    public static VisibilityCondition always() {
        return of(ALWAYS);
    }

    public static VisibilityCondition bothVanished() {
        return of(BOTH_VANISHED);
    }

    public static VisibilityCondition eitherVanished() {
        return of(EITHER_VANISHED);
    }

    public static VisibilityCondition viewerIsOwner() {
        return of(VIEWER_IS_OWNER);
    }

    public static VisibilityCondition viewerPriorityMin(int priority) {
        return of(VIEWER_PRIORITY_MIN, "priority", Integer.toString(priority));
    }

    public static VisibilityCondition viewerPriorityMax(int priority) {
        return of(VIEWER_PRIORITY_MAX, "priority", Integer.toString(priority));
    }

    public static VisibilityCondition viewerInTeam(String teamIdOrKey) {
        return of(VIEWER_IN_TEAM, "team", teamIdOrKey);
    }

    public static VisibilityCondition viewerNotInTeam(String teamIdOrKey) {
        return of(VIEWER_NOT_IN_TEAM, "team", teamIdOrKey);
    }

    public static VisibilityCondition viewerPermission(String node) {
        return of(VIEWER_PERMISSION, "node", node);
    }

    public static VisibilityCondition viewerVanishMin(int level) {
        return of(VIEWER_VANISH_MIN, "level", Integer.toString(level));
    }

    public static VisibilityCondition viewerVanishMax(int level) {
        return of(VIEWER_VANISH_MAX, "level", Integer.toString(level));
    }

    public static VisibilityCondition targetVanishMin(int level) {
        return of(TARGET_VANISH_MIN, "level", Integer.toString(level));
    }

    public static VisibilityCondition targetVanishMax(int level) {
        return of(TARGET_VANISH_MAX, "level", Integer.toString(level));
    }

    public static VisibilityCondition sameWorld() {
        return of(SAME_WORLD);
    }

    public static VisibilityCondition attributeEquals(String target, String key, String value) {
        Map<String, String> map = new LinkedHashMap<String, String>();
        map.put("who", target);
        map.put("key", key);
        map.put("value", value);
        return new VisibilityCondition(ATTRIBUTE_EQUALS, map);
    }

    public String getId() {
        return id;
    }

    public Map<String, String> getParams() {
        return params;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VisibilityCondition)) return false;
        VisibilityCondition that = (VisibilityCondition) o;
        return Objects.equals(id, that.id) && Objects.equals(params, that.params);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, params);
    }

    @Override
    public String toString() {
        return params.isEmpty() ? id : id + params;
    }
}
