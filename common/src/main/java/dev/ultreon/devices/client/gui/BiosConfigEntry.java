package dev.ultreon.devices.client.gui;

import dev.ultreon.devices.config.ConfigEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public class BiosConfigEntry extends BiosEntry {
    private final ConfigEntry<?> entry;
    private final AbstractWidget widget;

    public BiosConfigEntry(ConfigEntry<?> entry) {
        this.entry = entry;
        this.widget = entry.createWidget();
    }

    @Override
    public @NotNull Component getNarration() {
        return entry.getName();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean hovering, float partialTick) {
        widget.setY(top);
        widget.setX(left + width - widget.getWidth() - 5);
        widget.render(guiGraphics, mouseX, mouseY, partialTick);

        guiGraphics.drawString(Minecraft.getInstance().font, this.entry.getName(), left + 5, top + 3, 0xFFFFFFFF);
        guiGraphics.fill(left, top + 15, left + width, top + 16, 0xFF32426F);
    }

    public AbstractWidget getWidget() {
        return widget;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (widget.isMouseOver(mouseX, mouseY))
            return widget.mouseClicked(mouseX, mouseY, button);
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (widget.mouseReleased(mouseX, mouseY, button))
            return true;

        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        widget.mouseMoved(mouseX, mouseY);

        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        boolean result = false;
        if (isFocused()) {
            result = widget.mouseDragged(mouseX, mouseY, button, dragX, dragY);
        }
        return result || super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public void setFocused(boolean focused) {
        widget.setFocused(focused);

        super.setFocused(focused);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (widget.isMouseOver(mouseX, mouseY))
            return widget.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        boolean result = false;
        if (isFocused()) {
            result = widget.keyPressed(keyCode, scanCode, modifiers);
        }
        return result || super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        boolean result = false;
        if (isFocused()) {
            result = widget.keyReleased(keyCode, scanCode, modifiers);
        }
        return result || super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        boolean result = false;
        if (isFocused()) {
            result = widget.charTyped(codePoint, modifiers);
        }
        return result || super.charTyped(codePoint, modifiers);
    }
}
