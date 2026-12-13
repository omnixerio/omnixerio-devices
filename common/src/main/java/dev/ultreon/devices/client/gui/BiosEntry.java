package dev.ultreon.devices.client.gui;

import net.minecraft.client.gui.components.ObjectSelectionList;

public abstract class BiosEntry extends ObjectSelectionList.Entry<BiosEntry> {
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return false;
    }
}
