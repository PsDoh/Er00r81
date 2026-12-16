package com.psdoh.error422;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(Error422.MOD_ID)
public final class Error422 {
    public static final String MOD_ID = "error422";

    public Error422(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.addListener(AnomalyEvents::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(AnomalyEvents::onPlayerLogout);
    }
}
