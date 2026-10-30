package dev.ultreon.mods.devices.init;

import dev.architectury.utils.Env;
import dev.architectury.utils.EnvExecutor;
import dev.ultreon.mods.devices.client.init.ModEntityRenderers;
import dev.ultreon.mods.devices.init.tags.ModBlockEntityTags;
import dev.ultreon.mods.devices.init.tags.ModBlockTags;
import dev.ultreon.mods.devices.init.tags.ModItemTags;

/**
 * @author MrCrayfish
 */
public class RegistrationHandler {
    public static void register() {
        ModBlockEntities.register();
        ModBlocks.register();
        ModCreativeTabs.register();
        ModDataComponents.register();
        ModEntities.register();
        ModItems.register();
        ModStats.register();
        ModSounds.register();
        ModRecipeSerializers.register();
        EnvExecutor.runInEnv(Env.CLIENT, () -> ModEntityRenderers::register);

        // Tags
        ModItemTags.init();
        ModBlockTags.init();
        ModBlockEntityTags.init();
    }
}
