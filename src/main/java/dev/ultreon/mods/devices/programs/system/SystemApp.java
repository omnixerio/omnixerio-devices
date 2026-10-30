package dev.ultreon.mods.devices.programs.system;

import dev.ultreon.mods.devices.api.app.Application;
import dev.ultreon.mods.devices.core.Laptop;

import org.jetbrains.annotations.Nullable;

/**
 * Created by Casey on 03-Aug-17.
 */
public abstract class SystemApp extends Application {
    private Laptop laptop;

    SystemApp() {
    }

    public void setLaptop(@Nullable Laptop laptop) {
        this.laptop = laptop;
    }

    @Nullable
    public Laptop getLaptop() {
        return laptop;
    }
}
