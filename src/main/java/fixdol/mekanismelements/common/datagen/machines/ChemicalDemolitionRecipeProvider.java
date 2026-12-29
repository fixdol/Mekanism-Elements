package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.recipe.impl.ChemicalDemolitionIRecipe;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.RecipeUnlockedTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;


public class ChemicalDemolitionRecipeProvider {

    public static void buildRecipes(RecipeOutput output) {

        // clock -> 4 gold ingot + redstone
        new Builder(
                IngredientCreatorAccess.item().from(Items.CLOCK, 1),
                DataGenIngredients.chemical(MSGases.SEAWATER, 1),
                new ItemStackTemplate(Items.GOLD_INGOT, 4),
                new ItemStackTemplate(Items.REDSTONE, 1)
        )
        .save(output, MekanismElements.rl("chemical_demolition/clock"));

        // compass -> 4 iron ingot + redstone
        new Builder(
                IngredientCreatorAccess.item().from(Items.COMPASS, 1),
                DataGenIngredients.chemical(MSGases.SEAWATER, 1),
                new ItemStackTemplate(Items.IRON_INGOT, 4),
                new ItemStackTemplate(Items.REDSTONE, 1)
        )
        .save(output, MekanismElements.rl("chemical_demolition/compass"));

        new Builder(
                IngredientCreatorAccess.item().from(Items.TOTEM_OF_UNDYING, 1),
                DataGenIngredients.chemical(MSGases.SEAWATER, 1),
                new ItemStackTemplate(Items.EMERALD, 20),
                new ItemStackTemplate(Items.ENCHANTED_GOLDEN_APPLE, 7)
        )
        .save(output, MekanismElements.rl("chemical_demolition/totem_of_undying"));
    }

    private record Builder(ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, ItemStackTemplate mainOutput, ItemStackTemplate secondaryOutput) {

        void save(RecipeOutput recipeOutput, Identifier id) {
            recipeOutput.accept(ResourceKey.create(Registries.RECIPE, id), new ChemicalDemolitionIRecipe(new Recipe.CommonInfo(true), MSBookInfo.DEFAULT, itemInput, chemicalInput, 0, mainOutput, secondaryOutput), null);
        }
    }
}
