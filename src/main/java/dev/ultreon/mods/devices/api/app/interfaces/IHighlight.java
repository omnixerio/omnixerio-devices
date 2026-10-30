package dev.ultreon.mods.devices.api.app.interfaces;

import net.minecraft.ChatFormatting;

/**
 * @author MrCrayfish
 */
public interface IHighlight {
    ChatFormatting[] getKeywordFormatting(String text);
}
