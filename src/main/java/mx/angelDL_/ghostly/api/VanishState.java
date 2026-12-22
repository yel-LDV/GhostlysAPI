package mx.angelDL_.ghostly.api;

import java.util.Objects;

@Stable
public final class VanishState {
    public static final VanishState VISIBLE = new VanishState(0, VanishCause.OTHER, 0L, 0L);

    private final int level;
    private final VanishCause cause;
    private final long sinceMillis;
    private final long expiresAtMillis;

    public VanishState(int level, VanishCause cause, long sinceMillis, long expiresAtMillis) {
        this.level = Math.max(0, level);
        this.cause = cause == null ? VanishCause.OTHER : cause;
        this.sinceMillis = sinceMillis;
        this.expiresAtMillis = expiresAtMillis;
    }

    public int getLevel() {
        return level;
    }

    public boolean isVanished() {
        return level > 0 && !isExpired(System.currentTimeMillis());
    }

    public boolean isExpired(long nowMillis) {
        return expiresAtMillis > 0L && nowMillis >= expiresAtMillis;
    }

    public VanishCause getCause() {
        return cause;
    }

    public long getSinceMillis() {
        return sinceMillis;
    }

    public long getExpiresAtMillis() {
        return expiresAtMillis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VanishState)) return false;
        VanishState that = (VanishState) o;
        return level == that.level
                && sinceMillis == that.sinceMillis
                && expiresAtMillis == that.expiresAtMillis
                && cause == that.cause;
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, cause, sinceMillis, expiresAtMillis);
    }

    @Override
    public String toString() {
        return "VanishState{level=" + level + ", cause=" + cause
                + ", since=" + sinceMillis + ", expiresAt=" + expiresAtMillis + '}';
    }
}
