package dev.astral.client.module;

import dev.astral.client.mixin.OptionInstanceAccessor;
import net.minecraft.client.Minecraft;

public final class Fullbright {
    private static final double BRIGHT_GAMMA = 16.0;

    private static boolean enabled;
    private static double savedGamma = 1.0;

    private Fullbright() {}

    public static boolean isEnabled() {
        return enabled;
    }

    @SuppressWarnings("unchecked")
    private static void set(Minecraft client, double value) {
        ((OptionInstanceAccessor<Double>) (Object) client.options.gamma()).astral$setRawValue(value);
    }

    public static void toggle(Minecraft client) {
        if (!enabled) {
            savedGamma = client.options.gamma().get();
            set(client, BRIGHT_GAMMA);
        } else {
            set(client, savedGamma);
        }
        enabled = !enabled;
    }

    /** Restores gamma so the options file never saves the extreme value. */
    public static void restore(Minecraft client) {
        if (enabled) {
            set(client, savedGamma);
            enabled = false;
        }
    }
}
