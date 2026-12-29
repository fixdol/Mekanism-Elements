package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.recipe.impl.AdsorptionIRecipe;
import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.RecipeUnlockedTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;


import static fixdol.mekanismelements.common.registries.MSFluids.*;
import static fixdol.mekanismelements.common.registries.MSItems.*;

public class AdsorptionRecipeProvider {

    private static final ResourceKey<Recipe<?>> NO_DEFAULT_ID = ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath("if_you_see_this", "you_forgot_an_id"));

    private static ChemicalStackTemplate chemical(HolderGetter<Chemical> chemicals, String namespace, String path, int amount) {
        return new ChemicalStackTemplate(chemicals.getOrThrow(ResourceKey.create(MekanismRegistries.Keys.CHEMICAL, Identifier.fromNamespaceAndPath(namespace, path))), amount);
    }

    private static Criterion<?> hasItem(Item item) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(item);
    }

    private static Criterion<?> hasTag(HolderGetter<Item> items, String namespace, String path) {
        TagKey<Item> tag = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(namespace, path));
        return InventoryChangeTrigger.TriggerInstance.hasItems(
                ItemPredicate.Builder.item().of(items, tag).build()
        );
    }

    public static void buildRecipes(RecipeOutput recipeOutput) {
        HolderGetter<Item> items = recipeOutput.lookup(Registries.ITEM);
        HolderGetter<Chemical> chemicals = recipeOutput.lookup(MekanismRegistries.Keys.CHEMICAL);

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_LEAD, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_lead", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_lead"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_OSMIUM, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_osmium", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_osmium"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_TIN, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_tin", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_tin"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_URANIUM, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_uranium", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_uranium"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_COPPER, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_copper", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_copper"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_GOLD, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_gold", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_gold"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_IRON, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanism", "dirty_iron", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/dirty_iron"));

        new Builder(
                IngredientCreatorAccess.item().from(HIGH_PERFORMANCE_ADSORBENT_BERYLLIUM, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanismelements", "beryllium", 400)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/beryllium"));

        new Builder(
                IngredientCreatorAccess.item().from(Items.KELP, 1),
                IngredientCreatorAccess.fluid().fromHolder(SEAWATER, 50),
                chemical(chemicals, "mekanismelements", "iodine", 300)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/iodine"));

        new Builder(
                DataGenIngredients.item(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "dusts/charcoal")), 1),
                IngredientCreatorAccess.fluid().fromHolder(COMPRESSED_AIR, 50),
                chemical(chemicals, "mekanismelements", "nitrogen", 800)
        )
        .save(recipeOutput, MekanismElements.rl("adsorption/nitrogen"));
    }

    private record Builder(ItemStackIngredient itemInput, FluidStackIngredient fluidInput, ChemicalStackTemplate chemOutput) {

        void save(RecipeOutput recipeOutput, Identifier id) {
            recipeOutput.accept(ResourceKey.create(Registries.RECIPE, id), new AdsorptionIRecipe(new Recipe.CommonInfo(true), MSBookInfo.DEFAULT, itemInput, fluidInput, 0, chemOutput), null);
        }
    }
}
