package dev.ultreon.devices.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class SpinBoxWidget extends AbstractWidget {
    public static final ResourceLocation TEXTURE = OmnixerioDevicesMod.id("spin_box");
    public static final ResourceLocation UP = OmnixerioDevicesMod.id("spin_box_up");
    public static final ResourceLocation DOWN = OmnixerioDevicesMod.id("spin_box_down");

    private int value;
    private final int min;
    private final int max;
    private final EditBox editBox;

    private double partialValue;
    private Callback callback;

    public SpinBoxWidget(int value, int min, int max) {
        super(0, 0, 50, 12, Component.empty());
        this.value = value;
        this.min = min;
        this.max = max;
        this.editBox = new EditBox(Minecraft.getInstance().font, 0, 0, 50, 12, Component.empty());
        this.editBox.setValue(String.valueOf(value));
        this.editBox.setFilter(s -> {
            if (s.isEmpty()) return true;
            try {
                Integer.parseInt(s);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        });
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        setHeight(12);
        setWidth(80);
        graphics.blitSprite(TEXTURE, this.getX(), this.getY(), this.getWidth(), 12);

        if (mouseX >= this.getX() + getWidth() - 10 &&
                mouseX <=  this.getX() +  getWidth() - 2) {
            if (mouseY >= this.getY() + 1 && mouseY <= this.getY() + 5) {
                graphics.blitSprite(UP, this.getX() + getWidth() - 9, this.getY() + 2, 6, 3);
            } else if (mouseY >= this.getY() + 6 && mouseY <= this.getY() + 11) {
                graphics.blitSprite(DOWN, this.getX() + getWidth() - 9, this.getY() + 7, 6, 3);
            }
        }

        editBox.setX(this.getX() + 2);
        editBox.setY(this.getY() + 2);
        editBox.setWidth(this.getWidth() - 4);
        editBox.setHeight(10);
        editBox.setBordered(false);
        editBox.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void setFocused(boolean focused) {
        editBox.setFocused(focused);

        if (!focused)
            updateValue();

        super.setFocused(focused);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int left = this.getX() + getWidth() - 10;
        int right = this.getX() + getWidth() - 2;
        if (mouseX >= left && mouseX <= right) {
            if (mouseY >= this.getY() + 2 && mouseY <= this.getY() + 5) {
                up();
            } else if (mouseY >= this.getY() + 7 && mouseY <= this.getY() + 10) {
                down();
            }
            return true;
        }

        if (editBox.isMouseOver(mouseX, mouseY)) {
            return editBox.mouseClicked(mouseX, mouseY, button);
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void down() {
        if (value > min) value--;
        editBox.setValue(String.valueOf(value));
        partialValue = 0;
    }

    private void up() {
        if (value < max) value++;
        editBox.setValue(String.valueOf(value));
        partialValue = 0;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return editBox.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        return editBox.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == InputConstants.KEY_UP) {
            up();
            return true;
        }

        if (keyCode == InputConstants.KEY_DOWN) {
            down();
            return true;
        }

        if (keyCode == InputConstants.KEY_RETURN) {
            updateValue();
            return true;
        }

        return editBox.keyPressed(keyCode, scanCode, modifiers);
    }

    private void updateValue() {
        String s = editBox.getValue();
        try {
            int integer = Integer.parseInt(s);
            if (integer >= min && integer <= max) {
                this.value = integer;
                if (callback != null) {
                    callback.onValueChange(integer);
                }
            } else {
                this.editBox.setValue(String.valueOf(this.value));
            }
        } catch (NumberFormatException ignored) {
            this.editBox.setValue(String.valueOf(this.value));
        }
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (keyCode == InputConstants.KEY_UP || keyCode == InputConstants.KEY_DOWN) {
            return true;
        }

        return editBox.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        return editBox.charTyped(codePoint, modifiers);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        editBox.mouseMoved(mouseX, mouseY);

        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (isMouseOver(mouseX, mouseY)) {
            partialValue += scrollY;
            while (partialValue > 1) {
                if (value < max) value++;
                partialValue -= 1;
                if (partialValue < 0) partialValue = 0;
            }
            while (partialValue < -1) {
                if (value > min) value--;
                partialValue += 1;
                if (partialValue > 0) partialValue = 0;
            }
            editBox.setValue(String.valueOf(value));
            return true;
        }

        if (editBox.isMouseOver(mouseX, mouseY)) {
            return editBox.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
        }

        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    public interface Callback {
        void onValueChange(int value);
    }
}
