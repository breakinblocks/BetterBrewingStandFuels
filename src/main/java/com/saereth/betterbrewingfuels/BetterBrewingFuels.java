package com.saereth.betterbrewingfuels;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(BetterBrewingFuels.MODID)
public class BetterBrewingFuels {
    public static final String MODID = "betterbrewingfuels";
    public static final Logger LOGGER = LogManager.getLogger();

    public BetterBrewingFuels() {
        LOGGER.info("Better Brewing Fuels loaded");
    }
}
