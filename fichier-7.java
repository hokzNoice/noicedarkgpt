package com.darkgpt.mixins.client;

import com.darkgpt.features.esp.ESPModule;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class MixinEntityRenderDispatcher {
    @Inject(method = "render", at = @At("TAIL"))
    private void onRender(Entity entity, double x, double y, double z, float yaw, float tickDelta,
                         MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
        if (entity != null && !(entity instanceof PlayerEntity)) {
            ESPModule esp = new ESPModule();
            esp.renderEntityESP(entity, x, y, z, tickDelta, matrices, vertexConsumers, (EntityRenderDispatcher)(Object)this);
        }
    }
}