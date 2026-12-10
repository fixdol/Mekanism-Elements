package fixdol.mekanismelements.common.content;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.config.MSConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;

import java.util.List;

public final class SeawaterPumpLocations {

    public static final TagKey<Biome> BIOME_BLACKLIST = TagKey.create(Registries.BIOME, MekanismElements.rl("biomes/blacklist"));
    public static final TagKey<Biome> BIOME_WHITELIST = TagKey.create(Registries.BIOME, MekanismElements.rl("biomes/whitelist"));
    public static final TagKey<DimensionType> DIMENSION_BLACKLIST = TagKey.create(Registries.DIMENSION_TYPE, MekanismElements.rl("dimensions/blacklist"));
    public static final TagKey<DimensionType> DIMENSION_WHITELIST = TagKey.create(Registries.DIMENSION_TYPE, MekanismElements.rl("dimensions/whitelist"));

    private SeawaterPumpLocations() {
    }

    public static boolean canPump(Level level, BlockPos pos) {
        Holder<Biome> biome = level.getBiome(pos);
        String dimension = level.dimension().location().toString();
        Holder<DimensionType> dimensionType = level.dimensionTypeRegistration();

        if (dimensionType.is(DIMENSION_BLACKLIST) || MSConfig.generalConfig.seawaterPumpDimensionBlacklist.get().contains(dimension)
            || biome.is(BIOME_BLACKLIST) || matches(biome, MSConfig.generalConfig.seawaterPumpBiomeBlacklist.get())) {
            return false;
        }
        return biome.is(BiomeTags.IS_OCEAN)
               || dimensionType.is(DIMENSION_WHITELIST) || MSConfig.generalConfig.seawaterPumpDimensionWhitelist.get().contains(dimension)
               || biome.is(BIOME_WHITELIST) || matches(biome, MSConfig.generalConfig.seawaterPumpBiomeWhitelist.get());
    }

    private static boolean matches(Holder<Biome> biome, List<? extends String> entries) {
        for (String entry : entries) {
            boolean tag = entry.startsWith("#");
            ResourceLocation id = ResourceLocation.tryParse(tag ? entry.substring(1) : entry);
            if (id != null && (tag ? biome.is(TagKey.create(Registries.BIOME, id)) : biome.is(id))) {
                return true;
            }
        }
        return false;
    }
}
