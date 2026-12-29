package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import net.minecraft.data.recipes.RecipeOutput;

public class NucleosynthesizingRecipeProvider {

    public static void buildRecipes(RecipeOutput recipeOutput) {
        // Requiere MSItems.UNSTABLE_CALIFORNIUM_MIXTURE e MSItems.INGOT_REFINED_CALIFORNIUM
        // Descomentar cuando estén registrados en MSItems

        /*
        NucleosynthesizingRecipeBuilder.nucleosynthesizing(
                IngredientCreatorAccess.item().from(MSItems.UNSTABLE_CALIFORNIUM_MIXTURE, 8),
                DataGenIngredients.chemical(ChemicalIds.ANTIMATTER, 1000),
                new ItemStackTemplate(MSItems.INGOT_REFINED_CALIFORNIUM.asItem()),
                1000, false
        ).save(recipeOutput, MekanismElements.rl("nucleosynthesizing/ingot_refined_californium"));
        */
    }
}
