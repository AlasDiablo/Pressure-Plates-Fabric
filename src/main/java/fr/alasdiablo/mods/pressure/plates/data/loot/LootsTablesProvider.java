package fr.alasdiablo.mods.pressure.plates.data.loot;

import fr.alasdiablo.mods.pressure.plates.registry.PressurePlatesBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class LootsTablesProvider extends FabricBlockLootTableProvider {
    public LootsTablesProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        this.addDrop(PressurePlatesBlocks.OBSIDIAN_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_OBSIDIAN_PRESSURE_PLATE);

        this.addDrop(PressurePlatesBlocks.MOSSY_COBBLESTONE_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE);

        this.addDrop(PressurePlatesBlocks.NETHERRACK_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_NETHERRACK_PRESSURE_PLATE);

        this.addDrop(PressurePlatesBlocks.DIRT_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_DIRT_PRESSURE_PLATE);

        this.addDrop(PressurePlatesBlocks.SILENT_OAK_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_SPRUCE_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_BIRCH_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_JUNGLE_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_ACACIA_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_DARK_OAK_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_MANGROVE_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_CHERRY_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_CRIMSON_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_WARPED_PRESSURE_PLATE);

        this.addDrop(PressurePlatesBlocks.SILENT_STONE_PRESSURE_PLATE);
        this.addDrop(PressurePlatesBlocks.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE);
    }
}
