package ru.ozarakhsh.worldvision.blueprint;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Blueprint {
    private final String name;
    private int width;
    private int height;
    private int length;
    private final Map<String, Integer> typeCounts = new HashMap<>();
    private final List<BlueprintBlock> blocks = new ArrayList<>();

    public Blueprint(String name) {
        this.name = name;
    }

    public void addBlock(int x, int y, int z, BlockState state) {
        String id = Registries.BLOCK.getId(state.getBlock()).toString();
        blocks.add(new BlueprintBlock(x, y, z, id, state.toString()));
        typeCounts.merge(id, 1, Integer::sum);
    }

    public void setDimensions(int width, int height, int length) {
        this.width = width;
        this.height = height;
        this.length = length;
    }

    public String getName() { return name; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getLength() { return length; }
    public int getBlockCount() { return blocks.size(); }
    public int getTypeCount() { return typeCounts.size(); }
    public List<BlueprintBlock> getBlocks() { return blocks; }
}
