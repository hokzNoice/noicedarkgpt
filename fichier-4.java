package com.darkgpt.features.clicker;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ClickerModule {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private boolean isActive = false;
    private final KeyBinding toggleKey = new KeyBinding(
        "key.darkgpt.clicker.toggle",
        InputUtil.Type.KEYSYM,
        GLFW.GLFW_KEY_R,
        "category.darkgpt.clicker"
    );

    public void onTick() {
        if (toggleKey.wasPressed()) {
            isActive = !isActive;
        }

        if (isActive && mc.player != null) {
            if (mc.player.getAttackCooldownProgress(0.5f) == 0) {
                mc.interactionManager.attackEntity(mc.player, 0);
            }
        }
    }

    public boolean isActive() {
        return isActive;
    }
}