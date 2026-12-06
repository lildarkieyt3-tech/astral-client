package dev.astral.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.astral.client.hud.Hud;
import dev.astral.client.module.Cps;
import dev.astral.client.module.Fullbright;
import dev.astral.client.module.ToggleSprint;
import dev.astral.client.module.Zoom;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AstralClient implements ClientModInitializer {
    public static final String MOD_ID = "astralclient";
    public static final Logger LOGGER = LoggerFactory.getLogger("Astral Client");

    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

    private static KeyMapping zoomKey;
    private static KeyMapping fullbrightKey;
    private static KeyMapping sprintKey;
    private static KeyMapping hudKey;

    @Override
    public void onInitializeClient() {
        zoomKey = register("key.astralclient.zoom", GLFW.GLFW_KEY_C);
        fullbrightKey = register("key.astralclient.fullbright", GLFW.GLFW_KEY_B);
        sprintKey = register("key.astralclient.sprint", GLFW.GLFW_KEY_V);
        hudKey = register("key.astralclient.hud", GLFW.GLFW_KEY_H);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (fullbrightKey.consumeClick()) Fullbright.toggle(client);
            while (sprintKey.consumeClick()) ToggleSprint.toggle();
            while (hudKey.consumeClick()) Hud.toggle();

            Zoom.tick(client, zoomKey);
            ToggleSprint.tick(client);
            Cps.tick(client);
        });

        // Never let the extreme gamma / zoomed FOV values reach options.txt.
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            Fullbright.restore(client);
            Zoom.restore(client);
        });

        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath(MOD_ID, "hud"),
                Hud::render);

        LOGGER.info("Astral Client loaded.");
    }

    private static KeyMapping register(String translationKey, int key) {
        return KeyBindingHelper.registerKeyBinding(
                new KeyMapping(translationKey, InputConstants.Type.KEYSYM, key, CATEGORY));
    }
}
