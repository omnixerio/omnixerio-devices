package dev.ultreon.mods.devices.client.init;

import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.ultreon.mods.devices.entity.renderer.SeatEntityRenderer;
import dev.ultreon.mods.devices.init.ModEntities;

public class ModEntityRenderers {
    static {
        EntityRendererRegistry.register(ModEntities.SEAT::get, SeatEntityRenderer::new);
    }

    public static void register() {

    }
}
