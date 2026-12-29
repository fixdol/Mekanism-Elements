package fixdol.mekanismelements.common.datagen.providers;

import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.Chemical;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import mekanism.api.chemical.ChemicalStackTemplate;

/**
 * Datagen only helpers: recipes are generated while the datapack registries are being built, so tags and chemicals have to be looked up through the recipe output.
 */
public final class DataGenIngredients {

    private static HolderGetter<Item> items;
    private static HolderGetter<Fluid> fluids;
    private static HolderGetter<Chemical> chemicals;

    private DataGenIngredients() {
    }

    public static void bootstrap(RecipeOutput output) {
        items = output.lookup(Registries.ITEM);
        fluids = output.lookup(Registries.FLUID);
        chemicals = output.lookup(MekanismRegistries.Keys.CHEMICAL);
    }

    public static ItemStackIngredient item(TagKey<Item> tag, int amount) {
        return IngredientCreatorAccess.item().from(Ingredient.of(items.getOrThrow(tag)), amount);
    }

    public static FluidStackIngredient fluid(TagKey<Fluid> tag, int amount) {
        return IngredientCreatorAccess.fluid().from(FluidIngredient.of(fluids.getOrThrow(tag)), amount);
    }

    public static ChemicalStackIngredient chemical(ResourceKey<Chemical> chemical, int amount) {
        return IngredientCreatorAccess.chemicalStack().from(chemicals, chemical, amount);
    }

    public static ChemicalStackIngredient chemical(TagKey<Chemical> tag, int amount) {
        return IngredientCreatorAccess.chemicalStack().from(chemicals, tag, amount);
    }

    public static ChemicalStackTemplate chemicalOutput(ResourceKey<Chemical> chemical, int amount) {
        return new ChemicalStackTemplate(chemicals.getOrThrow(chemical), amount);
    }
}
