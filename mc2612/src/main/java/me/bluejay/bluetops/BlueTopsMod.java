package me.bluejay.bluetops;

import me.bluejay.bluetops.bits.BitApplicator;
import me.bluejay.bluetops.bits.ChiselsAndBitsApplicator;
import me.bluejay.bluetops.command.BtCommands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlueTopsMod implements ModInitializer {
    public static final String MOD_ID = "bluetops";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Install the applicator if C&B is present, but do not touch its API here.
        // Resolving (or getEntrypointContainers) during onInitialize re-enters Scena/C&B
        // construction and triggers "Can not setup API twice!".
        if (FabricLoader.getInstance().isModLoaded("chiselsandbits")) {
            BitApplicator.set(new ChiselsAndBitsApplicator());
            LOGGER.info("Chisels & Bits detected. Bit applicator installed (API resolved on first use).");
        } else {
            BitApplicator.set(BitApplicator.NONE);
            LOGGER.info("Chisels & Bits not present. Regrade will queue only.");
        }
        BtCommands.register();
        ModItems.register();
        ModTabs.register();
        ItemHandlers.register();
        LOGGER.info("BlueTops (26.1.2) loaded.");
    }
}
