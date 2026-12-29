package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSItems;
import mekanism.api.datagen.recipe.builder.ItemStackToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;

public class CrushingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "crushing/";

        // Beryllium Ingot -> Beryllium Dust
        ItemStackToItemStackRecipeBuilder.crushing(
                IngredientCreatorAccess.item().from(MSItems.INGOT_BERYLLIUM),
                new ItemStackTemplate(MSItems.DUST_BERYLLIUM.asItem())
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "beryllium_dust"));
    }
}
