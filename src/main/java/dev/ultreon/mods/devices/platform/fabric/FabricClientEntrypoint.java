package dev.ultreon.mods.devices.platform.fabric;

//? fabric {
import dev.ultreon.mods.devices.ClientModEvents;
import dev.ultreon.mods.devices.ModTemplate;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import dev.ultreon.mods.devices.api.print.IPrint;
import dev.ultreon.mods.devices.api.print.PrintingManager;
import dev.ultreon.mods.devices.client.OmnixerioDevicesClient;
import net.fabricmc.api.ClientModInitializer;

import java.util.Map;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		ModTemplate.onInitializeClient();

		ClientModEvents.clientSetup();
		ClientModEvents.registerRenderers();
		ClientModEvents.registerItemProperties();
	}
}
//?}
