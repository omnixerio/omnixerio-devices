package dev.ultreon.devices.fabric.client;

import dev.ultreon.devices.ClientModEvents;
import net.fabricmc.api.ClientModInitializer;

public class OmnixerioDevicesModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        if (System.getProperty("renderdoc.path") != null)
            System.load(System.getProperty("renderdoc.path"));

        ClientModEvents.clientInit();
        ClientModEvents.clientSetup();
        ClientModEvents.registerRenderers();
        ClientModEvents.registerItemProperties();
    }
}
