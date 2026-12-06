package dev.astral.client.module;

import dev.astral.client.mixin.OptionInstanceAccessor;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

/** Hold-to-zoom by temporarily lowering the FOV option. Scroll adjusts the level. */
public final class Zoom {
    private static final double MIN_FACTOR = 0.05;
    private static final double MAX_FACTOR = 0.9;
    private static final double DEFAULT_FACTOR = 0.25;

    private static boolean active;
    private static boolean applied;
    private static int savedFov = 70;
    private static double target = DEFAULT_FACTOR;
    private static double current = 1.0;

    private Zoom() {}

    @SuppressWarnings("unchecked")
    private static void setFov(Minecraft client, int value) {
        ((OptionInstanceAccessor<Integer>) (Object) client.options.fov()).astral$setRawValue(value);
    }

    public static void tick(Minecraft client, KeyMapping key) {
        boolean wasActive = active;
        active = key.isDown();

        if (active && !wasActive) {
            target = DEFAULT_FACTOR;
            if (!applied) {
                savedFov = client.options.fov().get();
                applied = true;
            }
        }

        double goal = active ? target : 1.0;
        current += (goal - current) * 0.5; // ease in and out
        if (Math.abs(goal - current) < 0.01) current = goal;

        if (applied) {
            if (!active && current >= 1.0) {
                setFov(client, savedFov);
                applied = false;
            } else {
                setFov(client, Math.max(1, (int) Math.round(savedFov * current)));
            }
        }
    }

    /** Call from a scroll hook if you want scroll-to-adjust; returns true if consumed. */
    public static boolean scroll(double amount) {
        if (!active) return false;
        target = Math.max(MIN_FACTOR, Math.min(MAX_FACTOR, target - amount * 0.03));
        return true;
    }

    /** Restores the FOV option so the options file never saves the zoomed value. */
    public static void restore(Minecraft client) {
        if (applied) {
            setFov(client, savedFov);
            applied = false;
        }
    }
}
