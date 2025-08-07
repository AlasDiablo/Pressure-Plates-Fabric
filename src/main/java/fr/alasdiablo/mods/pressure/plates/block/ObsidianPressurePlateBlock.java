package fr.alasdiablo.mods.pressure.plates.block;

import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public class ObsidianPressurePlateBlock extends MuteablePressurePlateBlock {
    public static final String HOVER_TEXT_KEY = "item.dio_pressure_plates.obsidian_pressure_plate.hover_text";

    public ObsidianPressurePlateBlock(boolean muted, RegistryKey<Block> blockKey) {
        super(Settings.create()
                        .registryKey(blockKey)
                        .mapColor(MapColor.BLACK)
                        .strength(5.0f, 1200.0f)
                        .instrument(NoteBlockInstrument.BASEDRUM)
                        .pistonBehavior(PistonBehavior.DESTROY)
                        .noCollision()
                        .solid()
                        .requiresTool(),
                muted
        );
    }

    @Override
    protected int getRedstoneOutput(@NotNull World world, @NotNull BlockPos pos) {
        return getEntityCount(world, BOX.offset(pos), PlayerEntity.class) > 0 ? 15 : 0;
    }
}
