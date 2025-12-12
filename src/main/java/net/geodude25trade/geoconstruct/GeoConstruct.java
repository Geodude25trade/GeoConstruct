package net.geodude25trade.geoconstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;
import net.geodude25trade.geoconstruct.block.ModBlocks;
import net.geodude25trade.geoconstruct.item.ModItems;

public class GeoConstruct implements ModInitializer {
    public static final String MOD_ID = "geoconstruct";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
    }
}
