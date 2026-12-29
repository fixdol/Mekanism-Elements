package fixdol.mekanismelements.common.recipe.lookup;

import java.util.function.BiPredicate;
import java.util.function.Function;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.DoubleInputRecipeCache;
import mekanism.common.recipe.lookup.cache.type.FluidInputCache;
import mekanism.common.recipe.lookup.cache.type.ItemInputCache;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

/**
 * Official Mekanism has no item + fluid input cache.
 */
public class ItemFluidInputRecipeCache<RECIPE extends MekanismRecipe<?, ?, ?> & BiPredicate<ItemStack, FluidStack>> extends
      DoubleInputRecipeCache<Item, ItemStack, ItemStackIngredient, Fluid, FluidStack, FluidStackIngredient, RECIPE, ItemInputCache<RECIPE>, FluidInputCache<RECIPE>> {

    public ItemFluidInputRecipeCache(MekanismRecipeType<?, ?, ?, RECIPE, ?> recipeType, Function<RECIPE, ItemStackIngredient> itemExtractor,
          Function<RECIPE, FluidStackIngredient> fluidExtractor) {
        super(recipeType, itemExtractor, new ItemInputCache<>(), fluidExtractor, new FluidInputCache<>());
    }
}
