package dev.crystalplayz.fpsunlimited;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FPSUnlimited implements ModInitializer {
    public static final String MOD_ID = "fps_unlimited";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("FPS Unlimited initialized. Vanilla visuals and gameplay remain unchanged.");
    }
}
