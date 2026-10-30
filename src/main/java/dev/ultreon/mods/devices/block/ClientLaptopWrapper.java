package dev.ultreon.mods.devices.block;

import dev.ultreon.mods.devices.block.entity.ComputerBlockEntity;
import dev.ultreon.mods.devices.core.Laptop;
import net.minecraft.client.Minecraft;

public class ClientLaptopWrapper {

    public static void execute(ComputerBlockEntity laptop) {
        Minecraft.getInstance().setScreen(new Laptop(laptop));
//        Minecraft.getInstance().setScreen(new ModernLaptop(laptop));
    }
}
