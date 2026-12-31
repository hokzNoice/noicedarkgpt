package com.darkgpt.features.visuals;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class VisualsModule {
    private boolean boxesEnabled = true;
    private boolean tracersEnabled = true;
    private boolean outlinesEnabled = true;

    public void renderEntityVisuals(Entity entity, double cameraX, double cameraY, double cameraZ,
                                   float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers) {
        if (entity == null || entity.isInvisible()) return;

        Box box = entity.getBoundingBox();
        Vec3d start = new Vec3d(box.minX, box.minY, box.minZ);
        Vec3d end = new Vec3d(box.maxX, box.maxY, box.maxZ);

        if (boxesEnabled) {
            drawESPBox(matrices, vertexConsumers, start, end, cameraX, cameraY, cameraZ, tickDelta, 0.0f, 1.0f, 0.0f, 0.5f);
        }

        if (tracersEnabled) {
            drawTracer(matrices, vertexConsumers, entity, cameraX, cameraY, cameraZ, tickDelta, 1.0f, 0.0f, 0.0f, 1.0f);
        }
    }

    private void drawESPBox(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Vec3d start, Vec3d end,
                           double cameraX, double cameraY, double cameraZ, float tickDelta, float red, float green, float blue, float alpha) {
        // Code de rendu des boîtes (utiliser BufferBuilder)
    }

    private void drawTracer(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Entity entity,
                           double cameraX, double cameraY, double cameraZ, float tickDelta, float red, float green, float blue, float alpha) {
        // Code de rendu des tracers (lignes du centre de l'écran vers l'entité)
    }

    public void setBoxesEnabled(boolean enabled) {
        boxesEnabled = enabled;
    }

    public void setTracersEnabled(boolean enabled) {
        tracersEnabled = enabled;
    }
}