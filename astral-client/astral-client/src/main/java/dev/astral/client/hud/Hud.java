package dev.astral.client.hud;

import dev.astral.client.module.Cps;
import dev.astral.client.module.Fullbright;
import dev.astral.client.module.ToggleSprint;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;

import java.util.ArrayList;
import java.util.List;

public final class Hud {
    private static final int COLOR = 0xFFE6E6FA;
    private static final int ACCENT = 0xFF9D8CFF;

    private static boolean visible = true;

    private Hud() {}

    public static void toggle() {
        visible = !visible;
    }

    public static void render(GuiGraphics graphics, DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();
        LocalPlayer player = client.player;
        if (!visible || player == null || client.options.hideGui) return;

        List<String> lines = new ArrayList<>();
        lines.add(client.getFps() + " FPS");
        lines.add(String.format("XYZ  %.1f / %.1f / %.1f", player.getX(), player.getY(), player.getZ()));
        lines.add("Facing  " + capitalize(player.getDirection().getName()));
        lines.add("CPS  " + Cps.left() + " | " + Cps.right());

        List<String> toggles = new ArrayList<>();
        if (ToggleSprint.isEnabled()) toggles.add("Sprint");
        if (Fullbright.isEnabled()) toggles.add("Fullbright");
        if (!toggles.isEmpty()) lines.add(String.join(" · ", toggles));

        var font = client.font;
        int x = 6;
        int y = 6;

        graphics.drawString(font, "✦ Astral", x, y, ACCENT, true);
        y += font.lineHeight + 3;

        for (String line : lines) {
            graphics.drawString(font, line, x, y, COLOR, true);
            y += font.lineHeight + 2;
        }
    }

    private static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
