
package com.retelar.client.modules;

import com.retelar.client.gui.RetelarScreen;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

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

            for (Entity entity : mc.level.entitiesForRendering()) {

                if (entity == mc.player || !entity.isAlive()) {
                    continue;
                }

                double size = RetelarScreen.hitboxSize;

                AABB original = entity.getBoundingBox();

                double centerX = (original.minX + original.maxX) / 2.0;
                double centerZ = (original.minZ + original.maxZ) / 2.0;

                double halfWidth =
                    (original.maxX - original.minX) * size / 2.0;

                AABB visualBox = new AABB(
                    centerX - halfWidth,
                    original.minY,
                    centerZ - halfWidth,
                    centerX + halfWidth,
                    original.maxY,
                    centerZ + halfWidth
                );

                // visualBox siap digunakan oleh renderer.
            }
        });
    }
}
