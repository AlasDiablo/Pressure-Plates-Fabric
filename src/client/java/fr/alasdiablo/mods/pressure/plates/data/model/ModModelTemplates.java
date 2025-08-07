package fr.alasdiablo.mods.pressure.plates.data.model;

import fr.alasdiablo.mods.pressure.plates.PressurePlates;
import net.minecraft.client.data.Model;
import net.minecraft.client.data.TextureKey;
import net.minecraft.util.Identifier;

import java.util.Optional;

public class ModModelTemplates {
    public static final Model SILENT_PRESSURE_PLATE_UP = create("silent_pressure_plate_up", TextureKey.TEXTURE);
    public static final Model SILENT_PRESSURE_PLATE_DOWN = create("silent_pressure_plate_down", "_down", TextureKey.TEXTURE);

    public static Model create(String name, TextureKey... requiredSlots) {
        Identifier location = Identifier.of(PressurePlates.MOD_ID, name).withPrefixedPath("block/");
        return new Model(Optional.of(location), Optional.empty(), requiredSlots);
    }

    public static Model create(String name, String suffix, TextureKey... requiredSlots) {
        Identifier location = Identifier.of(PressurePlates.MOD_ID, name).withPrefixedPath("block/");
        return new Model(Optional.of(location), Optional.of(suffix), requiredSlots);
    }
}
