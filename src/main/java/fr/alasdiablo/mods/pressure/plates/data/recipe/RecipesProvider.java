package fr.alasdiablo.mods.pressure.plates.data.recipe;

import fr.alasdiablo.mods.pressure.plates.PressurePlates;
import fr.alasdiablo.mods.pressure.plates.registry.PressurePlatesBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class RecipesProvider extends FabricRecipeProvider {
    public RecipesProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registryLookup, RecipeExporter exporter) {
        return new RecipeGenerator(registryLookup, exporter) {
            @Override
            public void generate() {
                RegistryWrapper.Impl<Item> itemLookup = registries.getOrThrow(RegistryKeys.ITEM);

                this.offerPressurePlateRecipe(PressurePlatesBlocks.OBSIDIAN_PRESSURE_PLATE, Blocks.OBSIDIAN);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_OBSIDIAN_PRESSURE_PLATE, Blocks.OBSIDIAN);

                this.offerPressurePlateRecipe(PressurePlatesBlocks.MOSSY_COBBLESTONE_PRESSURE_PLATE, Blocks.MOSSY_COBBLESTONE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE, Blocks.MOSSY_COBBLESTONE);

                this.offerPressurePlateRecipe(PressurePlatesBlocks.NETHERRACK_PRESSURE_PLATE, Blocks.NETHERRACK);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_NETHERRACK_PRESSURE_PLATE, Blocks.NETHERRACK);

                this.offerPressurePlateRecipe(PressurePlatesBlocks.DIRT_PRESSURE_PLATE, Blocks.DIRT);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_DIRT_PRESSURE_PLATE, Blocks.DIRT);

                this.silentPressurePlate(PressurePlatesBlocks.SILENT_OAK_PRESSURE_PLATE, Blocks.OAK_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_SPRUCE_PRESSURE_PLATE, Blocks.SPRUCE_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_BIRCH_PRESSURE_PLATE, Blocks.BIRCH_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_JUNGLE_PRESSURE_PLATE, Blocks.JUNGLE_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_ACACIA_PRESSURE_PLATE, Blocks.ACACIA_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_DARK_OAK_PRESSURE_PLATE, Blocks.DARK_OAK_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_MANGROVE_PRESSURE_PLATE, Blocks.MANGROVE_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_CHERRY_PRESSURE_PLATE, Blocks.CHERRY_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_BAMBOO_PRESSURE_PLATE, Blocks.BAMBOO_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_CRIMSON_PRESSURE_PLATE, Blocks.CRIMSON_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_WARPED_PRESSURE_PLATE, Blocks.WARPED_PRESSURE_PLATE);

                this.silentPressurePlate(PressurePlatesBlocks.SILENT_STONE_PRESSURE_PLATE, Blocks.STONE_PRESSURE_PLATE);
                this.silentPressurePlate(PressurePlatesBlocks.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE, Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE);
            }

            private void silentPressurePlate(ItemConvertible pressurePlate, ItemConvertible material) {
                this.createShaped(RecipeCategory.REDSTONE, pressurePlate)
                        .input('P', material)
                        .input('W', ItemTags.WOOL)
                        .pattern("P")
                        .pattern("W")
                        .criterion(hasItem(material), conditionsFromItem(material))
                        .offerTo(this.exporter);

                this.createShapeless(RecipeCategory.REDSTONE, material)
                        .input(pressurePlate)
                        .criterion(hasItem(pressurePlate), conditionsFromItem(pressurePlate))
                        .offerTo(this.exporter);
            }
        };
    }

    @Override
    public String getName() {
        return "Dio's Pressure Plates - Recipe Provider";
    }
}
