package dev.ultreon.devices.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class BiosTab extends ObjectSelectionList<BiosEntry> {
    public static final ResourceLocation FRAME = OmnixerioDevicesMod.id("frame");

    private Component title;

    public BiosTab(Component title) {
        super(Minecraft.getInstance(), 10, 10, 0, 20);

        setRenderHeader(false, 0);
        this.title = title;
    }

    @Override
    public int getRowLeft() {
        return getX() + 5;
    }

    @Override
    public int getRowWidth() {
        return getWidth() - 10;
    }

    public int addEntry(BiosCategoryEntry entry) {
        return super.addEntry(entry);
    }
    public int addEntry(BiosConfigEntry entry) {
        return super.addEntry(entry);
    }

    public Component getTitle() {
        return title;
    }

    public void setTitle(Component title) {
        this.title = title;
    }

    @Override
    protected boolean scrollbarVisible() {
        return false;
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.blitSprite(FRAME, getX(), getY(), getWidth(), getHeight());

        super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);

        if (super.scrollbarVisible()) {
            int scrollBarX = this.getScrollbarPosition() - 9;
            int scrollHandleHeight = (int)((float)(this.height * this.height) / this.getMaxPosition());
            scrollHandleHeight = Mth.clamp(scrollHandleHeight, 32, this.height - 8);
            int scorllBarHandleY = (int)this.getScrollAmount() * (this.height - scrollHandleHeight) / this.getMaxScroll() + this.getY();
            if (scorllBarHandleY < this.getY()) {
                scorllBarHandleY = this.getY();
            }

            guiGraphics.fill(scrollBarX, scorllBarHandleY + 2, scrollBarX + 2, scorllBarHandleY + scrollHandleHeight - 2, 0xFF32426F);
        }
    }

    @Override
    protected void renderListBackground(GuiGraphics guiGraphics) {

    }

    @Override
    protected void renderListSeparators(GuiGraphics guiGraphics) {

    }

    @Override
    protected void renderSelection(GuiGraphics guiGraphics, int top, int width, int height, int outerColor, int innerColor) {

    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        boolean result = false;
        for (BiosEntry child : children()) {
            if (!result && child.isMouseOver(mouseX, mouseY)) {
                setSelected(child);
                setFocused(child);
                child.setFocused(true);
                child.mouseClicked(mouseX, mouseY, button);
                result = true;
            } else {
                child.setFocused(false);
            }
        }
        return result;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (BiosEntry child : children()) {
            if (child.mouseReleased(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        for (BiosEntry child : children()) {
            if (child.mouseScrolled(mouseX, mouseY, scrollX, scrollY)) {
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        BiosEntry selected = getSelected();
        if (selected != null && selected.keyPressed(keyCode, scanCode, modifiers))
            return true;

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        BiosEntry selected = getSelected();
        if (selected != null && selected.keyReleased(keyCode, scanCode, modifiers))
            return true;

        return super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        BiosEntry selected = getSelected();
        if (selected != null && selected.charTyped(codePoint, modifiers))
            return true;

        return super.charTyped(codePoint, modifiers);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        for (BiosEntry child : children()) {
            child.mouseMoved(mouseX, mouseY);
        }
    }
}
