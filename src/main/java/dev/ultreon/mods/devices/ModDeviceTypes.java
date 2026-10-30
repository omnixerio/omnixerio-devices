package dev.ultreon.mods.devices;

import dev.ultreon.mods.devices.IDeviceType;
import org.jetbrains.annotations.Contract;

public enum ModDeviceTypes implements IDeviceType {
    COMPUTER, PRINTER, FLASH_DRIVE, ROUTER, SEAT, CLOCK;

    @Override
    @Contract(pure = true, value = "-> this")
    public ModDeviceTypes getDeviceType() {
        return this;
    }
}
