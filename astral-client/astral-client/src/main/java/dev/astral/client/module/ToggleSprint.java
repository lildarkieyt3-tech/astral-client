package dev.astral.client.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class ToggleSprint {
    private static boolean enabled;

    private ToggleSprint() {}

    public static boolean isEnabled() {
        return enabled;
    }

    public static void toggle() {
        enabled = !enabled;
    }

    public static void tick(Minecraft client) {
        LocalPlayer player = client.player;
        if (!enabled || player == null) return;

        boolean movingForward = client.options.keyUp.isDown();
        boolean canSprint = player.getFoodData().getFoodLevel() > 6 || player.getAbilities().mayfly;

        if (movingForward && canSprint && !player.isShiftKeyDown() && !player.horizontalCollision
                && !player.isUsingItem()) {
            player.setSprinting(true);
        }
    }
}
