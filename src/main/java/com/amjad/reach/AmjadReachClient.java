package com.amjad.reach;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class AmjadReachClient implements ClientModInitializer {
    private static KeyBinding openMenu;

    @Override
    public void onInitializeClient() {
        ReachConfig.load();
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.amjad_reach.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_L,
                "category.amjad_reach"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                if (client.isInSingleplayer() && client.player != null) {
                    client.openScreen(new ReachScreen());
                }
            }
        });
    }

    public static boolean isAllowed(MinecraftClient client) {
        return client != null && client.isInSingleplayer() && client.player != null;
    }
}
