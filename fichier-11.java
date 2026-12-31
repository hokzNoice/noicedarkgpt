package com.darkgpt.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_DIR = Paths.get("config/darkgpt");
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve("config.json");

    public static void loadConfig() {
        if (!Files.exists(CONFIG_DIR)) {
            try {
                Files.createDirectories(CONFIG_DIR);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (!Files.exists(CONFIG_FILE)) {
            saveDefaultConfig();
        }
    }

    public static void saveDefaultConfig() {
        JsonObject defaultConfig = new JsonObject();
        defaultConfig.addProperty("clicker.enabled", true);
        defaultConfig.addProperty("esp.enabled", true);
        defaultConfig.addProperty("combat.killaura.enabled", false);
        defaultConfig.addProperty("visuals.boxes", true);
        defaultConfig.addProperty("visuals.tracers", true);

        try {
            Files.writeString(CONFIG_FILE, GSON.toJson(defaultConfig));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static JsonObject getConfig() {
        try {
            String json = Files.readString(CONFIG_FILE);
            return JsonParser.parseString(json).getAsJsonObject();
        } catch (IOException e) {
            e.printStackTrace();
            return new JsonObject();
        }
    }
}