package ru.ozarakhsh.worldvision.ui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ScannerScreen extends Screen {
    private boolean selecting;

    public ScannerScreen() {
        super(Text.translatable("worldvision.menu.scanner"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 56;
        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.literal("Выбрать точку"), button -> selecting = true
        ).dimensions(x, y, 200, 22).build());
        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.literal("Подтвердить"), button -> this.close()
        ).dimensions(x, y + 30, 200, 22).build());
        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.literal("Отмена"), button -> {
                    selecting = false;
                    this.close();
                }
        ).dimensions(x, y + 60, 200, 22).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal(selecting ? "Выберите точку в мире" : "Сканер готов"),
                width / 2, height / 2 - 78, 0x66D9FF);
    }
}
