
package com.retelar.client;

import com.retelar.client.gui.RetelarScreen;
import com.retelar.client.modules.HitboxRenderer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;

import org.lwjgl.glfw.GLFW;

public final class RetelarClient implements ClientModInitializer {

    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {

        // Register Hitbox Renderer
        HitboxRenderer.register();

        // Register Menu Key (M)
        openMenuKey = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                "key.retelar.open_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_M,
                KeyMapping.Category.MISC
            )
        );

        // Menu Tick
        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (openMenuKey.consumeClick()) {

                if (client.screen == null) {
                    client.setScreen(new RetelarScreen());

                } else if (client.screen instanceof RetelarScreen) {
                    client.setScreen(null);
                }
            }
        });
    }
}
