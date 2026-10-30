package dev.ultreon.mods.devices.util;

import dev.ultreon.mods.devices.util.Colored;
import net.minecraft.world.item.DyeColor;

public interface Colorable extends Colored {
    DyeColor getColor();

    void setColor(DyeColor color);
}
