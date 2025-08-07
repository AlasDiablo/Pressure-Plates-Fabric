package fr.alasdiablo.mods.pressure.plates.data.tag;

import fr.alasdiablo.mods.pressure.plates.PressurePlates;
import fr.alasdiablo.mods.pressure.plates.PressurePlatesRegistries;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class BlocksTagsProvider extends FabricTagProvider<Block> {
    public BlocksTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.BLOCK, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(of(PressurePlatesRegistries.OBSIDIAN_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_OBSIDIAN_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.MOSSY_COBBLESTONE_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.NETHERRACK_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_NETHERRACK_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_STONE_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE))
                .build();

        getTagBuilder(BlockTags.SHOVEL_MINEABLE)
                .add(of(PressurePlatesRegistries.DIRT_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_DIRT_PRESSURE_PLATE))
                .build();

        getTagBuilder(BlockTags.AXE_MINEABLE)
                .add(of(PressurePlatesRegistries.SILENT_OAK_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_SPRUCE_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_BIRCH_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_JUNGLE_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_ACACIA_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_DARK_OAK_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_MANGROVE_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_CHERRY_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_CRIMSON_PRESSURE_PLATE))
                .add(of(PressurePlatesRegistries.SILENT_WARPED_PRESSURE_PLATE))
                .build();
    }

    @Contract("_ -> new")
    private static @NotNull Identifier of(String name) {
        return Identifier.of(PressurePlates.MOD_ID, name);
    }
}
