package ru.ozarakhsh.worldvision.scanner;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import ru.ozarakhsh.worldvision.blueprint.Blueprint;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ScanResult {
    private final ScanSelection selection;
    private final Blueprint blueprint;

    public ScanResult(ScanSelection selection, Blueprint blueprint) {
        this.selection = selection;
        this.blueprint = blueprint;
    }

    public Blueprint getBlueprint() {
        return blueprint;
    }

    public String getSummary() {
        return String.format("Размер: %d × %d × %d; блоков: %d; типов: %d",
                blueprint.getWidth(), blueprint.getHeight(), blueprint.getLength(),
                blueprint.getBlockCount(), blueprint.getTypeCount());
    }
}
