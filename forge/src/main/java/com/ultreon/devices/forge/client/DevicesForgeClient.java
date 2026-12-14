package com.ultreon.devices.forge.client;

import com.ultreon.devices.ClientModEvents;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class DevicesForgeClient {
    private final IEventBus modEventBus;

    public DevicesForgeClient(IEventBus modEventBus) {
        this.modEventBus = modEventBus;

        ClientModEvents.clientInit();

        this.modEventBus.addListener(this::fmlClientSetup);
    }

    private void fmlClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(ClientModEvents::clientSetup);
    }
}
