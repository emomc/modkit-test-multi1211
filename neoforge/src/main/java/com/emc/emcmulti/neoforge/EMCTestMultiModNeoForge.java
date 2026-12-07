package com.emc.emcmulti.neoforge;

import com.mojang.logging.LogUtils;
import com.emc.emcmulti.CommonEntry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CommonEntry.MOD_ID)
public class EMCTestMultiModNeoForge {
    private static final Logger LOGGER = LogUtils.getLogger();

    public EMCTestMultiModNeoForge(IEventBus modEventBus) {
        LOGGER.info("NeoForge 入口：{}", CommonEntry.greeting());
    }
}
