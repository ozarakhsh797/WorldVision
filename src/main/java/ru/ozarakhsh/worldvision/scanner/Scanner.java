package ru.ozarakhsh.worldvision.scanner;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import ru.ozarakhsh.worldvision.blueprint.Blueprint;

import java.util.HashMap;

public final class Scanner {
    public static final int MAX_SCAN_BLOCKS = 500_000;

    private final ScanSelection selection = new ScanSelection();

    public ScanSelection getSelection() {
        return selection;
    }

    public boolean isValidSize() {
        return selection.volume() > 0 && selection.volume() <= MAX_SCAN_BLOCKS;
    }

    public void selectPoint(BlockPos position) {
        if (selection.getFirst().isEmpty()) {
            selection.setFirst(position);
        } else if (selection.getSecond().isEmpty()) {
            selection.setSecond(position);
        }
    }

    public void cancel() {
        selection.clear();
    }

    public ScanResult scan(ClientWorld world) {
        if (!isValidSize()) {
            throw new IllegalArgumentException("Область пуста или превышает допустимый размер");
        }

        BlockPos minimum = selection.getMinimum();
        BlockPos maximum = selection.getMaximum();
        Blueprint blueprint = new Blueprint("Новая конструкция");

        for (int y = minimum.getY(); y <= maximum.getY(); y++) {
            for (int z = minimum.getZ(); z <= maximum.getZ(); z++) {
                for (int x = minimum.getX(); x <= maximum.getX(); x++) {
                    BlockPos worldPos = new BlockPos(x, y, z);
                    if (!world.isChunkLoaded(worldPos)) continue;

                    var state = world.getBlockState(worldPos);
                    blueprint.addBlock(
                            x - minimum.getX(),
                            y - minimum.getY(),
                            z - minimum.getZ(),
                            state
                    );
                }
            }
        }

        blueprint.setDimensions(
                maximum.getX() - minimum.getX() + 1,
                maximum.getY() - minimum.getY() + 1,
                maximum.getZ() - minimum.getZ() + 1
        );
        return new ScanResult(selection, blueprint);
    }
}
