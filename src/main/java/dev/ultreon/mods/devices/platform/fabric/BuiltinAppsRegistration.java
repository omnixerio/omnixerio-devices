//? if fabric {
package dev.ultreon.mods.devices.platform.fabric;

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import dev.ultreon.mods.devices.BuiltinApps;

@Entrypoint("devices:application_registration")
public class BuiltinAppsRegistration implements FabricApplicationRegistration {
    @Override
    public void registerApplications() {
        BuiltinApps.registerBuiltinApps();
    }
}
//?}
