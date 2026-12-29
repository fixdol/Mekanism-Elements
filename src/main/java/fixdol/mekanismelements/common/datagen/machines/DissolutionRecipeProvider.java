package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.datagen.recipe.builder.ChemicalDissolutionRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

public class DissolutionRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "dissolution/";

        // Netherite Dust (item) + Aqua Regia (gas, 1 mB) -> Netherite Acid (gas, 100 mB)
        ChemicalDissolutionRecipeBuilder.dissolution(
                DataGenIngredients.item(ItemTags.create(Identifier.fromNamespaceAndPath("c", "dusts/netherite")), 1),
                DataGenIngredients.chemical(MSGases.AQUA_REGIA, 1),
                false,
                DataGenIngredients.chemicalOutput(MSGases.NETHERITE_ACID, 100)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "netherite_acid"));

        // Emerald Ore (item, 1) + Sulfuric Acid (gas, 1 mB) -> Beryllium (gas, 1000 mB) [per_tick_usage = true]
        ChemicalDissolutionRecipeBuilder.dissolution(
                DataGenIngredients.item(ItemTags.create(Identifier.fromNamespaceAndPath("c", "ores/emerald")), 1),
                DataGenIngredients.chemical(ChemicalIds.SULFURIC_ACID, 1),
                true,
                DataGenIngredients.chemicalOutput(MSGases.BERYLLIUM, 1000)
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "beryllium"));
    }
}
