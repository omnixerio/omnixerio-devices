package dev.ultreon.devices.core.laptop.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.ultreon.devices.OmnixerioDevicesMod;
import dev.ultreon.devices.debug.DebugLog;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;


public class ClientLaptopScreen extends Screen {
    static final ResourceLocation LAPTOP_GUI = OmnixerioDevicesMod.id("textures/gui/laptop.png");
    private static final int BORDER = 10;
    private static final ResourceLocation LAPTOP_BEZELS = OmnixerioDevicesMod.id("laptop_bezels");
    private final ClientLaptop laptop;


    public ClientLaptopScreen(ClientLaptop laptop) {
        super(Component.translatable(laptop.toString()));
        this.laptop = laptop;
    }

    public static void renderBezels(final @NotNull GuiGraphics graphics, final int width, final int height) {
        renderBezels(graphics, width, height, ClientLaptop.DEVICE_WIDTH, ClientLaptop.DEVICE_HEIGHT);
    }

    public static void renderBezels(final @NotNull GuiGraphics graphics, final int width, final int height, final int deviceWidth, final int deviceHeight) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.setShaderTexture(0, LAPTOP_GUI);

        //*************************//
        //     Physical Screen     //
        //*************************//
        int posX = (width - deviceWidth) / 2;
        int posY = (height - deviceHeight) / 2;

        graphics.blitSprite(LAPTOP_BEZELS, posX, posY, deviceWidth, deviceHeight);

//        // Corners
//        graphics.blit(LAPTOP_GUI, posX, posY, 0, 0, BORDER, BORDER); // TOP-LEFT
//        graphics.blit(LAPTOP_GUI, posX + deviceWidth - BORDER, posY, 11, 0, BORDER, BORDER); // TOP-RIGHT
//        graphics.blit(LAPTOP_GUI, posX + deviceWidth - BORDER, posY + deviceHeight - BORDER, 11, 11, BORDER, BORDER); // BOTTOM-RIGHT
//        graphics.blit(LAPTOP_GUI, posX, posY + deviceHeight - BORDER, 0, 11, BORDER, BORDER); // BOTTOM-LEFT
//
//        // Edges
//        graphics.blit(LAPTOP_GUI, posX + BORDER, posY, ClientLaptop.SCREEN_WIDTH, BORDER, 10, 0, 1, BORDER, 256, 256); // TOP
//        graphics.blit(LAPTOP_GUI, posX + deviceWidth - BORDER, posY + BORDER, BORDER, ClientLaptop.SCREEN_HEIGHT, 11, 10, BORDER, 1, 256, 256); // RIGHT
//        graphics.blit(LAPTOP_GUI, posX + BORDER, posY + deviceHeight - BORDER, ClientLaptop.SCREEN_WIDTH, BORDER, 10, 11, 1, BORDER, 256, 256); // BOTTOM
//        graphics.blit(LAPTOP_GUI, posX, posY + BORDER, BORDER, ClientLaptop.SCREEN_HEIGHT, 0, 11, BORDER, 1, 256, 256); // LEFT
//
//        // Center
//        graphics.blit(LAPTOP_GUI, posX + BORDER, posY + BORDER, ClientLaptop.SCREEN_WIDTH, ClientLaptop.SCREEN_HEIGHT, 10, 10, 1, 1, 256, 256);

    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int posX = (width - ClientLaptop.DEVICE_WIDTH) / 2 + BORDER;
        int posY = (height - ClientLaptop.DEVICE_HEIGHT) / 2 + BORDER;
        super.render(graphics, mouseX, mouseY, partialTick);

        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        renderBezels(graphics, width, height);
        graphics.pose().translate(posX, posY, 0);
        laptop.render(graphics, mouseX-posX, mouseY-posY, partialTick);
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        int posX = (width - ClientLaptop.DEVICE_WIDTH) / 2 + BORDER;
        int posY = (height - ClientLaptop.DEVICE_HEIGHT) / 2 + BORDER;
        super.mouseMoved(mouseX, mouseY);
        laptop.mouseMoved(mouseX-posX, mouseY-posY);
        DebugLog.log(Arrays.toString(laptop.square));
    }
}
