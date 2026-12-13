package dev.ultreon.devices.client.gui;

import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ToggleWidget extends AbstractWidget {
    public static final ResourceLocation OFF = OmnixerioDevicesMod.id("switch_off");
    public static final ResourceLocation ON = OmnixerioDevicesMod.id("switch_on");

    private boolean toggledOn;
    private Callback callback = ignored -> {};

    public ToggleWidget(boolean value) {
        super(0, 0, 30, 10, Component.empty());
        this.toggledOn = value;
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    public Callback getCallback() {
        return callback;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        setSize(30, 10);
        guiGraphics.blitSprite(toggledOn ? ON : OFF, getX(), getY(), 30, 10);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

    public boolean isToggledOn() {
        return toggledOn;
    }

    public void setToggledOn(boolean toggledOn) {
        this.toggledOn = toggledOn;
    }

    public interface Callback {
        void onToggle(boolean toggledOn);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        this.toggledOn = !this.toggledOn;
        this.callback.onToggle(this.toggledOn);

        return super.mouseClicked(mouseX, mouseY, button);
    }
}
