package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.datagen.recipe.builder.ChemicalToChemicalRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;

public class CentrifugingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "centrifuging/";

        // Dissolved Spent Nuclear Waste (100 mB) -> Curium (1 mB)
        ChemicalToChemicalRecipeBuilder.centrifuging(
                DataGenIngredients.chemical(MSGases.DISSOLVED_SPENT_NUCLEAR_WASTE, 100),
                DataGenIngredients.chemicalOutput(MSGases.CURIUM, 1)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "curium"));

        // Yttrium (10 mB) -> Helium (1 mB)
        ChemicalToChemicalRecipeBuilder.centrifuging(
                DataGenIngredients.chemical(MSGases.YTTRIUM, 10),
                DataGenIngredients.chemicalOutput(MSGases.HELIUM, 1)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "helium"));

        // Iodine (1 mB) -> Xenon (1 mB)
        ChemicalToChemicalRecipeBuilder.centrifuging(
                DataGenIngredients.chemical(MSGases.IODINE, 1),
                DataGenIngredients.chemicalOutput(MSGases.XENON, 1)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "xenon"));
    }
}
