package com.ayman.speardash;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpearDashMod implements ModInitializer {
    public static final String MOD_ID = "spear_dash_mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Spear Dash Mod initialized for Minecraft 26.2 on Java 25.");
    }
}
