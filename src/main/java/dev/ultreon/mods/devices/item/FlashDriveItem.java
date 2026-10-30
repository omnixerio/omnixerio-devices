package dev.ultreon.mods.devices.item;

import dev.architectury.registry.registries.RegistrarManager;
import dev.ultreon.mods.devices.IDeviceType;
import dev.ultreon.mods.devices.ModDeviceTypes;
import dev.ultreon.mods.devices.OmnixerioDevicesMod;
import dev.ultreon.mods.devices.item.SubItems;
import dev.ultreon.mods.devices.util.Colored;
import net.minecraft.ChatFormatting;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import org.apache.commons.lang3.text.WordUtils;

import java.util.List;
import java.util.Objects;

public class FlashDriveItem extends Item implements Colored, SubItems, IDeviceType {

    private final DyeColor color;

    public FlashDriveItem(Properties properties, DyeColor color) {
        super(properties.rarity(Rarity.UNCOMMON).stacksTo(1));
        this.color = color;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag) {
        TextColor textColor = TextColor.fromRgb(this.color == DyeColor.BLACK ? 0xffffff : this.color.getTextColor());

        MutableComponent colorComponent = Component.literal(WordUtils.capitalize(this.color.getName().replace("_", " ")))
                .withStyle(style -> style.withBold(true).withColor(textColor));
        tooltip.add(Component.literal("Color: ").withStyle(ChatFormatting.GRAY).append(colorComponent));
    }

    @Override
    public NonNullList<ResourceLocation> getModels() {
        NonNullList<ResourceLocation> modelLocations = NonNullList.create();
        for (DyeColor color : DyeColor.values())
            modelLocations.add(OmnixerioDevicesMod.id(Objects.requireNonNull(RegistrarManager.getId(this, Registries.ITEM)).getPath().substring(5) + "/" + color.getName()));
        return modelLocations;
    }

    @Override
    public DyeColor getColor() {
        return color;
    }

    @Override
    public ModDeviceTypes getDeviceType() {
        return ModDeviceTypes.FLASH_DRIVE;
    }
}
