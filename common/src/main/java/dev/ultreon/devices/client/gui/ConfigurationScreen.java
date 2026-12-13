package dev.ultreon.devices.client.gui;

import dev.ultreon.devices.DeviceConfig;
import dev.ultreon.devices.DevicesEarlyConfig;
import dev.ultreon.devices.OmnixerioDevicesMod;
import dev.ultreon.devices.config.BooleanConfigEntry;
import dev.ultreon.devices.config.IntegerConfigEntry;
import dev.ultreon.devices.core.laptop.client.ClientLaptop;
import dev.ultreon.devices.core.laptop.client.ClientLaptopScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ConfigurationScreen extends Screen {
    public static final int DEVICE_WIDTH = ClientLaptop.DEVICE_WIDTH - 8;
    public static final int DEVICE_HEIGHT = ClientLaptop.DEVICE_HEIGHT - 8;
    private final Screen back;
    private static final ResourceLocation BIOS_LOGO = OmnixerioDevicesMod.id("bios_logo");
    private int deviceWidth = DEVICE_WIDTH;
    private int deviceHeight = DEVICE_HEIGHT;
    private final BiosTabs tabs = new BiosTabs(0, 0, deviceWidth, deviceHeight - 40, Component.translatable("devices.screen.bios"));
    private final BiosTab generalTab;
    private final BiosTab devicesTab;
    private final BiosTab appsTab;

    public ConfigurationScreen(Screen back) {
        super(Component.translatable("devices.screen.bios"));
        this.back = back;

        DeviceConfig config = OmnixerioDevicesMod.getConfig();
        DevicesEarlyConfig earlyConfig = OmnixerioDevicesMod.EARLY_CONFIG;

        generalTab = tabs.addTab(new BiosTab(Component.translatable("devices.screen.bios.tab.general")));
        devicesTab = tabs.addTab(new BiosTab(Component.translatable("devices.screen.bios.tab.devices")));
        appsTab = tabs.addTab(new BiosTab(Component.translatable("devices.screen.bios.tab.apps")));

        generalTab.addEntry(new BiosCategoryEntry(Component.translatable("devices.screen.bios.tab.general.mod_behavior")));
        generalTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.general.mod_behavior.enable_experiments"), earlyConfig.enableBetaApps, value -> {
            earlyConfig.enableBetaApps = value;
            earlyConfig.save();
        })));
        generalTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.general.mod_behavior.enable_debug"), earlyConfig.enableDebugApps, value -> {
            earlyConfig.enableDebugApps = value;
            earlyConfig.save();
        })));
        generalTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.general.mod_behavior.debug"), config.debugButton, value -> {
            config.debugButton = value;
            config.save();
        })));

        //
        // Devices Tab
        //
        devicesTab.addEntry(new BiosCategoryEntry(Component.translatable("devices.screen.bios.tab.devices.router")));
        devicesTab.addEntry(new BiosConfigEntry(new IntegerConfigEntry(Component.translatable("devices.screen.bios.tab.devices.router.signalRange"), config.signalRange, 10, 100, value -> {
            config.signalRange = value;
            config.save();
        })));
        devicesTab.addEntry(new BiosConfigEntry(new IntegerConfigEntry(Component.translatable("devices.screen.bios.tab.devices.router.beaconInterval"), config.beaconInterval, 10, 100, value -> {
            config.beaconInterval = value;
            config.save();
        })));
        devicesTab.addEntry(new BiosConfigEntry(new IntegerConfigEntry(Component.translatable("devices.screen.bios.tab.devices.router.maxDevices"), config.maxDevices, 1, 64, value -> {
            config.maxDevices = value;
            config.save();
        })));

        devicesTab.addEntry(new BiosCategoryEntry(Component.translatable("devices.screen.bios.tab.devices.printer")));
        devicesTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.devices.printer.overridePrintSpeed"), config.overridePrintSpeed, value -> {
            config.overridePrintSpeed = value;
            config.save();
        })));
        devicesTab.addEntry(new BiosConfigEntry(new IntegerConfigEntry(Component.translatable("devices.screen.bios.tab.devices.printer.customPrintSpeed"), config.customPrintSpeed, 1, 600, value -> {
            config.customPrintSpeed = value;
            config.save();
        })));
        devicesTab.addEntry(new BiosConfigEntry(new IntegerConfigEntry(Component.translatable("devices.screen.bios.tab.devices.printer.maxPaperCount"), config.maxPaperCount, 1, 99, value -> {
            config.maxPaperCount = value;
            config.save();
        })));
        devicesTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.devices.printer.renderPrinted3D"), config.renderPrinted3D, value -> {
            config.renderPrinted3D = value;
            config.save();
        })));

        devicesTab.addEntry(new BiosCategoryEntry(Component.translatable("devices.screen.bios.tab.devices.laptop")));
        devicesTab.addEntry(new BiosConfigEntry(new IntegerConfigEntry(Component.translatable("devices.screen.bios.tab.devices.laptop.pingRate"), config.pingRate, 1, 200, value -> {
            config.pingRate = value;
            config.save();
        })));

        devicesTab.addEntry(new BiosCategoryEntry(Component.translatable("devices.screen.bios.tab.devices.clock")));
        devicesTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.devices.clock.clock24h"), config.clock24h, value -> {
            config.clock24h = value;
            config.save();
        })));

        //
        // Apps Tab
        //
        appsTab.addEntry(new BiosCategoryEntry(Component.translatable("devices.screen.bios.tab.apps.pixel_painter")));
        appsTab.addEntry(new BiosConfigEntry(new BooleanConfigEntry(Component.translatable("devices.screen.bios.tab.apps.pixel_painter.enable"), config.pixelPainterEnable, value -> {
            config.pixelPainterEnable = value;
            config.save();
        })));
    }

    @Override
    protected void init() {
        super.init();

        deviceWidth = Math.clamp(width, 120, 640);
        deviceHeight = Math.clamp(height, 120, 360);

        clearWidgets();
        tabs.init(this);
        addRenderableWidget(tabs);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        int posX = (width - deviceWidth) / 2;
        int posY = (height - deviceHeight) / 2;

        tabs.setWidth(deviceWidth);
        tabs.setHeight(deviceHeight - 24);
        tabs.setX(posX);
        tabs.setY(posY + 32);

        ClientLaptopScreen.renderBezels(guiGraphics, width, height, deviceWidth + 20, deviceHeight + 20);

        guiGraphics.fill(posX, posY, posX + deviceWidth, posY + deviceHeight, 0xFF010511);

        for (GuiEventListener widget : this.children()) {
            if (widget instanceof Renderable renderable)
                renderable.render(guiGraphics, mouseX, mouseY, partialTick);
        }

        guiGraphics.blitSprite(BIOS_LOGO, posX, posY, 117, 26);
        guiGraphics.drawString(font, "BIOS v" + OmnixerioDevicesMod.getModVersion(), posX + 117, posY + 5, 0xFF2163DB, false);
        guiGraphics.drawString(font, Component.translatable("devices.screen.bios.description").withStyle(style -> style.withItalic(true)), posX + 117, posY + 15, 0xFF2163DB, false);
        guiGraphics.fill(posX, posY + 26, posX + deviceWidth, posY + 28, 0xFF152550);

    }

    @Override
    public void onClose() {
        if (minecraft != null) {
            minecraft.setScreen(back);
        }
    }
}
