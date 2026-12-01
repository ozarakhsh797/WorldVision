package ru.ozarakhsh.worldvision;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WorldVisionInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("WorldVision");

    private WorldVisionInitializer() {
    }

    public static void initializeClient() {
        LOGGER.info("WorldVision загружен: Сканируй. Копируй. Создавай.");
    }
}
