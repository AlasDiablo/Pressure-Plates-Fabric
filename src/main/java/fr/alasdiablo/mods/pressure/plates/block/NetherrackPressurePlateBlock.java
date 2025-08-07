package fr.alasdiablo.mods.pressure.plates.block;

import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public class NetherrackPressurePlateBlock extends MuteablePressurePlateBlock {
    public static final String HOVER_TEXT_KEY = "item.dio_pressure_plates.netherrack_pressure_plate.hover_text";

    public NetherrackPressurePlateBlock(boolean muted, RegistryKey<Block> blockKey) {
        super(Settings.create()
                        .registryKey(blockKey)
                        .mapColor(MapColor.DARK_RED)
                        .strength(0.4F)
                        .instrument(NoteBlockInstrument.BASEDRUM)
                        .pistonBehavior(PistonBehavior.DESTROY)
                        .sounds(BlockSoundGroup.NETHERRACK)
                        .noCollision()
                        .solid()
                        .requiresTool(),
                muted
        );
        this.soundGroup = BlockSoundGroup.NETHERRACK;
    }

    @Override
    protected int getRedstoneOutput(@NotNull World world, @NotNull BlockPos pos) {
        return world.getEntitiesByClass(
                LivingEntity.class,
                BOX.offset(pos),
                EntityPredicates.EXCEPT_SPECTATOR
                        .and(entity -> !entity.canAvoidTraps())
                        .and(entity -> entity instanceof Monster)
        ).isEmpty() ? 0 : 15;
    }
}
