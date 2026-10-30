package dev.ultreon.mods.devices.item;

import dev.ultreon.mods.devices.IDeviceType;
import dev.ultreon.mods.devices.ModDeviceTypes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
//? if forge || neoforge {
/*import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
*///?}

public class DeviceItem extends BlockItem implements IDeviceType {
    private final ModDeviceTypes deviceType;

    public DeviceItem(Block block, Properties properties, ModDeviceTypes deviceType) {
        super(block, properties.stacksTo(1));
        this.deviceType = deviceType;
    }


//    //? if forge || neoforge {
//    //This method is still bugged due to Forge.
//    @Nullable
//    @Override
//    public CompoundTag getShareTag(ItemStack stack) {
//        CompoundTag tag = new CompoundTag();
//        if (stack.get() != null && stack.getTag().contains("display", Tag.TAG_COMPOUND)) {
//            tag.put("display", Objects.requireNonNull(stack.getTag().get("display")));
//        }
//        return tag;
//    }
//    //?}

    public ModDeviceTypes getDeviceType() {
        return deviceType;
    }
}
