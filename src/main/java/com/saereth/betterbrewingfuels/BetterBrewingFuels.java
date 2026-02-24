package com.saereth.betterbrewingfuels;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(BetterBrewingFuels.MODID)
public class BetterBrewingFuels {
    public static final String MODID = "betterbrewingfuels";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BetterBrewingFuels() {
        LOGGER.info("Better Brewing Fuels loaded");
    }
}
