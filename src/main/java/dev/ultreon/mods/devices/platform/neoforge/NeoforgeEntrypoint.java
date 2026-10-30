package dev.ultreon.mods.devices.platform.neoforge;

//? neoforge {

/*import com.mojang.logging.LogUtils;
import dev.ultreon.mods.devices.LaunchException;
import dev.ultreon.mods.devices.ModTemplate;
import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import dev.ultreon.mods.devices.api.app.Application;
import dev.ultreon.mods.devices.api.print.IPrint;
import dev.ultreon.mods.devices.api.print.PrintingManager;
import dev.ultreon.mods.devices.core.Laptop;
import dev.ultreon.mods.devices.init.ModStats;
import dev.ultreon.mods.devices.init.RegistrationHandler;
import dev.ultreon.mods.devices.platform.neoforge.client.OmnixerioDevicesModNeoForgeClient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.util.ObfuscationReflectionHelper;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import org.slf4j.Logger;

import java.util.List;
import java.util.Map;

@Mod(ModTemplate.MOD_ID)
public class NeoforgeEntrypoint {
	public static final Logger LOGGER = LogUtils.getLogger();
	private final OmnixerioDevicesMod instance;

	public IEventBus modEventBus;


	public NeoforgeEntrypoint(IEventBus modEventBus, ModContainer container) throws LaunchException {
		super();

		this.modEventBus = modEventBus;
		this.modEventBus.register(BuiltinAppsRegistration.class);

		OmnixerioDevicesMod.preInit();

		// Common side stuff
		LOGGER.info("Initializing registration handler and mod config.");
		RegistrationHandler.register();
		this.modEventBus.addListener(this::fmlCommonSetup);
		this.modEventBus.addListener(this::fmlLoadComplete);

		// Server side stuff
		LOGGER.info("Registering server setup handler.");
		this.modEventBus.addListener(this::fmlServerSetup);

		// Client side stuff
		if (FMLEnvironment.dist.isClient()) {
			new OmnixerioDevicesModNeoForgeClient().init(modEventBus);
			if (!DatagenModLoader.isRunningDataGen()) {
				LOGGER.info("Registering the reload listener.");
//            ((ReloadableResourceManager) Minecraft.getInstance().getResourceManager()).registerReloadListener(this);
			}
		}

		// Register ourselves for server and other game events we are interested in
		LOGGER.info("Registering mod class to forge events.");
		instance = new OmnixerioDevicesMod() {
			@Override
			protected void registerApplicationEvent() {
				NeoforgeEntrypoint.this.modEventBus.post(new NeoForgeApplicationRegistration());
			}

			@Override
			public int getBurnTime(ItemStack stack, RecipeType<?> type) {
				return stack.getBurnTime(type);
			}

			@Override
			protected List<Application> getApplications() {
				return ObfuscationReflectionHelper.getPrivateValue(Laptop.class, null, "APPLICATIONS");
			}
		};
	}


	private void fmlCommonSetup(FMLCommonSetupEvent t) {
		this.instance.init();
	}

	private void fmlLoadComplete(FMLLoadCompleteEvent t) {
		this.instance.loadComplete();
		ModStats.init();
	}

	private void fmlServerSetup(FMLDedicatedServerSetupEvent t) {
		this.instance.serverSetup();
	}
}
*///?}
