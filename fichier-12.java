package com.darkgpt;

import com.darkgpt.config.ConfigManager;
import com.darkgpt.features.clicker.ClickerModule;
import com.darkgpt.features.combat.KillauraModule;
import com.darkgpt.features.esp.ESPModule;
import com.darkgpt.features.visuals.VisualsModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class DarkGPTClient implements ClientModInitializer {
    public static final String MOD_ID = "darkgpt";
    public static ClickerModule clicker = new ClickerModule();
    public static ESPModule esp = new ESPModule();
    public static KillauraModule killaura = new KillauraModule();
    public static VisualsModule visuals = new VisualsModule();

    @Override
    public void onInitializeClient() {
        ConfigManager.loadConfig();

        // Register Key Bindings
        KeyBindingHelper.registerKeyBinding(clicker.getToggleKey());
        KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.darkgpt.esp.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_Y,
            "category.darkgpt.esp"
        ));

        // Register Tick Events
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            clicker.onTick();
            killaura.onTick();
        });
    }
}