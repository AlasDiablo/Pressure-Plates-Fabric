package fr.alasdiablo.mods.pressure.plates;

import fr.alasdiablo.mods.pressure.plates.data.lang.LanguagesProvider;
import fr.alasdiablo.mods.pressure.plates.data.loot.LootsTablesProvider;
import fr.alasdiablo.mods.pressure.plates.data.model.BlockModelProvider;
import fr.alasdiablo.mods.pressure.plates.data.recipe.RecipesProvider;
import fr.alasdiablo.mods.pressure.plates.data.tag.BlocksTagsProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PressurePlatesDataGenerator implements DataGeneratorEntrypoint {
    public static final Logger LOGGER = LoggerFactory.getLogger(PressurePlates.MOD_ID + "_client_data_generator");

    @Override
    public void onInitializeDataGenerator(@NotNull FabricDataGenerator fabricDataGenerator) {
        LOGGER.debug("Start data generator");
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        LOGGER.debug("Add Client Provider");

        LOGGER.debug("Add Block State and Block Model Provider");
        pack.addProvider(BlockModelProvider::new);

        LOGGER.debug("Add Common Provider");

        LOGGER.debug("Add Language Provider");
        pack.addProvider(LanguagesProvider.French.Canada::new);
        pack.addProvider(LanguagesProvider.French.France::new);

        pack.addProvider(LanguagesProvider.English.Australia::new);
        pack.addProvider(LanguagesProvider.English.Canada::new);
        pack.addProvider(LanguagesProvider.English.NewZealand::new);
        pack.addProvider(LanguagesProvider.English.UnitedKingdom::new);
        pack.addProvider(LanguagesProvider.English.UnitedStates::new);

        LOGGER.debug("Start server data generator");

        LOGGER.debug("Add LootTable Provider");
        pack.addProvider(LootsTablesProvider::new);

        LOGGER.debug("Add Tags Provider");
        pack.addProvider(BlocksTagsProvider::new);

        LOGGER.debug("Add Recipes Provider");
        pack.addProvider(RecipesProvider::new);
    }
}
