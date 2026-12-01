package ru.ozarakhsh.worldvision.blueprint;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public final class BlueprintManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path directory;

    public BlueprintManager() {
        directory = FabricLoader.getInstance().getConfigDir().resolve("worldvision").resolve("schemes");
    }

    public void ensureDirectory() throws IOException {
        Files.createDirectories(directory);
    }

    public Path getDirectory() {
        return directory;
    }

    public List<Path> listFiles() throws IOException {
        ensureDirectory();
        List<Path> files = new ArrayList<>();
        try (Stream<Path> stream = Files.list(directory)) {
            stream.filter(path -> path.getFileName().toString().endsWith(".json"))
                    .sorted().forEach(files::add);
        }
        return files;
    }

    public synchronized void save(Blueprint blueprint) throws IOException {
        ensureDirectory();
        String fileName = sanitize(blueprint.getName()) + ".json";
        Path target = directory.resolve(fileName);
        if (Files.exists(target)) {
            throw new IOException("Схема с таким названием уже существует");
        }
        String json = GSON.toJson(new BlueprintSerializer.Dto(blueprint));
        Path temporary = directory.resolve(fileName + ".tmp");
        Files.writeString(temporary, json, StandardCharsets.UTF_8);
        Files.move(temporary, target);
    }

    public synchronized boolean delete(String fileName) throws IOException {
        Path target = directory.resolve(sanitize(fileName));
        if (!target.getFileName().toString().endsWith(".json")) {
            throw new IOException("Недопустимый формат файла схемы");
        }
        return Files.deleteIfExists(target);
    }

    private String sanitize(String name) {
        String result = name == null ? "Схема" : name.trim();
        result = result.replaceAll("[^\\p{L}\\p{N}_ -]", "_");
        if (result.isBlank()) result = "Схема";
        if (result.length() > 80) result = result.substring(0, 80);
        return result;
    }
}
