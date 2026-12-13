package dev.ultreon.devices.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public class BiosCategoryEntry extends BiosEntry {
    private final Component name;

    public BiosCategoryEntry(Component name) {
        this.name = name;
    }

    @Override
    public @NotNull Component getNarration() {
        return name;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean hovering, float partialTick) {
        guiGraphics.drawString(Minecraft.getInstance().font, this.name, left + 5, top + 5, 0xFF2F82E7);
        guiGraphics.fill(left, top + 15, left + width, top + 16, 0xFF2F82E7);
    }
}
