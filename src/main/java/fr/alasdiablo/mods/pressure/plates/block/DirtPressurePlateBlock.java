package fr.alasdiablo.mods.pressure.plates.block;

import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public class DirtPressurePlateBlock extends MuteablePressurePlateBlock {
    public static final String HOVER_TEXT_KEY = "item.dio_pressure_plates.dirt_pressure_plate.hover_text";

    public DirtPressurePlateBlock(boolean muted, RegistryKey<Block> blockKey) {
        super(Settings.create()
                        .registryKey(blockKey)
                        .mapColor(MapColor.DIRT_BROWN)
                        .strength(0.5F)
                        .sounds(BlockSoundGroup.GRAVEL)
                        .pistonBehavior(PistonBehavior.DESTROY)
                        .noCollision()
                        .solid(),
                muted
        );
    }

    @Override
    protected int getRedstoneOutput(@NotNull World world, @NotNull BlockPos pos) {
        return world.getEntitiesByClass(
                LivingEntity.class,
                BOX.offset(pos),
                EntityPredicates.EXCEPT_SPECTATOR
                        .and(entity -> !entity.canAvoidTraps())
                        .and(entity -> entity instanceof PassiveEntity)
        ).isEmpty() ? 0 : 15;
    }
}
