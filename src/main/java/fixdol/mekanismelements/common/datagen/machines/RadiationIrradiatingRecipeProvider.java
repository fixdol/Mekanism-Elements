package fixdol.mekanismelements.datagen.machines;

import fixdol.mekanismelements.common.datagen.providers.DataGenIngredients;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.minecraft.resources.ResourceKey;

import fixdol.mekanismelements.api.recipes.RadiationIrradiatingRecipe;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.recipe.impl.RadiationIrradiatingIRecipe;
import fixdol.mekanismelements.common.registries.MSGases;
import fixdol.mekanismelements.common.registries.MSItems;
import mekanism.api.chemical.ChemicalStackTemplate;
import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import net.minecraft.world.item.crafting.Recipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;

public class RadiationIrradiatingRecipeProvider {

    // Llamado directamente desde ModRecipeProvider.buildRecipes()
    public static void buildRecipes(RecipeOutput output) {

        // strontium: 1 uranium_hexafluoride + 1 pellet_neutron_source -> 500 strontium
        addRecipe(output, "strontium",
                IngredientCreatorAccess.item().from(MSItems.NEUTRON_SOURCE_PELLET, 1),
                DataGenIngredients.chemical(ChemicalIds.URANIUM_HEXAFLUORIDE, 1),
                DataGenIngredients.chemicalOutput(MSGases.STRONTIUM, 500)
        );

        // tritium: 4 lithium + 1 pellet_neutron_source -> 500 tritium
        addRecipe(output, "tritium",
                IngredientCreatorAccess.item().from(MSItems.NEUTRON_SOURCE_PELLET, 1),
                DataGenIngredients.chemical(ChemicalIds.LITHIUM, 4),
                DataGenIngredients.chemicalOutput(ChemicalIds.TRITIUM, 500)
        );

        // americium: 4 plutonium + 1 pellet_neutron_source -> 500 americium
        addRecipe(output, "americium",
                IngredientCreatorAccess.item().from(MSItems.NEUTRON_SOURCE_PELLET, 1),
                DataGenIngredients.chemical(ChemicalIds.PLUTONIUM, 4),
                DataGenIngredients.chemicalOutput(MSGases.AMERICIUM, 500)
        );

        // californium: 4 curium + 5 pellet_neutron_source -> 50 californium
        addRecipe(output, "californium",
                IngredientCreatorAccess.item().from(MSItems.NEUTRON_SOURCE_PELLET, 5),
                DataGenIngredients.chemical(MSGases.CURIUM, 4),
                DataGenIngredients.chemicalOutput(MSGases.CALIFORNIUM, 50)
        );

        // nuclear_waste: 4 fissile_fuel + 3 pellet_neutron_source -> 10 nuclear_waste
        addRecipe(output, "nuclear_waste",
                IngredientCreatorAccess.item().from(MSItems.NEUTRON_SOURCE_PELLET, 3),
                DataGenIngredients.chemical(ChemicalIds.FISSILE_FUEL, 4),
                DataGenIngredients.chemicalOutput(ChemicalIds.NUCLEAR_WASTE, 10)
        );

        // polonium: 4 nuclear_waste + 1 pellet_neutron_source -> 500 polonium
        addRecipe(output, "polonium",
                IngredientCreatorAccess.item().from(MSItems.NEUTRON_SOURCE_PELLET, 1),
                DataGenIngredients.chemical(ChemicalIds.NUCLEAR_WASTE, 4),
                DataGenIngredients.chemicalOutput(ChemicalIds.POLONIUM, 500)
        );
    }

    private static void addRecipe(RecipeOutput output, String name,
                                   ItemStackIngredient itemInput,
                                   ChemicalStackIngredient chemicalInput,
                                   ChemicalStackTemplate chemicalOutput) {
        Identifier id = MekanismElements.rl("radiation_irradiating/" + name);
        RadiationIrradiatingRecipe recipe = new RadiationIrradiatingIRecipe(new Recipe.CommonInfo(true), MSBookInfo.DEFAULT, itemInput, chemicalInput, 0, chemicalOutput);
        output.accept(ResourceKey.create(Registries.RECIPE, id), recipe, null);
    }
}
