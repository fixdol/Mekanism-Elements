package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.Chemical;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSItems;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.data.recipes.RecipeOutput;

public class PaintingRecipeProvider {

    // Must match PigmentExtractingRecipeProvider.DYE_RATE from Mekanism
    private static final int PIGMENT_RATE = 256;
    private static ResourceKey<Chemical> pigment(String color) {
        return ResourceKey.create(MekanismRegistries.Keys.CHEMICAL, Identifier.fromNamespaceAndPath("mekanism", color));
    }


    public static void buildRecipes(RecipeOutput recipeOutput) {
        String basePath = "painting/";

        // powder_high_quality_concrete + dark_red pigment (256 mB) -> powder_high_quality_concrete_dark_red
        ItemStackChemicalToItemStackRecipeBuilder.painting(
                IngredientCreatorAccess.item().from(MSItems.HIGH_QUALITY_CONCRETE_POWDER),
                DataGenIngredients.chemical(pigment("dark_red"), PIGMENT_RATE),
                false,
                new ItemStackTemplate(MSItems.HIGH_QUALITY_CONCRETE_POWDER_DARK_RED.asItem())
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "powder_high_quality_concrete_dark_red"));

        // powder_high_quality_concrete + aqua pigment (256 mB) -> powder_high_quality_concrete_aqua
        ItemStackChemicalToItemStackRecipeBuilder.painting(
                IngredientCreatorAccess.item().from(MSItems.HIGH_QUALITY_CONCRETE_POWDER),
                DataGenIngredients.chemical(pigment("aqua"), PIGMENT_RATE),
                false,
                new ItemStackTemplate(MSItems.HIGH_QUALITY_CONCRETE_POWDER_AQUA.asItem())
        ).ignoreUnlockCriteria().save(recipeOutput, MekanismElements.rl(basePath + "powder_high_quality_concrete_aqua"));
    }
}
