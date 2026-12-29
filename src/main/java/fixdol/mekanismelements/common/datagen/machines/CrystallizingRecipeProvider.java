package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSGases;
import fixdol.mekanismelements.common.registries.MSItems;
import mekanism.api.datagen.recipe.builder.ChemicalCrystallizerRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;

public class CrystallizingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "crystallizing/";

        // Beryllium (gas, 1000 mB) -> Dust Beryllium (item)
        ChemicalCrystallizerRecipeBuilder.crystallizing(
                DataGenIngredients.chemical(MSGases.BERYLLIUM, 1000),
                new ItemStackTemplate(MSItems.DUST_BERYLLIUM.asItem())
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "dust_beryllium"));

        // Potassium Iodide (gas, 100 mB) -> Tablet Iodine (item)
        ChemicalCrystallizerRecipeBuilder.crystallizing(
                DataGenIngredients.chemical(MSGases.POTASSIUM_IODIDE, 100),
                new ItemStackTemplate(MSItems.TABLET_IODINE.asItem())
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "tablet_iodine"));
    }
}
