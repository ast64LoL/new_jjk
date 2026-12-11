package com.ultimatesorcery.jjk;

import com.ultimatesorcery.jjk.network.AbilityNetworking;
import com.ultimatesorcery.jjk.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UltimateSorcery implements ModInitializer {
    public static final String MOD_ID = "ultimate_sorcery";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override public void onInitialize() {
        ModItems.register();
        AbilityNetworking.registerServer();
        LOGGER.info("Ultimate Sorcery loaded. Cursed techniques await.");
    }
}
