package dev.ultreon.devices.neoforge.client;

import dev.ultreon.devices.ClientModEvents;
import dev.ultreon.devices.client.gui.ConfigurationScreen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public class OmnixerioDevicesModNeoForgeClient {
    public static void init(IEventBus modEventBus, ModContainer container) {
        modEventBus.addListener(OmnixerioDevicesModNeoForgeClient::onClientSetup);

        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, back) -> new ConfigurationScreen(back));
    }

    private static void onClientSetup(FMLClientSetupEvent evt) {
        evt.enqueueWork(() -> {
            ClientModEvents.clientSetup();
            ClientModEvents.registerRenderers();
            ClientModEvents.registerItemProperties();
        });
    }
}
