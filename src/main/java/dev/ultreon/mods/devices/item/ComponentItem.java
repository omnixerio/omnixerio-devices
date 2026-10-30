package dev.ultreon.mods.devices.item;

import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ComponentItem extends Item {
    public ComponentItem(Properties pProperties) {
        super(pProperties);
    }

    public static boolean isComponent(ItemStack item) {
        return item.getItem() instanceof ComponentItem;
    }
}
