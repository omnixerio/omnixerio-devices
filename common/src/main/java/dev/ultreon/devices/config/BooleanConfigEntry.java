package dev.ultreon.devices.config;

import dev.ultreon.devices.client.gui.ToggleWidget;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;

public class BooleanConfigEntry extends ConfigEntry<Boolean> {
    private final Callback callback;

    public BooleanConfigEntry(Component name, boolean value, Callback callback) {
        super(name);
        this.callback = callback;
        setValue(value);
    }

    @Override
    public AbstractWidget createWidget() {
        ToggleWidget widget = new ToggleWidget(getValue());
        widget.setCallback(this::setValue);
        return widget;
    }

    @Override
    public void setValue(Boolean value) {
        if (callback != null) {
            callback.onValueChange(value);
        }

        super.setValue(value);
    }

    public interface Callback {
        void onValueChange(boolean value);
    }
}
