package dev.ultreon.mods.devices.block.entity;

import dev.ultreon.mods.devices.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class MacMaxXBlockEntity extends ComputerBlockEntity {
    public MacMaxXBlockEntity(BlockPos pWorldPosition, BlockState pBlockState) {
        super(ModBlockEntities.MAC_MAX_X.get(), pWorldPosition, pBlockState);
    }
}
