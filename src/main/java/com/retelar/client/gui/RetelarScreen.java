package com.retelar.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class RetelarScreen extends Screen {

    public RetelarScreen() {
        super(Component.literal("RETELAR CLIENT"));
    }

    @Override
    protected void init() {

        int x = width / 2 - 100;
        int y = height / 2 - 60;

        addRenderableWidget(
            Button.builder(
                Component.literal("HITBOX"),
                b -> {}
            ).bounds(x, y, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("RANGE"),
                b -> {}
            ).bounds(x, y + 25, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("KILL AURA - TRAINING"),
                b -> {}
            ).bounds(x, y + 50, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("AUTO TOTEM"),
                b -> {}
            ).bounds(x, y + 75, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("FLY PREVIEW"),
                b -> {}
            ).bounds(x, y + 100, 200, 20).build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {

        renderBackground(graphics, mouseX, mouseY, delta);

        graphics.drawCenteredString(
            font,
            "RETELAR CLIENT",
            width / 2,
            height / 2 - 90,
            0xFFFF3030
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
