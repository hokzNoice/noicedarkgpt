package com.darkgpt.features.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;

public class KillauraModule {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private boolean isActive = false;
    private int delay = 0;
    private final int maxDelay = 5;

    public void onTick() {
        if (!isActive || mc.player == null) return;

        delay++;

        if (delay >= maxDelay) {
            delay = 0;
            Entity target = findTarget();

            if (target != null) {
                mc.interactionManager.attackEntity(mc.player, target);
                mc.player.swingHand(Hand.MAIN_HAND);
            }
        }
    }

    private Entity findTarget() {
        double closestDistance = Double.MAX_VALUE;
        Entity target = null;

        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof LivingEntity && entity != mc.player && !(entity instanceof PlayerEntity)) {
                double distance = mc.player.squaredDistanceTo(entity);

                if (distance < closestDistance) {
                    closestDistance = distance;
                    target = entity;
                }
            }
        }

        return target;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}