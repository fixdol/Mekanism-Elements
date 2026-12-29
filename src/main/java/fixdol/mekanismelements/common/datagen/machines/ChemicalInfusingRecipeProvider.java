package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.MekanismAPI;
import mekanism.api.datagen.recipe.builder.ChemicalChemicalToChemicalRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;

public class ChemicalInfusingRecipeProvider {

    public static void buildRecipes(RecipeOutput output) {
        String base = "chemical_infusing/";

        // nitrogen (1) + hydrogen (3) -> ammonia (2)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(TagKey.create(MekanismRegistries.Keys.CHEMICAL, Identifier.fromNamespaceAndPath("c", "nitrogen")), 1),
                DataGenIngredients.chemical(ChemicalIds.HYDROGEN, 3),
                DataGenIngredients.chemicalOutput(MSGases.AMMONIA, 2)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "ammonia"));

        // ammonia (1) + nitric_acid (1) -> ammonium_nitrate (1)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.AMMONIA, 1),
                DataGenIngredients.chemical(MSGases.NITRIC_ACID, 1),
                DataGenIngredients.chemicalOutput(MSGases.AMMONIUM_NITRATE, 1)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "ammonium_nitrate"));

        // nitric_acid (1) + hydrogen_chloride (3) -> aqua_regia (1)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.NITRIC_ACID, 1),
                DataGenIngredients.chemical(ChemicalIds.HYDROGEN_CHLORIDE, 3),
                DataGenIngredients.chemicalOutput(MSGases.AQUA_REGIA, 1)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "aqua_regia"));

        // seawater (10) + chlorine (10) -> bromine (1)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.SEAWATER, 10),
                DataGenIngredients.chemical(ChemicalIds.CHLORINE, 10),
                DataGenIngredients.chemicalOutput(MSGases.BROMINE, 1)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "bromine"));

        // nitric_acid (1) + spent_nuclear_waste (1) -> dissolved_spent_nuclear_waste (1)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.NITRIC_ACID, 1),
                DataGenIngredients.chemical(ChemicalIds.SPENT_NUCLEAR_WASTE, 1),
                DataGenIngredients.chemicalOutput(MSGases.DISSOLVED_SPENT_NUCLEAR_WASTE, 1)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "dissolved_spent_nuclear_waste"));

        // ammonia (1) + methane (1) -> hydrogen_cyanide (1)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.AMMONIA, 1),
                DataGenIngredients.chemical(MSGases.METHANE, 1),
                DataGenIngredients.chemicalOutput(MSGases.HYDROGEN_CYANIDE, 1)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "hydrogen_cyanide"));

        // nitrogen_dioxide (3) + water_vapor (1) -> nitric_acid (2)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.NITROGEN_DIOXIDE, 3),
                DataGenIngredients.chemical(ChemicalIds.WATER_VAPOR, 1),
                DataGenIngredients.chemicalOutput(MSGases.NITRIC_ACID, 2)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "nitric_acid"));

        // ammonia (4) + oxygen (5) -> nitric_oxide (4)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.AMMONIA, 4),
                DataGenIngredients.chemical(ChemicalIds.OXYGEN, 5),
                DataGenIngredients.chemicalOutput(MSGases.NITRIC_OXIDE, 4)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "nitric_oxide"));

        // nitric_oxide (2) + oxygen (1) -> nitrogen_dioxide (2)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.NITRIC_OXIDE, 2),
                DataGenIngredients.chemical(ChemicalIds.OXYGEN, 1),
                DataGenIngredients.chemicalOutput(MSGases.NITROGEN_DIOXIDE, 2)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "nitrogen_dioxide"));

        // potassium_hydroxide (1) + hydrogen_cyanide (1) -> potassium_cyanide (1)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.POTASSIUM_HYDROXIDE, 1),
                DataGenIngredients.chemical(MSGases.HYDROGEN_CYANIDE, 1),
                DataGenIngredients.chemicalOutput(MSGases.POTASSIUM_CYANIDE, 1)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "potassium_cyanide"));

        // potassium_hydroxide (6) + iodine (3) -> potassium_iodide (5)
        ChemicalChemicalToChemicalRecipeBuilder.chemicalInfusing(
                DataGenIngredients.chemical(MSGases.POTASSIUM_HYDROXIDE, 6),
                DataGenIngredients.chemical(MSGases.IODINE, 3),
                DataGenIngredients.chemicalOutput(MSGases.POTASSIUM_IODIDE, 5)
        ).ignoreUnlockCriteria().save(output, MekanismElements.rl(base + "potassium_iodide"));
    }
}
