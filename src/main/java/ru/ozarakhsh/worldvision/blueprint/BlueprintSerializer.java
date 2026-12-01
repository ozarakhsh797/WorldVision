package ru.ozarakhsh.worldvision.blueprint;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.List;

public final class BlueprintSerializer {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private BlueprintSerializer() {}

    public static Blueprint load(String json) {
        Dto dto = GSON.fromJson(json, Dto.class);
        if (dto == null || dto.formatVersion != 1 || dto.name == null || dto.blocks == null) {
            throw new IllegalArgumentException("Поврежденный или неподдерживаемый файл схемы");
        }
        if (dto.blocks.size() > 2_000_000) {
            throw new IllegalArgumentException("Схема слишком большая");
        }

        Blueprint blueprint = new Blueprint(dto.name);
        blueprint.setDimensions(dto.width, dto.height, dto.length);
        for (BlueprintBlock block : dto.blocks) {
            if (block == null || block.blockId() == null || block.state() == null) {
                throw new IllegalArgumentException("Схема содержит поврежденный блок");
            }
            blueprint.restoreBlock(block);
        }
        return blueprint;
    }

    public record Dto(int formatVersion, String name, int width, int height, int length,
                      List<BlueprintBlock> blocks) {
        public Dto(Blueprint blueprint) {
            this(1, blueprint.getName(), blueprint.getWidth(), blueprint.getHeight(),
                    blueprint.getLength(), blueprint.getBlocks());
        }
    }
}
