package dev.ultreon.mods.devices.client;

import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import dev.ultreon.mods.devices.api.print.IPrint;
import net.minecraft.resources.ResourceLocation;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public abstract class OmnixerioDevicesClient {
	private static OmnixerioDevicesClient instance;

	public OmnixerioDevicesClient() {
		instance = this;
	}

	public static OmnixerioDevicesClient getInstance() {
		return instance;
	}

	protected abstract Map<String, IPrint.Renderer> getRegisteredRenders();

	protected abstract void setRegisteredRenders(Map<String, IPrint.Renderer> map);

	public boolean registerPrint(ResourceLocation identifier, Class<? extends IPrint> classPrint) {
		OmnixerioDevicesMod.LOGGER.debug("Registering print: {}", identifier.toString());

		try {
			Constructor<? extends IPrint> constructor = classPrint.getConstructor();
			IPrint print = constructor.newInstance();
			Class<? extends IPrint.Renderer> classRenderer = print.getRenderer();
			try {
				IPrint.Renderer renderer = classRenderer.getConstructor().newInstance();
				Map<String, IPrint.Renderer> idToRenderer = getRegisteredRenders(); //ObfuscationReflectionHelper.getPrivateValue(PrintingManager.class, null, "registeredRenders");
				if (idToRenderer == null) {
					idToRenderer = new HashMap<>();
					setRegisteredRenders(idToRenderer);
					//ObfuscationReflectionHelper.setPrivateValue(PrintingManager.class, null, idToRenderer, "registeredRenders");
				}
				idToRenderer.put(identifier.toString(), renderer);
			} catch (InstantiationException e) {
				OmnixerioDevicesMod.LOGGER.error("The print renderer '{}' is missing an empty constructor and could not be registered!", classRenderer.getName());
				return false;
			}
			return true;
		} catch (Exception e) {
			OmnixerioDevicesMod.LOGGER.error("The print '{}' is missing an empty constructor and could not be registered!", classPrint.getName());
		}
		return false;
	}
}
