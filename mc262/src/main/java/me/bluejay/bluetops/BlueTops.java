package me.bluejay.bluetops;

import me.bluejay.bluetops.command.BtCommands;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlueTops implements ModInitializer {
    public static final String MOD_ID = "bluetops";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        BtCommands.register();
        LOGGER.info("BlueTops (26.2) loaded.");
    }
}
