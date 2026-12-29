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

public class ActivatingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "activating/";

        // Plutonium (gas, 2 mB) -> Americium (gas, 1 mB)
        ChemicalToChemicalRecipeBuilder.activating(
                DataGenIngredients.chemical(ChemicalIds.PLUTONIUM, 2),
                DataGenIngredients.chemicalOutput(MSGases.AMERICIUM, 1)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "americium"));

        // Uranium Hexafluoride (gas, 2 mB) -> Strontium (gas, 1 mB)
        ChemicalToChemicalRecipeBuilder.activating(
                DataGenIngredients.chemical(ChemicalIds.URANIUM_HEXAFLUORIDE, 2),
                DataGenIngredients.chemicalOutput(MSGases.STRONTIUM, 1)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "strontium"));
    }
}
