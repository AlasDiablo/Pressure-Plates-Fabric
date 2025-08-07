package fr.alasdiablo.mods.pressure.plates.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.BlockState;
import net.minecraft.block.PressurePlateBlock;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

public class MuteablePressurePlateBlock extends PressurePlateBlock {
    private final boolean muted;

    public MuteablePressurePlateBlock(Settings settings, boolean muted) {
        super(BlockSetType.STONE, settings);
        this.muted = muted;
    }

    public MuteablePressurePlateBlock(BlockSetType type, Settings settings) {
        super(type, settings);
        this.muted = true;
    }


    @Override
    protected void updatePlateState(@Nullable Entity entity, World world, BlockPos pos, BlockState state, int output) {
        int signalStrength = this.getRedstoneOutput(world, pos);
        boolean isOutputtingSignal = output > 0;
        boolean needOutputSignal = signalStrength > 0;

        if (output != signalStrength) {
            BlockState blockState = this.setRedstoneOutput(state, signalStrength);
            world.setBlockState(pos, blockState, Block.NOTIFY_LISTENERS);
            this.updateNeighbors(world, pos);
            world.scheduleBlockRerenderIfNeeded(pos, state, blockState);
        }

        if (!needOutputSignal && isOutputtingSignal) {
            if (!this.muted) {
                world.playSound(null, pos, this.blockSetType.pressurePlateClickOff(), SoundCategory.BLOCKS);
            }
            world.emitGameEvent(entity, GameEvent.BLOCK_DEACTIVATE, pos);
        } else if (needOutputSignal && !isOutputtingSignal) {
            if (!this.muted) {
                world.playSound(null, pos, this.blockSetType.pressurePlateClickOn(), SoundCategory.BLOCKS);
            }
            world.emitGameEvent(entity, GameEvent.BLOCK_ACTIVATE, pos);
        }

        if (needOutputSignal) {
            world.scheduleBlockTick(new BlockPos(pos), this, this.getTickRate());
        }
    }
}
