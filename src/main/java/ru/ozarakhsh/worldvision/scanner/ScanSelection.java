package ru.ozarakhsh.worldvision.scanner;

import net.minecraft.util.math.BlockPos;

import java.util.Optional;

public final class ScanSelection {
    private BlockPos first;
    private BlockPos second;

    public void setFirst(BlockPos position) {
        first = position == null ? null : position.toImmutable();
    }

    public void setSecond(BlockPos position) {
        second = position == null ? null : position.toImmutable();
    }

    public Optional<BlockPos> getFirst() {
        return Optional.ofNullable(first);
    }

    public Optional<BlockPos> getSecond() {
        return Optional.ofNullable(second);
    }

    public boolean isComplete() {
        return first != null && second != null;
    }

    public void clear() {
        first = null;
        second = null;
    }

    public BlockPos getMinimum() {
        if (!isComplete()) {
            throw new IllegalStateException("Выбор области не завершен");
        }
        return new BlockPos(
                Math.min(first.getX(), second.getX()),
                Math.min(first.getY(), second.getY()),
                Math.min(first.getZ(), second.getZ())
        );
    }

    public BlockPos getMaximum() {
        if (!isComplete()) {
            throw new IllegalStateException("Выбор области не завершен");
        }
        return new BlockPos(
                Math.max(first.getX(), second.getX()),
                Math.max(first.getY(), second.getY()),
                Math.max(first.getZ(), second.getZ())
        );
    }

    public long volume() {
        if (!isComplete()) return 0L;
        BlockPos minimum = getMinimum();
        BlockPos maximum = getMaximum();
        long width = (long) maximum.getX() - minimum.getX() + 1L;
        long height = (long) maximum.getY() - minimum.getY() + 1L;
        long length = (long) maximum.getZ() - minimum.getZ() + 1L;
        return width * height * length;
    }
}
