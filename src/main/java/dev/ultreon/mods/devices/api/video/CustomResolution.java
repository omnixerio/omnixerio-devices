package dev.ultreon.mods.devices.api.video;

import dev.ultreon.mods.devices.programs.system.DisplayResolution;

public record CustomResolution(int width, int height) implements DisplayResolution {
}
