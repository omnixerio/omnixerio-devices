package com.ultreon.devices.fabric.client;

import com.ultreon.devices.ClientModEvents;
import net.fabricmc.api.ClientModInitializer;

public class DevicesFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientModEvents.clientInit();
        ClientModEvents.clientSetup();
    }
}
