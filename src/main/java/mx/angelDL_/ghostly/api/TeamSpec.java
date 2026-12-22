package mx.angelDL_.ghostly.api;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

@Stable
public final class TeamSpec {
    public static final Pattern KEY_PATTERN = Pattern.compile("^[a-z0-9_-]{1,32}$");

    @Stable
    public enum MembershipMode {
        STATIC,
        PERMISSION,
        PROVIDER
    }

    private final UUID id;
    private final String key;
    private final Set<UUID> members;
    private final MembershipMode membershipMode;
    private final String membershipPermission;
    private final MembershipProvider membershipProvider;
    private final int priority;
    private final List<VisibilityRule> rules;
    private final boolean persistent;
    private final TeamScope scope;
    private final Map<String, String> metadata;
    private final long expiresAtMillis;
    private final boolean locked;

    private TeamSpec(Builder b) {
        this.id = b.id != null ? b.id : UUID.randomUUID();
        if (b.key != null) {
            if (!KEY_PATTERN.matcher(b.key).matches()) {
                throw new GhostlyException(GhostlyException.Reason.INVALID_KEY,
                        "Invalid team key '" + b.key + "'; expected [a-z0-9_-]{1,32}");
            }
        }
        this.key = b.key;
        if (b.priority < 0) {
            throw new GhostlyException(GhostlyException.Reason.INVALID_PRIORITY,
                    "Priority cannot be negative: " + b.priority);
        }
        this.priority = b.priority;
        this.membershipMode = b.membershipMode;
        this.membershipPermission = b.membershipPermission;
        this.membershipProvider = b.membershipProvider;
        this.members = Collections.unmodifiableSet(new LinkedHashSet<UUID>(b.members));
        if (this.membershipMode == MembershipMode.STATIC && this.members.size() < 2) {
            throw new GhostlyException(GhostlyException.Reason.NOT_ENOUGH_MEMBERS,
                    "STATIC teams require at least 2 members (got " + this.members.size() + ")");
        }
        this.rules = Collections.unmodifiableList(new ArrayList<VisibilityRule>(b.rules));
        this.persistent = b.persistent;
        this.scope = b.scope != null ? b.scope : TeamScope.LOCAL;
        this.metadata = Collections.unmodifiableMap(new LinkedHashMap<String, String>(b.metadata));
        this.expiresAtMillis = b.expiresAtMillis;
        this.locked = b.locked;
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID getId() {
        return id;
    }

    public String getKey() {
        return key;
    }

    public Set<UUID> getMembers() {
        return members;
    }

    public MembershipMode getMembershipMode() {
        return membershipMode;
    }

    public String getMembershipPermission() {
        return membershipPermission;
    }

    public MembershipProvider getMembershipProvider() {
        return membershipProvider;
    }

    public int getPriority() {
        return priority;
    }

    public List<VisibilityRule> getRules() {
        return rules;
    }

    public boolean isPersistent() {
        return persistent;
    }

    public TeamScope getScope() {
        return scope;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public long getExpiresAtMillis() {
        return expiresAtMillis;
    }

    public boolean isLocked() {
        return locked;
    }

    @Stable
    public static final class Builder {
        private UUID id;
        private String key;
        private final Set<UUID> members = new LinkedHashSet<UUID>();
        private MembershipMode membershipMode = MembershipMode.STATIC;
        private String membershipPermission;
        private MembershipProvider membershipProvider;
        private int priority = 0;
        private final List<VisibilityRule> rules = new ArrayList<VisibilityRule>();
        private boolean persistent = false;
        private TeamScope scope = TeamScope.LOCAL;
        private final Map<String, String> metadata = new LinkedHashMap<String, String>();
        private long expiresAtMillis = 0L;
        private boolean locked = false;

        private Builder() {
        }

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder key(String key) {
            this.key = key;
            return this;
        }

        public Builder members(UUID... memberIds) {
            this.membershipMode = MembershipMode.STATIC;
            if (memberIds != null) {
                for (UUID m : memberIds) {
                    if (m != null) {
                        this.members.add(m);
                    }
                }
            }
            return this;
        }

        public Builder members(Collection<UUID> memberIds) {
            this.membershipMode = MembershipMode.STATIC;
            if (memberIds != null) {
                for (UUID m : memberIds) {
                    if (m != null) {
                        this.members.add(m);
                    }
                }
            }
            return this;
        }

        public Builder membershipPermission(String permission) {
            if (permission == null || permission.trim().isEmpty()) {
                throw new IllegalArgumentException("permission cannot be empty");
            }
            this.membershipMode = MembershipMode.PERMISSION;
            this.membershipPermission = permission.trim();
            return this;
        }

        public Builder membershipProvider(MembershipProvider provider) {
            if (provider == null) {
                throw new IllegalArgumentException("provider cannot be null");
            }
            this.membershipMode = MembershipMode.PROVIDER;
            this.membershipProvider = provider;
            return this;
        }

        public Builder priority(int priority) {
            this.priority = priority;
            return this;
        }

        public Builder rule(VisibilityRule rule) {
            if (rule != null) {
                this.rules.add(rule);
            }
            return this;
        }

        public Builder rules(Collection<VisibilityRule> rules) {
            this.rules.clear();
            if (rules != null) {
                this.rules.addAll(rules);
            }
            return this;
        }

        public Builder persistent(boolean persistent) {
            this.persistent = persistent;
            return this;
        }

        public Builder scope(TeamScope scope) {
            this.scope = scope == null ? TeamScope.LOCAL : scope;
            return this;
        }

        public Builder metadata(String key, String value) {
            if (key != null && value != null) {
                this.metadata.put(key, value);
            }
            return this;
        }

        public Builder metadata(Map<String, String> metadata) {
            if (metadata != null) {
                this.metadata.putAll(metadata);
            }
            return this;
        }

        public Builder expiresIn(Duration duration) {
            if (duration == null || duration.isZero() || duration.isNegative()) {
                this.expiresAtMillis = 0L;
            } else {
                this.expiresAtMillis = System.currentTimeMillis() + duration.toMillis();
            }
            return this;
        }

        public Builder expiresAt(long expiresAtMillis) {
            this.expiresAtMillis = Math.max(0L, expiresAtMillis);
            return this;
        }

        public Builder locked(boolean locked) {
            this.locked = locked;
            return this;
        }

        public TeamSpec build() {
            return new TeamSpec(this);
        }
    }
}
