package ru.ozarakhsh.worldvision.ui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class WorldVisionScreen extends Screen {
    public WorldVisionScreen() {
        super(Text.translatable("worldvision.menu.title"));
    }

    @Override
    protected void init() {
        int width = 132;
        int height = 22;
        int x = this.width / 2 - width / 2;
        int y = 42;

        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.translatable("worldvision.menu.scanner"), button -> { }
        ).dimensions(x, y, width, height).build());

        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.translatable("worldvision.menu.blueprints"), button -> { }
        ).dimensions(x, y + 28, width, height).build());

        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.translatable("worldvision.menu.hologram"), button -> { }
        ).dimensions(x, y + 56, width, height).build());

        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.translatable("worldvision.menu.ghost_building"), button -> { }
        ).dimensions(x, y + 84, width, height).build());

        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.translatable("worldvision.menu.glove"), button -> { }
        ).dimensions(x, y + 112, width, height).build());

        addDrawableChild(net.minecraft.client.gui.widget.ButtonWidget.builder(
                Text.translatable("worldvision.menu.settings"), button -> { }
        ).dimensions(x, y + 140, width, height).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.translatable("worldvision.menu.title"), this.width / 2, 18, 0x66D9FF);
    }
}
