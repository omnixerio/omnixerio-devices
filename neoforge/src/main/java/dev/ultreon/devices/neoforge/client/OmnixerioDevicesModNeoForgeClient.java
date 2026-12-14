package dev.ultreon.devices.neoforge.client;

import dev.ultreon.devices.ClientModEvents;
import dev.ultreon.devices.OmnixerioDevicesMod;
import dev.ultreon.devices.client.gui.ConfigurationScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

public class OmnixerioDevicesModNeoForgeClient {
    public static void init(IEventBus modEventBus, ModContainer container) {
        modEventBus.addListener(OmnixerioDevicesModNeoForgeClient::onClientSetup);

        ClientModEvents.clientInit();

        if (!DatagenModLoader.isRunningDataGen()) {
            OmnixerioDevicesMod.LOGGER.info("Registering the reload listener.");
        }

        ClientModEvents.clientSetup();
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, back) -> new ConfigurationScreen(back));
    }

    private static void onClientSetup(FMLClientSetupEvent evt) {
        evt.enqueueWork(() -> {
            ClientModEvents.registerRenderers();
            ClientModEvents.registerItemProperties();
        });
    }
}
