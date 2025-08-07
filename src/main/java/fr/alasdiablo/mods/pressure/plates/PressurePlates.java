package fr.alasdiablo.mods.pressure.plates;

import fr.alasdiablo.mods.pressure.plates.registry.PressurePlatesBlocks;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PressurePlates implements ModInitializer {
	public static final String MOD_ID = "dio_pressure_plates";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PressurePlatesBlocks.init();
	}
}