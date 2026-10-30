//? if fabric {
package dev.ultreon.mods.devices.platform.fabric;

import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import dev.ultreon.mods.devices.api.print.IPrint;
import dev.ultreon.mods.devices.api.print.PrintingManager;
import dev.ultreon.mods.devices.client.OmnixerioDevicesClient;

import java.util.Map;

public class OmnixerioDevicesFabricClient extends OmnixerioDevicesClient {
	public static void init() {
		new OmnixerioDevicesFabricClient();
	}

	@Override
	protected Map<String, IPrint.Renderer> getRegisteredRenders() {
		return PrintingManager.getRegisteredRenders();
	}

	@Override
	protected void setRegisteredRenders(Map<String, IPrint.Renderer> map) {
		PrintingManager.setRegisteredRenders(map);
	}
}
//?}
