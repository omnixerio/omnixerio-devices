package dev.ultreon.mods.devices.platform.fabric;

//? fabric {

import dev.ultreon.mods.devices.ModTemplate;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import dev.ultreon.mods.devices.api.app.Application;
import dev.ultreon.mods.devices.api.print.IPrint;
import dev.ultreon.mods.devices.api.print.PrintingManager;
import dev.ultreon.mods.devices.core.Laptop;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entrypoint("main")
public class FabricEntrypoint extends OmnixerioDevicesMod implements ModInitializer {

	@Override
	public void onInitialize() {
		ModTemplate.onInitialize();
		FabricEventSubscriber.registerEvents();
	}

	@Override
	public int getBurnTime(ItemStack stack, RecipeType<?> type) {
		var burnTime = AbstractFurnaceBlockEntity.getFuel().get(stack.getItem());
		return burnTime == null ? 1600 : burnTime;
	}

	@Override
	protected void registerApplicationEvent() {
		var eve = FabricLoader.getInstance().getEntrypointContainers("devices:application_registration", FabricApplicationRegistration.class);
		EntrypointContainer<FabricApplicationRegistration> builtin = null;
		for (EntrypointContainer<FabricApplicationRegistration> fabricApplicationRegistrationEntrypointContainer : eve) {
			if (fabricApplicationRegistrationEntrypointContainer.getProvider().getMetadata().getId().equals("devices")) {
				builtin = fabricApplicationRegistrationEntrypointContainer;
			}
		}
		assert builtin != null;
		builtin.getEntrypoint().registerApplications();
		(eve = new ArrayList<>(eve)).remove(builtin);
		for (EntrypointContainer<FabricApplicationRegistration> fabricApplicationRegistrationEntrypointContainer : eve) {
			fabricApplicationRegistrationEntrypointContainer.getEntrypoint().registerApplications();
		}
	}

	@Override
	protected List<Application> getApplications() {
		return Laptop.getApplicationsForFabric();
	}
}
//?}
