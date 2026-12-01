package ru.ozarakhsh.worldvision;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.ozarakhsh.worldvision.config.WorldVisionConfig;
import ru.ozarakhsh.worldvision.control.InputHandler;
import ru.ozarakhsh.worldvision.glove.VirtualGlove;

public final class WorldVisionClient implements ClientModInitializer {
    public static final String MOD_ID = "worldvision";
    private static final Logger LOGGER = LoggerFactory.getLogger("WorldVision");
    private static final VirtualGlove GLOVE = new VirtualGlove();

    @Override
    public void onInitializeClient() {
        WorldVisionConfig config = WorldVisionConfig.get();
        GLOVE.setVisible(config.gloveVisible);
        InputHandler.register(GLOVE);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            GLOVE.tick();
            if (GLOVE.isVisible() != config.gloveVisible) {
                config.gloveVisible = GLOVE.isVisible();
                config.save();
            }
        });

        LOGGER.info("WorldVision загружен: Сканируй. Копируй. Создавай.");
    }

    public static VirtualGlove getGlove() {
        return GLOVE;
    }
}
