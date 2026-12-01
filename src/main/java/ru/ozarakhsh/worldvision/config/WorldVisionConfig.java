package ru.ozarakhsh.worldvision.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class WorldVisionConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static WorldVisionConfig instance;

    public boolean gloveVisible = true;
    public boolean gloveAnimations = true;
    public boolean thirdPersonGlove = false;
    public boolean touchControls = false;
    public float interfaceScale = 1.0f;
    public float hologramOpacity = 0.45f;

    public int scanDistance = 64;
    public int maxAreaSize = 64;
    public int maxBlueprintSize = 500000;

    public static WorldVisionConfig get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static Path getPath() {
        return FabricLoader.getInstance().getConfigDir().resolve("worldvision.json");
    }

    private static WorldVisionConfig load() {
        Path path = getPath();
        if (Files.exists(path)) {
            try {
                String json = Files.readString(path, StandardCharsets.UTF_8);
                WorldVisionConfig loaded = GSON.fromJson(json, WorldVisionConfig.class);
                if (loaded != null) {
                    loaded.normalize();
                    return loaded;
                }
            } catch (IOException | RuntimeException ignored) {
                // Поврежденный файл не мешает запуску модa.
            }
        }
        return new WorldVisionConfig();
    }

    public void save() {
        normalize();
        Path path = getPath();
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(this), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
            // Настройки остаются в памяти до следующего сохранения.
        }
    }

    private void normalize() {
        interfaceScale = clamp(interfaceScale, 0.75f, 2.0f);
        hologramOpacity = clamp(hologramOpacity, 0.1f, 1.0f);
        scanDistance = Math.max(8, Math.min(256, scanDistance));
        maxAreaSize = Math.max(16, Math.min(256, maxAreaSize));
        maxBlueprintSize = Math.max(1000, Math.min(2_000_000, maxBlueprintSize));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
