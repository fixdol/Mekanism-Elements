package fixdol.mekanismelements.common.registries;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.gas.MSChemicalConstants;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.BasicChemical;
import mekanism.api.chemical.Chemical;
import mekanism.common.util.DatapackRegistryUtils;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

/**
 * Chemicals are a datapack registry: these are only the keys, the values are generated into
 * {@code data/mekanismelements/mekanism/chemical} by {@link #bootstrap(BootstrapContext)}.
 */
public class MSGases {
    public static final ResourceKey<Chemical> AMERICIUM = key("americium");
    public static final ResourceKey<Chemical> AMMONIA = MSChemicalConstants.AMMONIA.key();
    public static final ResourceKey<Chemical> AMMONIUM_NITRATE = MSChemicalConstants.AMMONIUM_NITRATE.key();
    public static final ResourceKey<Chemical> AMMONIUM_NITRATE_SOLUTION = MSChemicalConstants.AMMONIUM_NITRATE_SOLUTION.key();
    public static final ResourceKey<Chemical> AQUA_REGIA = MSChemicalConstants.AQUA_REGIA.key();
    public static final ResourceKey<Chemical> BROMINE = MSChemicalConstants.BROMINE.key();
    public static final ResourceKey<Chemical> BERYLLIUM = MSChemicalConstants.BERYLLIUM.key();
    public static final ResourceKey<Chemical> CALIFORNIUM = key("californium");
    public static final ResourceKey<Chemical> COMPRESSED_AIR = MSChemicalConstants.COMPRESSED_AIR.key();
    public static final ResourceKey<Chemical> CURIUM = key("curium");
    public static final ResourceKey<Chemical> DISSOLVED_SPENT_NUCLEAR_WASTE = key("dissolved_spent_nuclear_waste");
    public static final ResourceKey<Chemical> HELIUM = MSChemicalConstants.HELIUM.key();
    public static final ResourceKey<Chemical> HYDROGEN_CYANIDE = MSChemicalConstants.HYDROGEN_CYANIDE.key();
    public static final ResourceKey<Chemical> SUPERHEATED_HELIUM = MSChemicalConstants.SUPERHEATED_HELIUM.key();
    public static final ResourceKey<Chemical> IODINE = MSChemicalConstants.IODINE.key();
    public static final ResourceKey<Chemical> METHANE = MSChemicalConstants.METHANE.key();
    public static final ResourceKey<Chemical> NETHERITE_ACID = MSChemicalConstants.NETHERITE_ACID.key();
    public static final ResourceKey<Chemical> NITRIC_ACID = MSChemicalConstants.NITRIC_ACID.key();
    public static final ResourceKey<Chemical> NITROGEN = MSChemicalConstants.NITROGEN.key();
    public static final ResourceKey<Chemical> NITROGEN_DIOXIDE = MSChemicalConstants.NITROGEN_DIOXIDE.key();
    public static final ResourceKey<Chemical> NITRIC_OXIDE = MSChemicalConstants.NITRIC_OXIDE.key();
    public static final ResourceKey<Chemical> POTASSIUM_CHLORIDE = MSChemicalConstants.POTASSIUM_CHLORIDE.key();
    public static final ResourceKey<Chemical> POTASSIUM_CYANIDE = MSChemicalConstants.POTASSIUM_CYANIDE.key();
    public static final ResourceKey<Chemical> POTASSIUM_HYDROXIDE = MSChemicalConstants.POTASSIUM_HYDROXIDE.key();
    public static final ResourceKey<Chemical> POTASSIUM_IODIDE = MSChemicalConstants.POTASSIUM_IODIDE.key();
    public static final ResourceKey<Chemical> SEAWATER = MSChemicalConstants.SEAWATER.key();
    public static final ResourceKey<Chemical> STRONTIUM = MSChemicalConstants.STRONTIUM.key();
    public static final ResourceKey<Chemical> XENON = MSChemicalConstants.XENON.key();
    public static final ResourceKey<Chemical> YTTRIUM = MSChemicalConstants.YTTRIUM.key();

    private MSGases() {
    }

    private static ResourceKey<Chemical> key(String name) {
        return ResourceKey.create(MekanismRegistries.Keys.CHEMICAL, MekanismElements.rl(name));
    }

    public static void bootstrap(BootstrapContext<Chemical> context) {
        context.register(AMERICIUM, BasicChemical.builder().tint(0xFFD56060).build());
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.AMMONIA);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.AMMONIUM_NITRATE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.AMMONIUM_NITRATE_SOLUTION);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.AQUA_REGIA);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.BROMINE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.BERYLLIUM);
        context.register(CALIFORNIUM, BasicChemical.builder().tint(0xFFF08B00).build());
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.COMPRESSED_AIR);
        context.register(CURIUM, BasicChemical.builder().tint(0xFFEFF3BD).build());
        context.register(DISSOLVED_SPENT_NUCLEAR_WASTE, BasicChemical.builder().tint(0xFF8588B1).build());
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.HELIUM);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.HYDROGEN_CYANIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.SUPERHEATED_HELIUM);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.IODINE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.METHANE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.NETHERITE_ACID);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.NITRIC_ACID);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.NITROGEN);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.NITROGEN_DIOXIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.NITRIC_OXIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.POTASSIUM_CHLORIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.POTASSIUM_CYANIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.POTASSIUM_HYDROXIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.POTASSIUM_IODIDE);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.SEAWATER);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.STRONTIUM);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.XENON);
        DatapackRegistryUtils.registerConstant(context, MSChemicalConstants.YTTRIUM);
    }
}
