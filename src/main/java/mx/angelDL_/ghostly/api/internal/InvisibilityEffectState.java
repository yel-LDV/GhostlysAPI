package mx.angelDL_.ghostly.api.internal;

public final class InvisibilityEffectState {
    private final int durationTicks;
    private final int amplifier;
    private final boolean ambient;
    private final boolean particles;

    public InvisibilityEffectState(int durationTicks, int amplifier, boolean ambient) {
        this(durationTicks, amplifier, ambient, true);
    }

    public InvisibilityEffectState(int durationTicks, int amplifier, boolean ambient, boolean particles) {
        this.durationTicks = durationTicks;
        this.amplifier = amplifier;
        this.ambient = ambient;
        this.particles = particles;
    }

    public int getDurationTicks() {
        return durationTicks;
    }

    public int getAmplifier() {
        return amplifier;
    }

    public boolean isAmbient() {
        return ambient;
    }

    public boolean hasParticles() {
        return particles;
    }

    public boolean isInfinite() {
        return durationTicks < 0 || durationTicks == Integer.MAX_VALUE;
    }
}