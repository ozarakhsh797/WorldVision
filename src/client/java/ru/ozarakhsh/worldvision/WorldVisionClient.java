package ru.ozarakhsh.worldvision;

import net.fabricmc.api.ClientModInitializer;

public final class WorldVisionClient implements ClientModInitializer {
    public static final String MOD_ID = "worldvision";

    @Override
    public void onInitializeClient() {
        WorldVisionInitializer.initializeClient();
    }
}
