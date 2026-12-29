package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSFluids;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.datagen.recipe.builder.ElectrolysisRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;

public class SeparatingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "separating/";

        // Potassium Chloride (fluid, 2 mB) -> Potassium Hydroxide (left, 2 mB) + Chlorine (right, 1 mB)
        ElectrolysisRecipeBuilder.separating(
                IngredientCreatorAccess.fluid().fromHolder(MSFluids.POTASSIUM_CHLORIDE, 2),
                DataGenIngredients.chemicalOutput(MSGases.POTASSIUM_HYDROXIDE, 2),
                DataGenIngredients.chemicalOutput(ChemicalIds.CHLORINE, 1)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "potassium_chloride"));
    }
}
