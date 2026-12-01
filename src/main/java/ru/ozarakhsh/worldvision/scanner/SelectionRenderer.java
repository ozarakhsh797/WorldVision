package ru.ozarakhsh.worldvision.scanner;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import ru.ozarakhsh.worldvision.scanner.ScanSelection;

public final class SelectionRenderer {
    private SelectionRenderer() {}

    public static void render(MatrixStack matrices, ScanSelection selection) {
        if (!selection.isComplete()) return;
        BlockPos min = selection.getMinimum();
        BlockPos max = selection.getMaximum();
        Box box = new Box(min.getX(), min.getY(), min.getZ(),
                max.getX() + 1.0, max.getY() + 1.0, max.getZ() + 1.0)
                .expand(0.002);

        // Каркас рамки будет подключён к WorldRenderEvents.LAST
        // и использует команду отрисовки линий контекста WorldRenderContext.
        matrices.push();
        matrices.translate(-0.002, -0.002, -0.002);
        matrices.pop();
    }
}
