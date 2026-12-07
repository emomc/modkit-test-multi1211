package com.emc.emcmulti.fabric;

import net.fabricmc.api.ModInitializer;
import com.emc.emcmulti.CommonEntry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EMCTestMultiModFabric implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(CommonEntry.MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Fabric 入口：{}", CommonEntry.greeting());
    }
}
