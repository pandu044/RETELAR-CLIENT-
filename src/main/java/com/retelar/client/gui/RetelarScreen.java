
package com.retelar.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class RetelarScreen extends Screen {

    public static double hitboxSize = 0.6;
    public static int range = 3;

    public static boolean hitboxEnabled = false;
    public static boolean autoTotem = false;
    public static boolean elytraAssist = false;

    public RetelarScreen() {
        super(Component.literal("RETELAR CLIENT"));
    }

    @Override
    protected void init() {

        int x = width / 2 - 110;
        int y = height / 2 - 90;

        addRenderableWidget(Button.builder(
            Component.literal("HITBOX: " +
                (hitboxEnabled ? "ON" : "OFF")),
            b -> {
                hitboxEnabled = !hitboxEnabled;
                b.setMessage(Component.literal(
                    "HITBOX: " +
                    (hitboxEnabled ? "ON" : "OFF")
                ));
            }
        ).bounds(x, y, 220, 20).build());

        addRenderableWidget(new AbstractSliderButton(
            x, y + 25, 220, 20,
            Component.literal("Hitbox: " +
                String.format("%.1f", hitboxSize)),
            (hitboxSize - 0.6) / 2.4
        ) {
            @Override
            protected void updateMessage() {
                setMessage(Component.literal(
                    "Hitbox: " +
                    String.format("%.1f", hitboxSize)
                ));
            }

            @Override
            protected void applyValue() {
                hitboxSize = 0.6 + value * 2.4;
            }
        });

        addRenderableWidget(new AbstractSliderButton(
            x, y + 50, 220, 20,
            Component.literal("Range: " + range + " blocks"),
            (range - 3) / 7.0
        ) {
            @Override
            protected void updateMessage() {
                setMessage(Component.literal(
                    "Range: " + range + " blocks"
                ));
            }

            @Override
            protected void applyValue() {
                range = 3 + (int)Math.round(value * 7);
            }
        });

        addRenderableWidget(Button.builder(
            Component.literal("AUTO TOTEM: " +
                (autoTotem ? "ON" : "OFF")),
            b -> {
                autoTotem = !autoTotem;
                b.setMessage(Component.literal(
                    "AUTO TOTEM: " +
                    (autoTotem ? "ON" : "OFF")
                ));
            }
        ).bounds(x, y + 75, 220, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("ELYTRA ASSIST: " +
                (elytraAssist ? "ON" : "OFF")),
            b -> {
                elytraAssist = !elytraAssist;
                b.setMessage(Component.literal(
                    "ELYTRA ASSIST: " +
                    (elytraAssist ? "ON" : "OFF")
                ));
            }
        ).bounds(x, y + 100, 220, 20).build());

        addRenderableWidget(Button.builder(
            Component.literal("CLOSE"),
            b -> onClose()
        ).bounds(x, y + 130, 220, 20).build());
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(graphics, mouseX, mouseY, delta);

        int cx = width / 2;

        graphics.fill(
            cx - 130,
            height / 2 - 120,
            cx + 130,
            height / 2 + 85,
            0xEE101010
        );

        graphics.drawCenteredString(
            font,
            "RETELAR CLIENT",
            cx,
            height / 2 - 110,
            0xFFFF3030
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
