package dev.ultreon.mods.devices.item;

import dev.ultreon.mods.devices.init.Battery;
import dev.ultreon.mods.devices.init.ModDataComponents;
import net.minecraft.world.item.Item;

public class BatteryCellItem extends Item {
    public static final int BATTERY_CAPACITY = 10000;

    public BatteryCellItem(Properties properties) {
        super(properties.component(ModDataComponents.BATTERY.get(), new Battery(BATTERY_CAPACITY, 0)));
    }
}
