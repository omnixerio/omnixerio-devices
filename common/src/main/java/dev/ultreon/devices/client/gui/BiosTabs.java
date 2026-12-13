package dev.ultreon.devices.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public class BiosTabs extends AbstractContainerWidget {
    private ConfigurationScreen screen;
    private static final ResourceLocation TAB_ACTIVE = OmnixerioDevicesMod.id("bios_tab_active");
    private static final ResourceLocation TAB_INACTIVE = OmnixerioDevicesMod.id("bios_tab_inactive");

    private final List<BiosTab> tabs = new ArrayList<>();
    private BiosTab activeTab;

    public BiosTabs(int x, int y, int width, int height, Component component) {
        super(x, y, width, height, component);
    }

    public BiosTab addTab(BiosTab tab) {
        this.tabs.add(tab);
        if (this.activeTab == null) {
            this.activeTab = tab;
        }
        return tab;
    }

    public void init(ConfigurationScreen screen) {
        this.screen = screen;
    }

    public ConfigurationScreen getScreen() {
        return screen;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        activeTab.setX(this.getX() + 5);
        activeTab.setY(this.getY() + 24);
        activeTab.setWidth(getWidth() - 10);
        activeTab.setHeight(getHeight() - 40);
        activeTab.render(guiGraphics, mouseX, mouseY, partialTick);

        int dx = this.getX() + 10;
        int dy = this.getY() + 5;

        for (BiosTab tab : this.tabs) {
            guiGraphics.blitSprite(activeTab == tab ? TAB_ACTIVE : TAB_INACTIVE, dx, dy, 80, 20);
            guiGraphics.drawCenteredString(Minecraft.getInstance().font, tab.getTitle(), dx + 40, dy + 5, 0xFFFFFF);

            dx += 85;
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int dx = this.getX() + 5;
        int dy = this.getY() + 5;

        for (BiosTab tab : this.tabs) {
            if (mouseX >= dx && mouseX <= dx + 80 && mouseY >= dy && mouseY <= dy + 20) {
                this.activeTab = tab;
                return true;
            }
            dx += 85;
        }

        if (activeTab.isMouseOver(mouseX, mouseY))
            activeTab.mouseClicked(mouseX, mouseY, button);

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        activeTab.mouseReleased(mouseX, mouseY, button);

        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        if (activeTab.isMouseOver(mouseX, mouseY))
            activeTab.mouseMoved(mouseX, mouseY);

        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (activeTab.isMouseOver(mouseX, mouseY))
            activeTab.mouseScrolled(mouseX, mouseY, scrollX, scrollY);

        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (activeTab.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }

        if (keyCode == InputConstants.KEY_LEFT) {
            leftTab();
            return true;
        }

        if (keyCode == InputConstants.KEY_RIGHT) {
            rightTab();
            return true;
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        activeTab.keyReleased(keyCode, scanCode, modifiers);

        return super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        activeTab.charTyped(codePoint, modifiers);

        return super.charTyped(codePoint, modifiers);
    }

    private void leftTab() {
        activeTab = tabs.get((tabs.indexOf(activeTab) - 1 + tabs.size()) % tabs.size());
    }

    private void rightTab() {
        activeTab = tabs.get((tabs.indexOf(activeTab) + 1) % tabs.size());
    }

    @Override
    public List<? extends GuiEventListener> children() {
        return List.of();
    }
}
