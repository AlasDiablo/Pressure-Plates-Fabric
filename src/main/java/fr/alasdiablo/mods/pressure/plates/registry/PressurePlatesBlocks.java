package fr.alasdiablo.mods.pressure.plates.registry;

import fr.alasdiablo.mods.pressure.plates.PressurePlates;
import fr.alasdiablo.mods.pressure.plates.PressurePlatesRegistries;
import fr.alasdiablo.mods.pressure.plates.block.*;
import fr.alasdiablo.mods.pressure.plates.item.HoverTextBlockItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

public class PressurePlatesBlocks {
    public static final Block OBSIDIAN_PRESSURE_PLATE = register(
            PressurePlatesRegistries.OBSIDIAN_PRESSURE_PLATE,
            ObsidianPressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new ObsidianPressurePlateBlock(false, blockRegistryKey)
    );
    public static final Block SILENT_OBSIDIAN_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_OBSIDIAN_PRESSURE_PLATE,
            ObsidianPressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new ObsidianPressurePlateBlock(true, blockRegistryKey)
    );

    public static final Block MOSSY_COBBLESTONE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.MOSSY_COBBLESTONE_PRESSURE_PLATE,
            MossyCobblestonePressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new MossyCobblestonePressurePlateBlock(false, blockRegistryKey)
    );
    public static final Block SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE,
            MossyCobblestonePressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new MossyCobblestonePressurePlateBlock(true, blockRegistryKey)
    );

    public static final Block DIRT_PRESSURE_PLATE = register(
            PressurePlatesRegistries.DIRT_PRESSURE_PLATE,
            DirtPressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new DirtPressurePlateBlock(false, blockRegistryKey)
    );
    public static final Block SILENT_DIRT_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_DIRT_PRESSURE_PLATE,
            DirtPressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new DirtPressurePlateBlock(true, blockRegistryKey)
    );

    public static final Block NETHERRACK_PRESSURE_PLATE = register(
            PressurePlatesRegistries.NETHERRACK_PRESSURE_PLATE,
            NetherrackPressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new NetherrackPressurePlateBlock(false, blockRegistryKey)
    );
    public static final Block SILENT_NETHERRACK_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_NETHERRACK_PRESSURE_PLATE,
            NetherrackPressurePlateBlock.HOVER_TEXT_KEY,
            blockRegistryKey -> new NetherrackPressurePlateBlock(true, blockRegistryKey)
    );

    public static final Block SILENT_OAK_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_OAK_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.OAK,
                    AbstractBlock.Settings.copy(Blocks.OAK_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_SPRUCE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_SPRUCE_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.SPRUCE,
                    AbstractBlock.Settings.copy(Blocks.SPRUCE_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_BIRCH_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_BIRCH_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.BIRCH,
                    AbstractBlock.Settings.copy(Blocks.BIRCH_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_JUNGLE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_JUNGLE_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.JUNGLE,
                    AbstractBlock.Settings.copy(Blocks.JUNGLE_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_ACACIA_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_ACACIA_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.ACACIA,
                    AbstractBlock.Settings.copy(Blocks.ACACIA_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_DARK_OAK_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_DARK_OAK_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.DARK_OAK,
                    AbstractBlock.Settings.copy(Blocks.DARK_OAK_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_MANGROVE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_MANGROVE_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.MANGROVE,
                    AbstractBlock.Settings.copy(Blocks.MANGROVE_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_CHERRY_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_CHERRY_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.CHERRY,
                    AbstractBlock.Settings.copy(Blocks.CHERRY_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_BAMBOO_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_BAMBOO_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.BAMBOO,
                    AbstractBlock.Settings.copy(Blocks.BAMBOO_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_CRIMSON_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_CRIMSON_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.CRIMSON,
                    AbstractBlock.Settings.copy(Blocks.CRIMSON_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_WARPED_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_WARPED_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.WARPED,
                    AbstractBlock.Settings.copy(Blocks.WARPED_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );

    public static final Block SILENT_STONE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_STONE_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.STONE,
                    AbstractBlock.Settings.copy(Blocks.STONE_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );
    public static final Block SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE = register(
            PressurePlatesRegistries.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE,
            blockRegistryKey -> new MuteablePressurePlateBlock(
                    BlockSetType.POLISHED_BLACKSTONE,
                    AbstractBlock.Settings.copy(Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE).registryKey(blockRegistryKey)
            )
    );


    private static Block register(String name, @NotNull Function<RegistryKey<Block>, Block> blockFactory) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(PressurePlates.MOD_ID, name));
        Block block = blockFactory.apply(blockKey);

        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(PressurePlates.MOD_ID, name));

        BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, blockItem);

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static Block register(String name, String hoverTextKey, @NotNull Function<RegistryKey<Block>, Block> blockFactory) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(PressurePlates.MOD_ID, name));
        Block block = blockFactory.apply(blockKey);

        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(PressurePlates.MOD_ID, name));

        BlockItem blockItem = new HoverTextBlockItem(block, new Item.Settings().registryKey(itemKey), hoverTextKey);
        Registry.register(Registries.ITEM, itemKey, blockItem);

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register((content) -> {
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, SILENT_DIRT_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, DIRT_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, SILENT_NETHERRACK_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, NETHERRACK_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, MOSSY_COBBLESTONE_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, SILENT_OBSIDIAN_PRESSURE_PLATE);
            content.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, OBSIDIAN_PRESSURE_PLATE);

            content.addAfter(Blocks.OAK_PRESSURE_PLATE, SILENT_OAK_PRESSURE_PLATE);
            content.addAfter(Blocks.STONE_PRESSURE_PLATE, SILENT_STONE_PRESSURE_PLATE);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register((content) -> {
            content.addAfter(Blocks.OAK_PRESSURE_PLATE, SILENT_OAK_PRESSURE_PLATE);
            content.addAfter(Blocks.SPRUCE_PRESSURE_PLATE, SILENT_SPRUCE_PRESSURE_PLATE);
            content.addAfter(Blocks.BIRCH_PRESSURE_PLATE, SILENT_BIRCH_PRESSURE_PLATE);
            content.addAfter(Blocks.JUNGLE_PRESSURE_PLATE, SILENT_JUNGLE_PRESSURE_PLATE);
            content.addAfter(Blocks.ACACIA_PRESSURE_PLATE, SILENT_ACACIA_PRESSURE_PLATE);
            content.addAfter(Blocks.DARK_OAK_PRESSURE_PLATE, SILENT_DARK_OAK_PRESSURE_PLATE);
            content.addAfter(Blocks.MANGROVE_PRESSURE_PLATE, SILENT_MANGROVE_PRESSURE_PLATE);
            content.addAfter(Blocks.CHERRY_PRESSURE_PLATE, SILENT_CHERRY_PRESSURE_PLATE);
            content.addAfter(Blocks.BAMBOO_PRESSURE_PLATE, SILENT_BAMBOO_PRESSURE_PLATE);
            content.addAfter(Blocks.CRIMSON_PRESSURE_PLATE, SILENT_CRIMSON_PRESSURE_PLATE);
            content.addAfter(Blocks.WARPED_PRESSURE_PLATE, SILENT_WARPED_PRESSURE_PLATE);

            content.addAfter(Blocks.STONE_PRESSURE_PLATE, SILENT_STONE_PRESSURE_PLATE);
            content.addAfter(Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE, SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE);
        });
    }
}
