package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.datagen.recipe.builder.FluidChemicalToChemicalRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.FluidTags;

public class WashingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "washing/";

        FluidChemicalToChemicalRecipeBuilder.washing(
                DataGenIngredients.fluid(FluidTags.WATER, 100),
                DataGenIngredients.chemical(MSGases.AMMONIUM_NITRATE, 1000),
                DataGenIngredients.chemicalOutput(MSGases.AMMONIUM_NITRATE_SOLUTION, 1000)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "ammonium_nitrate_solution"));
    }
}
