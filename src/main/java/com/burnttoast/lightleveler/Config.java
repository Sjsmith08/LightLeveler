package com.burnttoast.lightleveler;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue BLOCK_LIGHT_MODIFIER = BUILDER
            .comment("The number that modifies block light level")
            .defineInRange("blockLightModifier", 0.0, -Double.MAX_VALUE, Double.MAX_VALUE);

    public static final ModConfigSpec.DoubleValue SKY_LIGHT_MODIFIER = BUILDER
            .comment("The number that modifies sky light level")
            .defineInRange("skyLightScaler", 1.0, 0.0, Double.MAX_VALUE);

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }
}
