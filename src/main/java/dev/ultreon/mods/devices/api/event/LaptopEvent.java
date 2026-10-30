package dev.ultreon.mods.devices.api.event;

import dev.architectury.event.Event;
import dev.architectury.event.EventFactory;
import dev.ultreon.mods.devices.api.TrayItemAdder;
import dev.ultreon.mods.devices.core.Laptop;

public interface LaptopEvent {
    Event<SetupTrayItems> SETUP_TRAY_ITEMS = EventFactory.createLoop();

    interface SetupTrayItems extends LaptopEvent {
        void setupTrayItems(Laptop laptop, TrayItemAdder trayItems);
    }
}
