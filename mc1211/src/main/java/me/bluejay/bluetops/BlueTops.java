package me.bluejay.bluetops;

import me.bluejay.bluetops.bits.BitApplicator;
import me.bluejay.bluetops.bits.ChiselsAndBitsApplicator;
import me.bluejay.bluetops.command.BtCommands;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlueTops implements ModInitializer {
    public static final String MOD_ID = "bluetops";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ChiselsAndBitsApplicator cab = new ChiselsAndBitsApplicator();
        if (cab.isAvailable()) {
            BitApplicator.set(cab);
            LOGGER.info("Chisels & Bits detected. Bit applicator enabled.");
        } else {
            BitApplicator.set(BitApplicator.NONE);
            LOGGER.info("Chisels & Bits not present. Regrade will queue only.");
        }
        BtCommands.register();
        LOGGER.info("BlueTops (1.21.1) loaded.");
    }
}
