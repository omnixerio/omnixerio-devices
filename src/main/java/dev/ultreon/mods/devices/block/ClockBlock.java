package dev.ultreon.mods.devices.block;

import com.mojang.serialization.MapCodec;
import dev.ultreon.mods.devices.ModDeviceTypes;
import dev.ultreon.mods.devices.block.entity.ClockBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ClockBlock extends DeviceBlock.Colored {
    private static final VoxelShape[] BODY_BOUNDING_BOX = {
            box(4, 0, 2, 12, 7, 14),
            box(2, 0, 4, 14, 7, 12),
            box(4, 0, 2, 12, 7, 14),
            box(2, 0, 4, 14, 7, 12)
    };

    public ClockBlock(Properties properties, DyeColor color) {
        super(properties, color, ModDeviceTypes.CLOCK);
    }

    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return switch (pState.getValue(FACING)) {
            case EAST -> BODY_BOUNDING_BOX[0];
            case NORTH -> BODY_BOUNDING_BOX[1];
            case WEST -> BODY_BOUNDING_BOX[2];
            case SOUTH -> BODY_BOUNDING_BOX[3];
            default -> BODY_BOUNDING_BOX[0];
        };
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ClockBlockEntity(pos, state);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(properties1 -> new ClockBlock(properties, color));
    }
}
