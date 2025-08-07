package fr.alasdiablo.mods.pressure.plates.block;

import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public class MossyCobblestonePressurePlateBlock extends MuteablePressurePlateBlock {
    public static final String HOVER_TEXT_KEY = "item.dio_pressure_plates.mossy_cobblestone_pressure_plate.hover_text";

    public MossyCobblestonePressurePlateBlock(boolean muted, RegistryKey<Block> blockKey) {
        super(Settings.create()
                        .registryKey(blockKey)
                        .mapColor(MapColor.STONE_GRAY)
                        .strength(2.0F, 6.0F)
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
        return world.getEntitiesByClass(
                LivingEntity.class,
                BOX.offset(pos),
                EntityPredicates.EXCEPT_SPECTATOR
                        .and(entity -> !entity.canAvoidTraps())
                        .and(entity -> !(entity instanceof PlayerEntity))
        ).isEmpty() ? 0 : 15;
    }
}
