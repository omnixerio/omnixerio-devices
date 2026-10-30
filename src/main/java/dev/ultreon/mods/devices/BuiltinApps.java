package dev.ultreon.mods.devices;

import dev.architectury.platform.Platform;
import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import dev.ultreon.mods.devices.api.ApplicationManager;
import dev.ultreon.mods.devices.programs.BoatRacersApp;
import dev.ultreon.mods.devices.programs.NoteStashApp;
import dev.ultreon.mods.devices.programs.PixelPainterApp;
import dev.ultreon.mods.devices.programs.auction.MineBayApp;
import dev.ultreon.mods.devices.programs.email.EmailApp;
import dev.ultreon.mods.devices.programs.gitweb.GitWebApp;
import dev.ultreon.mods.devices.programs.snake.SnakeApp;
import dev.ultreon.mods.devices.programs.system.AppStore;
import dev.ultreon.mods.devices.programs.system.BankApp;
import dev.ultreon.mods.devices.programs.system.DiagnosticsApp;
import dev.ultreon.mods.devices.programs.system.FileBrowserApp;
import dev.ultreon.mods.devices.programs.system.SettingsApp;
import dev.ultreon.mods.devices.programs.themes.ThemesApp;

public class BuiltinApps {
    public static void registerBuiltinApps() {
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("diagnostics"), () -> DiagnosticsApp::new, true);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("settings"), () -> SettingsApp::new, true);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("file_browser"), () -> FileBrowserApp::new, true);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("gitweb"), () -> GitWebApp::new, false);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("note_stash"), () -> NoteStashApp::new, false);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("pixel_painter"), () -> PixelPainterApp::new, false);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("ender_mail"), () -> EmailApp::new, false);
        ApplicationManager.registerApplication(OmnixerioDevicesMod.id("app_store"), () -> AppStore::new, true);

        if (Platform.isDevelopmentEnvironment() || OmnixerioDevicesMod.EARLY_CONFIG.enableBetaApps) {
            ApplicationManager.registerApplication(OmnixerioDevicesMod.id("bank"), () -> BankApp::new, false);
            ApplicationManager.registerApplication(OmnixerioDevicesMod.id("boat_racers"), () -> BoatRacersApp::new, false);
            ApplicationManager.registerApplication(OmnixerioDevicesMod.id("mine_bay"), () -> MineBayApp::new, false);
            ApplicationManager.registerApplication(OmnixerioDevicesMod.id("snake"), () -> SnakeApp::new, false);
            ApplicationManager.registerApplication(OmnixerioDevicesMod.id("themes"), () -> ThemesApp::new, false);
        }
    }
}
