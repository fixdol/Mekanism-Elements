package fixdol.mekanismelements.common.datagen.providers;

import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;

/**
 * Datagen only helpers (same approach as Mekanism's own data generators): tags are not bound to the builtin registries while generating data and default item
 * components are not bound either, so stacks cannot be created without binding them first.
 */
public final class DataGenIngredients {

    private static HolderLookup.Provider registries;

    private DataGenIngredients() {
    }

    public static void bootstrap(HolderLookup.Provider provider) {
        registries = provider;
        bindMissingComponents(BuiltInRegistries.ITEM, DataComponents.COMMON_ITEM_COMPONENTS);
        bindMissingComponents(BuiltInRegistries.FLUID, DataComponentMap.EMPTY);
    }

    private static <T> void bindMissingComponents(Registry<T> registry, DataComponentMap components) {
        registry.listElements().filter(holder -> !holder.areComponentsBound()).forEach(holder -> holder.bindComponents(components));
    }

    public static ItemStackIngredient item(TagKey<Item> tag, int amount) {
        return IngredientCreatorAccess.item().from(Ingredient.of(registries.lookupOrThrow(Registries.ITEM).getOrThrow(tag)), amount);
    }

    public static FluidStackIngredient fluid(TagKey<Fluid> tag, int amount) {
        return IngredientCreatorAccess.fluid().from(FluidIngredient.of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(tag)), amount);
    }
}
