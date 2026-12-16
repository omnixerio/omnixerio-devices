package dev.ultreon.devices.init;

import dev.architectury.registry.registries.Registrar;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

/**
 * @author MrCrayfish
 */
public class ModSounds {
    private static final Registrar<SoundEvent> REGISTER = OmnixerioDevicesMod.REGISTRIES.get().get(Registries.SOUND_EVENT);

    public static final RegistrySupplier<SoundEvent> PRINTING_INK = REGISTER.register(OmnixerioDevicesMod.id("printing_ink"), () -> SoundEvent.createVariableRangeEvent(OmnixerioDevicesMod.id("printing_ink")));
    public static final RegistrySupplier<SoundEvent> PRINTING_PAPER = REGISTER.register(OmnixerioDevicesMod.id("printing_paper"), () -> SoundEvent.createVariableRangeEvent(OmnixerioDevicesMod.id("printing_paper")));

    public static void register() {

    }
}
