package dev.ultreon.devices.config;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;

public abstract class ConfigEntry<T> {
    private final Component name;
    private T value;

    protected ConfigEntry(Component name) {
        this.name = name;
    }

    public Component getName() {
        return name;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public abstract AbstractWidget createWidget();
}
