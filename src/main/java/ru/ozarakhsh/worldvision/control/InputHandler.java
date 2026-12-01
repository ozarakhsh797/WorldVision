package ru.ozarakhsh.worldvision.control;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;
import ru.ozarakhsh.worldvision.glove.VirtualGlove;
import ru.ozarakhsh.worldvision.scanner.Scanner;

public final class InputHandler {
    private static KeyBinding toggleGlove;
    private static KeyBinding selectPoint;
    private static KeyBinding cancelSelection;

    private InputHandler() {
    }

    public static void register(VirtualGlove glove) {
        toggleGlove = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.worldvision.toggle_glove", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_L, "category.worldvision"));
        selectPoint = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.worldvision.select_point", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R, "category.worldvision"));
        cancelSelection = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.worldvision.cancel_selection", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_X, "category.worldvision"));

        Scanner scanner = new Scanner();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (toggleGlove.wasPressed()) glove.toggle();

            if (selectPoint.wasPressed() && client.world != null && client.crosshairTarget instanceof BlockHitResult hit
                    && hit.getType() == HitResult.Type.BLOCK) {
                scanner.selectPoint(hit.getBlockPos());
            }

            if (cancelSelection.wasPressed()) scanner.cancel();
        });
    }
}
