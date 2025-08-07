package fr.alasdiablo.mods.pressure.plates.data.lang;

import fr.alasdiablo.mods.pressure.plates.block.DirtPressurePlateBlock;
import fr.alasdiablo.mods.pressure.plates.block.MossyCobblestonePressurePlateBlock;
import fr.alasdiablo.mods.pressure.plates.block.NetherrackPressurePlateBlock;
import fr.alasdiablo.mods.pressure.plates.block.ObsidianPressurePlateBlock;
import fr.alasdiablo.mods.pressure.plates.registry.PressurePlatesBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class LanguagesProvider {
    private static abstract class Global extends FabricLanguageProvider {
        protected Global(FabricDataOutput output, String locale, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
            super(output, locale, registryLookup);
        }
    }

    public static class English {
        private static class Common extends Global {
            protected Common(FabricDataOutput output, String locale, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, locale, registryLookup);
            }

            @Override
            public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
                translationBuilder.add(PressurePlatesBlocks.OBSIDIAN_PRESSURE_PLATE.asItem(), "Obsidian Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_OBSIDIAN_PRESSURE_PLATE.asItem(), "Silent Obsidian Pressure Plate");

                translationBuilder.add(PressurePlatesBlocks.MOSSY_COBBLESTONE_PRESSURE_PLATE.asItem(), "Mossy Cobblestone Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE.asItem(), "Silent Mossy Cobblestone Pressure Plate");

                translationBuilder.add(PressurePlatesBlocks.NETHERRACK_PRESSURE_PLATE.asItem(), "Netherrack Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_NETHERRACK_PRESSURE_PLATE.asItem(), "Silent Netherrack Pressure Plate");

                translationBuilder.add(PressurePlatesBlocks.DIRT_PRESSURE_PLATE.asItem(), "Dirt Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_DIRT_PRESSURE_PLATE.asItem(), "Silent Dirt Pressure Plate");

                translationBuilder.add(ObsidianPressurePlateBlock.HOVER_TEXT_KEY, "Only detect players");
                translationBuilder.add(MossyCobblestonePressurePlateBlock.HOVER_TEXT_KEY, "Only detect living entities");
                translationBuilder.add(NetherrackPressurePlateBlock.HOVER_TEXT_KEY, "Only detect enemy entities");
                translationBuilder.add(DirtPressurePlateBlock.HOVER_TEXT_KEY, "Only detect passive entities");

                translationBuilder.add(PressurePlatesBlocks.SILENT_OAK_PRESSURE_PLATE.asItem(), "Silent Oak Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_SPRUCE_PRESSURE_PLATE.asItem(), "Silent Spruce Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_BIRCH_PRESSURE_PLATE.asItem(), "Silent Birch Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_JUNGLE_PRESSURE_PLATE.asItem(), "Silent Jungle Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_ACACIA_PRESSURE_PLATE.asItem(), "Silent Acacia Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_DARK_OAK_PRESSURE_PLATE.asItem(), "Silent Dark Oak Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_MANGROVE_PRESSURE_PLATE.asItem(), "Silent Mangrove Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_CHERRY_PRESSURE_PLATE.asItem(), "Silent Cherry Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_BAMBOO_PRESSURE_PLATE.asItem(), "Silent Bamboo Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_CRIMSON_PRESSURE_PLATE.asItem(), "Silent Crimson Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_WARPED_PRESSURE_PLATE.asItem(), "Silent Warped Pressure Plate");

                translationBuilder.add(PressurePlatesBlocks.SILENT_STONE_PRESSURE_PLATE.asItem(), "Silent Stone Pressure Plate");
                translationBuilder.add(PressurePlatesBlocks.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE.asItem(), "Silent Polished Blackstone Pressure Plate");
            }
        }

        public static class UnitedKingdom extends Common {
            public UnitedKingdom(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_gb", registryLookup);
            }
        }

        public static class UnitedStates extends Common {
            public UnitedStates(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_us", registryLookup);
            }
        }

        public static class Canada extends Common {
            public Canada(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_ca", registryLookup);
            }
        }

        public static class Australia extends Common {
            public Australia(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_au", registryLookup);
            }
        }

        public static class NewZealand extends Common {
            public NewZealand(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_nz", registryLookup);
            }
        }
    }

    public static class French {
        private static class Common extends Global {
            protected Common(FabricDataOutput output, String locale, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, locale, registryLookup);
            }

            @Override
            public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
                translationBuilder.add(PressurePlatesBlocks.OBSIDIAN_PRESSURE_PLATE.asItem(), "Plaque de pression en obsidienne");
                translationBuilder.add(PressurePlatesBlocks.SILENT_OBSIDIAN_PRESSURE_PLATE.asItem(), "Plaque de pression en obsidienne silencieuse");

                translationBuilder.add(PressurePlatesBlocks.MOSSY_COBBLESTONE_PRESSURE_PLATE.asItem(), "Plaque de pression en pierres moussues");
                translationBuilder.add(PressurePlatesBlocks.SILENT_MOSSY_COBBLESTONE_PRESSURE_PLATE.asItem(), "Plaque de pression en pierres moussues silencieuse");

                translationBuilder.add(PressurePlatesBlocks.NETHERRACK_PRESSURE_PLATE.asItem(), "Plaque de pression en netherrack");
                translationBuilder.add(PressurePlatesBlocks.SILENT_NETHERRACK_PRESSURE_PLATE.asItem(), "Plaque de pression en netherrack silencieuse");

                translationBuilder.add(PressurePlatesBlocks.DIRT_PRESSURE_PLATE.asItem(), "Plaque de pression en terre");
                translationBuilder.add(PressurePlatesBlocks.SILENT_DIRT_PRESSURE_PLATE.asItem(), "Plaque de pression en terre silencieuse");


                translationBuilder.add(ObsidianPressurePlateBlock.HOVER_TEXT_KEY, "Détecter uniquement les joueurs");
                translationBuilder.add(MossyCobblestonePressurePlateBlock.HOVER_TEXT_KEY, "Détecter uniquement les entités vivantes");
                translationBuilder.add(NetherrackPressurePlateBlock.HOVER_TEXT_KEY, "Détecter uniquement les entités ennemies");
                translationBuilder.add(DirtPressurePlateBlock.HOVER_TEXT_KEY, "Détecter uniquement les entités passives");

                translationBuilder.add(PressurePlatesBlocks.SILENT_OAK_PRESSURE_PLATE.asItem(), "Plaque de pression en chêne silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_SPRUCE_PRESSURE_PLATE.asItem(), "Plaque de pression en sapin silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_BIRCH_PRESSURE_PLATE.asItem(), "Plaque de pression en bouleau silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_JUNGLE_PRESSURE_PLATE.asItem(), "Plaque de pression en acajou silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_ACACIA_PRESSURE_PLATE.asItem(), "Plaque de pression en acacia silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_DARK_OAK_PRESSURE_PLATE.asItem(), "Plaque de pression en chêne noir silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_MANGROVE_PRESSURE_PLATE.asItem(), "Plaque de pression en palétuvier silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_CHERRY_PRESSURE_PLATE.asItem(), "Plaque de pression en cerisier silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_BAMBOO_PRESSURE_PLATE.asItem(), "Plaque de pression en bambou silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_CRIMSON_PRESSURE_PLATE.asItem(), "Plaque de pression en carmin silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_WARPED_PRESSURE_PLATE.asItem(), "Plaque de pression en biscornue silencieuse");

                translationBuilder.add(PressurePlatesBlocks.SILENT_STONE_PRESSURE_PLATE.asItem(), "Plaque de pression en pierre silencieuse");
                translationBuilder.add(PressurePlatesBlocks.SILENT_POLISHED_BLACKSTONE_PRESSURE_PLATE.asItem(), "Plaque de pression en pierre noire silencieuse");
            }
        }

        public static class France extends Common {
            public France(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "fr_fr", registryLookup);
            }
        }

        public static class Canada extends Common {
            public Canada(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "fr_ca", registryLookup);
            }
        }
    }
}
