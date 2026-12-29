package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.recipe.impl.InfinityOreReprocessingIRecipe;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.chemical.Chemical;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismItems;
import mekanism.common.resource.PrimaryResource;
import mekanism.common.resource.ResourceType;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.RecipeUnlockedTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;


import static fixdol.mekanismelements.common.registries.MSItems.*;

public class InfinityOreReprocessingRecipeProvider {

    // Dust
    private static ItemStackTemplate metalDust(PrimaryResource resource) {
        return new ItemStackTemplate(MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DUST, resource).asItem(), 16);
    }

    // Dirty Dust: es el item que sale del Crusher al procesar la mena vanilla (raw ore),
    // primer eslabon de la cadena de Mekanism antes de Clump/Shard/Crystal/Dust.
    private static ItemLike dirtyDust(PrimaryResource resource) {
        return MekanismItems.PROCESSED_RESOURCES.get(ResourceType.DIRTY_DUST, resource);
    }

    public static void buildRecipes(RecipeOutput recipeOutput) {

        //mekanism , vanilla and other mods
        register(recipeOutput, "dirty_lead", dirtyDust(PrimaryResource.LEAD), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.LEAD));
        register(recipeOutput, "dirty_osmium", dirtyDust(PrimaryResource.OSMIUM), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.OSMIUM));
        register(recipeOutput, "dirty_tin", dirtyDust(PrimaryResource.TIN), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.TIN));
        register(recipeOutput, "dirty_uranium", dirtyDust(PrimaryResource.URANIUM), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.URANIUM));
        register(recipeOutput, "dirty_copper", dirtyDust(PrimaryResource.COPPER), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.COPPER));
        register(recipeOutput, "dirty_gold", dirtyDust(PrimaryResource.GOLD), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.GOLD));
        register(recipeOutput, "dirty_iron", dirtyDust(PrimaryResource.IRON), MSGases.SEAWATER, 9500, metalDust(PrimaryResource.IRON));
        register(recipeOutput, "sulfur_dust", MekanismBlocks.CHARCOAL_BLOCK, MSGases.SEAWATER, 9500, new ItemStackTemplate(MekanismItems.SULFUR_DUST.asItem(), 16));
        register(recipeOutput, "fluorite_dust", MekanismItems.FLUORITE_GEM, MSGases.SEAWATER, 9500, new ItemStackTemplate(MekanismItems.FLUORITE_DUST.asItem(), 16));

        //mekanism elements
        register(recipeOutput, "beryllium", INGOT_BERYLLIUM, MSGases.SEAWATER, 9500, new ItemStackTemplate(DUST_BERYLLIUM.asItem(), 16));
    }

    private static void register(RecipeOutput recipeOutput, String name, ItemLike itemInput, ResourceKey<Chemical> chemical, int amount, ItemStackTemplate output) {
        register(recipeOutput, name, itemInput, 1, chemical, amount, output);
    }

    private static void register(RecipeOutput recipeOutput, String name, ItemLike itemInput, int itemAmount, ResourceKey<Chemical> chemical, int amount, ItemStackTemplate output) {
        ItemStackIngredient itemIngredient = IngredientCreatorAccess.item().from(itemInput, itemAmount);
        ChemicalStackIngredient chemicalIngredient = DataGenIngredients.chemical(chemical, amount);
        Identifier id = MekanismElements.rl("infinity_ore_reprocessing/" + name);
        new Builder(itemIngredient, chemicalIngredient, output)
                .save(recipeOutput, id);
    }

    private record Builder(ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, ItemStackTemplate output) {

        void save(RecipeOutput recipeOutput, Identifier id) {
            recipeOutput.accept(ResourceKey.create(Registries.RECIPE, id), new InfinityOreReprocessingIRecipe(new Recipe.CommonInfo(true), MSBookInfo.DEFAULT, itemInput, chemicalInput, 0, output), null);
        }
    }
}
