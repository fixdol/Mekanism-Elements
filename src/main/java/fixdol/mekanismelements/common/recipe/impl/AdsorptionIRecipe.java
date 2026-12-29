package fixdol.mekanismelements.common.recipe.impl;

import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import fixdol.mekanismelements.common.recipe.MSRecipeType;
import fixdol.mekanismelements.common.registries.MSRecipeSerializers;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class AdsorptionIRecipe extends AdsorptionRecipe {

    public AdsorptionIRecipe(CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, FluidStackIngredient fluidInput, float experience,
          ChemicalStackTemplate output) {
        super(commonInfo, bookInfo, itemInput, fluidInput, experience, output);
    }

    @Override
    public RecipeType<AdsorptionRecipe> getType() {
        return MSRecipeType.ADSORPTION.get();
    }

    @Override
    public RecipeSerializer<AdsorptionRecipe> getSerializer() {
        return MSRecipeSerializers.ADSORPTION_SEPARATOR.get();
    }
}
