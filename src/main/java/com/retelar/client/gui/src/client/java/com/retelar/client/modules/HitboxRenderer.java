
package com.retelar.client.modules;

import com.retelar.client.gui.RetelarScreen;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class HitboxRenderer {

    private HitboxRenderer() {}

    public static void register() {

        WorldRenderEvents.AFTER_ENTITIES.register(context -> {

            Minecraft mc = Minecraft.getInstance();

            if (mc.player == null || mc.level == null) {
                return;
            }

            if (!RetelarScreen.hitboxEnabled) {
                return;
            }

            Vec3 camera = context.camera().getPosition();

            for (Entity entity : mc.level.entitiesForRendering()) {

                if (entity == mc.player || !entity.isAlive()) {
                    continue;
                }

                double size = RetelarScreen.hitboxSize;

                AABB box = entity.getBoundingBox();

                double centerX = (box.minX + box.maxX) / 2.0;
                double centerZ = (box.minZ + box.maxZ) / 2.0;

                double halfWidth =
                    (box.maxX - box.minX) / 2.0 * size;

                double height = box.maxY - box.minY;

                AABB visualBox = new AABB(
                    centerX - halfWidth,
                    box.minY,
                    centerZ - halfWidth,
                    centerX + halfWidth,
                    box.minY + height,
                    centerZ + halfWidth
                );

                // Rendering implementation must be connected
                // to the 1.21.11 world render pipeline here.
            }
        });
    }
}
