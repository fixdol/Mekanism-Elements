package fixdol.mekanismelements.common.config;

import mekanism.common.config.BaseMekanismConfig;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class MSGeneralConfig extends BaseMekanismConfig {

    public final ForgeConfigSpec.ConfigValue<List<? extends String>> seawaterPumpBiomeBlacklist;
    public final ForgeConfigSpec.ConfigValue<List<? extends String>> seawaterPumpBiomeWhitelist;
    public final ForgeConfigSpec.ConfigValue<List<? extends String>> seawaterPumpDimensionBlacklist;
    public final ForgeConfigSpec.ConfigValue<List<? extends String>> seawaterPumpDimensionWhitelist;

    private final ForgeConfigSpec configSpec;

    MSGeneralConfig() {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.comment(
                "Where the Seawater Pump works. This config is synced from server to client.",
                "By default it works in ocean biomes (#minecraft:is_ocean). A blacklist always wins over a whitelist.",
                "The pump still needs a water source block below it.").push("seawaterPump");

        seawaterPumpBiomeBlacklist = list(builder, "biomeBlacklist",
                "Biomes where the pump never works, as ids or #tags. Example: [\"minecraft:frozen_ocean\"]",
                "The biome tag #mekanismelements:biomes/blacklist is also checked.");
        seawaterPumpBiomeWhitelist = list(builder, "biomeWhitelist",
                "Extra biomes where the pump works, as ids or #tags. Example: [\"#minecraft:is_river\"]",
                "The biome tag #mekanismelements:biomes/whitelist is also checked.");
        seawaterPumpDimensionBlacklist = list(builder, "dimensionBlacklist",
                "Dimensions where the pump never works. Example: [\"minecraft:the_nether\"]",
                "The dimension type tag #mekanismelements:dimensions/blacklist is also checked.");
        seawaterPumpDimensionWhitelist = list(builder, "dimensionWhitelist",
                "Dimensions where the pump works in every biome. Example: [\"minecraft:the_end\"]",
                "The dimension type tag #mekanismelements:dimensions/whitelist is also checked.");

        builder.pop();
        configSpec = builder.build();
    }

    private static ForgeConfigSpec.ConfigValue<List<? extends String>> list(ForgeConfigSpec.Builder builder, String name, String... comment) {
        return builder.comment(comment).defineListAllowEmpty(List.of(name), List::of, value -> value instanceof String);
    }

    @Override
    public String getFileName() {
        return "MekanismElements-General";
    }

    @Override
    public ForgeConfigSpec getConfigSpec() {
        return configSpec;
    }

    @Override
    public ModConfig.Type getConfigType() {
        return ModConfig.Type.SERVER;
    }
}
