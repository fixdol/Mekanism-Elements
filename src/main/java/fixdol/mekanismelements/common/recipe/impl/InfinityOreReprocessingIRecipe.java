package fixdol.mekanismelements.common.recipe.impl;

import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import fixdol.mekanismelements.common.recipe.MSRecipeType;
import fixdol.mekanismelements.common.registries.MSRecipeSerializers;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class InfinityOreReprocessingIRecipe extends InfinityOreReprocessingRecipe {

    public InfinityOreReprocessingIRecipe(CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, float experience,
          ItemStackTemplate output) {
        super(commonInfo, bookInfo, itemInput, chemicalInput, experience, output);
    }

    @Override
    public RecipeType<InfinityOreReprocessingRecipe> getType() {
        return MSRecipeType.INFINITY_ORE_REPROCESSING.get();
    }

    @Override
    public RecipeSerializer<InfinityOreReprocessingRecipe> getSerializer() {
        return MSRecipeSerializers.INFINITY_ORE_REPROCESSING.get();
    }
}
