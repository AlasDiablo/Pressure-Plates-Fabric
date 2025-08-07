package fr.alasdiablo.mods.pressure.plates.data.model;

import fr.alasdiablo.mods.pressure.plates.registry.PressurePlatesBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.data.*;
import net.minecraft.client.render.model.json.WeightedVariant;
import org.jetbrains.annotations.NotNull;

public class BlockModelProvider extends FabricModelProvider {
    public BlockModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        this.pressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.OBSIDIAN_PRESSURE_PLATE,
                Blocks.OBSIDIAN
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_OBSIDIAN_PRESSURE_PLATE,
                Blocks.OBSIDIAN
        );

        this.pressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.MOSSY_COBBLESTONE_PRESSURE_PLATE,
                Blocks.MOSSY_COBBLESTONE
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE,
                Blocks.MOSSY_COBBLESTONE
        );

        this.pressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.NETHERRACK_PRESSURE_PLATE,
                Blocks.NETHERRACK
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_NETHERRACK_PRESSURE_PLATE,
                Blocks.NETHERRACK
        );

        this.pressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.DIRT_PRESSURE_PLATE,
                Blocks.DIRT
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_DIRT_PRESSURE_PLATE,
                Blocks.DIRT
        );

        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_OAK_PRESSURE_PLATE,
                Blocks.OAK_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_SPRUCE_PRESSURE_PLATE,
                Blocks.SPRUCE_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_BIRCH_PRESSURE_PLATE,
                Blocks.BIRCH_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_JUNGLE_PRESSURE_PLATE,
                Blocks.JUNGLE_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_ACACIA_PRESSURE_PLATE,
                Blocks.ACACIA_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_DARK_OAK_PRESSURE_PLATE,
                Blocks.DARK_OAK_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_MANGROVE_PRESSURE_PLATE,
                Blocks.MANGROVE_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_CHERRY_PRESSURE_PLATE,
                Blocks.CHERRY_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_BAMBOO_PRESSURE_PLATE,
                Blocks.BAMBOO_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_CRIMSON_PRESSURE_PLATE,
                Blocks.CRIMSON_PLANKS
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_WARPED_PRESSURE_PLATE,
                Blocks.WARPED_PLANKS
        );


        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_STONE_PRESSURE_PLATE,
                Blocks.STONE
        );
        this.silentPressurePlateBlock(
                blockStateModelGenerator,
                PressurePlatesBlocks.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE,
                Blocks.POLISHED_BLACKSTONE
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

    }

    private void pressurePlateBlock(@NotNull BlockStateModelGenerator blockModels, Block pressurePlateBlock, Block plateMaterialBlock) {
        TextureMap textureMapping = TextureMap.texture(plateMaterialBlock);

        WeightedVariant pressurePlateUpModel = BlockStateModelGenerator.createWeightedVariant(
                Models.PRESSURE_PLATE_UP.upload(pressurePlateBlock, textureMapping, blockModels.modelCollector)
        );

        WeightedVariant pressurePlateDownModel = BlockStateModelGenerator.createWeightedVariant(
                Models.PRESSURE_PLATE_DOWN.upload(pressurePlateBlock, textureMapping, blockModels.modelCollector)
        );


        blockModels.blockStateCollector.accept(
                BlockStateModelGenerator.createPressurePlateBlockState(pressurePlateBlock, pressurePlateUpModel, pressurePlateDownModel)
        );
    }

    private void silentPressurePlateBlock(@NotNull BlockStateModelGenerator blockModels, Block pressurePlateBlock, Block plateMaterialBlock) {
        TextureMap textureMapping = TextureMap.texture(plateMaterialBlock);

        WeightedVariant silentPressurePlateUpModel = BlockStateModelGenerator.createWeightedVariant(
                ModModelTemplates.SILENT_PRESSURE_PLATE_UP.upload(pressurePlateBlock, textureMapping, blockModels.modelCollector)
        );

        WeightedVariant silentPressurePlateDownModel = BlockStateModelGenerator.createWeightedVariant(
                ModModelTemplates.SILENT_PRESSURE_PLATE_DOWN.upload(pressurePlateBlock, textureMapping, blockModels.modelCollector)
        );


        blockModels.blockStateCollector.accept(
                BlockStateModelGenerator.createPressurePlateBlockState(pressurePlateBlock, silentPressurePlateUpModel, silentPressurePlateDownModel)
        );
    }
}
