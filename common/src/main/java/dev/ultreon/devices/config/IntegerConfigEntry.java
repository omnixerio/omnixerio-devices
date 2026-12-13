package dev.ultreon.devices.config;

import dev.ultreon.devices.client.gui.SpinBoxWidget;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;

public class IntegerConfigEntry extends ConfigEntry<Integer> {
    private final Callback callback;
    private final int min;
    private final int max;

    public IntegerConfigEntry(Component name, int value, int min, int max, Callback callback) {
        super(name);
        this.min = min;
        this.max = max;
        this.callback = callback;
        setValue(value);
    }

    @Override
    public AbstractWidget createWidget() {
        SpinBoxWidget widget = new SpinBoxWidget(getValue(), min, max);
        widget.setCallback(this::setValue);
        return widget;
    }

    @Override
    public void setValue(Integer value) {
        if (callback != null) {
            callback.onValueChange(value);
        }

        super.setValue(value);
    }

    public interface Callback {
        void onValueChange(int value);
    }
}
