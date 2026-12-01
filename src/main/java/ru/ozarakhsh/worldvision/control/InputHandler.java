package ru.ozarakhsh.worldvision.control;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import ru.ozarakhsh.worldvision.glove.VirtualGlove;

public final class InputHandler {
    private static KeyBinding toggleGlove;

    private InputHandler() {
    }

    public static void register(VirtualGlove glove) {
        toggleGlove = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.worldvision.toggle_glove",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_V,
                "category.worldvision"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (toggleGlove.wasPressed()) {
                glove.toggle();
            }
        });
    }
}
