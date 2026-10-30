//? if neoforge {
/*package dev.ultreon.mods.devices.platform.neoforge.client;

import dev.ultreon.mods.devices.ClientModEvents;
import dev.ultreon.mods.devices.api.print.IPrint;
import dev.ultreon.mods.devices.api.print.PrintingManager;
import dev.ultreon.mods.devices.client.OmnixerioDevicesClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.util.ObfuscationReflectionHelper;

import java.util.Map;

public class OmnixerioDevicesModNeoForgeClient extends OmnixerioDevicesClient {

	@Override
	@OnlyIn(Dist.CLIENT)
	protected void setRegisteredRenders(Map<String, IPrint.Renderer> map) {
		ObfuscationReflectionHelper.setPrivateValue(PrintingManager.class, null, map, "registeredRenders");
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	protected Map<String, IPrint.Renderer> getRegisteredRenders() {
		return ObfuscationReflectionHelper.getPrivateValue(PrintingManager.class, null, "registeredRenders");
	}

	public void init(IEventBus modEventBus) {
        ClientModEvents.clientSetup();
        modEventBus.addListener(OmnixerioDevicesModNeoForgeClient::onClientSetup);
    }

    private static void onClientSetup(FMLClientSetupEvent evt) {
        ClientModEvents.registerRenderers();
        ClientModEvents.registerItemProperties();
    }
}
*///?}
