package fixdol.mekanismelements.common.recipe;

import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import fixdol.mekanismelements.api.recipes.MSBookCategory;
import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import fixdol.mekanismelements.api.recipes.RadiationIrradiatingRecipe;
import fixdol.mekanismelements.api.recipes.vanilla_input.SingleItemFluidRecipeInput;
import fixdol.mekanismelements.common.MSLang;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.recipe.lookup.ItemFluidInputRecipeCache;
import java.util.function.Function;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.vanilla_input.SingleItemChemicalRecipeInput;
import mekanism.common.recipe.MekanismRecipeType;
import mekanism.common.recipe.lookup.cache.IInputRecipeCache;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.ItemChemical;
import mekanism.common.registration.impl.RecipeBookCategoryDeferredRegister;
import mekanism.common.registration.impl.RecipeBookCategoryDeferredRegister.MekanismRecipeBookTypes;
import mekanism.common.registration.impl.RecipeTypeDeferredRegister;
import mekanism.common.registration.impl.RecipeTypeRegistryObject;
import net.minecraft.world.item.crafting.RecipeInput;

public final class MSRecipeType {

    private MSRecipeType() {
    }

    public static final RecipeTypeDeferredRegister RECIPE_TYPES = new RecipeTypeDeferredRegister(MekanismElements.MODID);
    public static final RecipeBookCategoryDeferredRegister BOOK_CATEGORIES = new RecipeBookCategoryDeferredRegister(MekanismElements.MODID);

    //The machine screens don't offer the recipe book, so no display is ever matched
    private static final MekanismRecipeBookTypes BOOK_TYPES = BOOK_CATEGORIES.registerAll(MSBookCategory.BOOK_ID, MSLang.MEKANISM_SCIENCE,
          MSBookCategory.values(), _ -> false);

    public static final RecipeTypeRegistryObject<SingleItemChemicalRecipeInput, MSBookCategory, MSBookInfo, RadiationIrradiatingRecipe,
          ItemChemical<RadiationIrradiatingRecipe>> RADIATION_IRRADIATING = register("radiation_irradiating",
          type -> new ItemChemical<>(type, RadiationIrradiatingRecipe::getItemInput, RadiationIrradiatingRecipe::getChemicalInput));
    public static final RecipeTypeRegistryObject<SingleItemFluidRecipeInput, MSBookCategory, MSBookInfo, AdsorptionRecipe,
          ItemFluidInputRecipeCache<AdsorptionRecipe>> ADSORPTION = register("adsorption",
          type -> new ItemFluidInputRecipeCache<>(type, AdsorptionRecipe::getItemInput, AdsorptionRecipe::getFluidInput));
    public static final RecipeTypeRegistryObject<SingleItemChemicalRecipeInput, MSBookCategory, MSBookInfo, ChemicalDemolitionRecipe,
          ItemChemical<ChemicalDemolitionRecipe>> CHEMICAL_DEMOLITION = register("chemical_demolition",
          type -> new ItemChemical<>(type, ChemicalDemolitionRecipe::getItemInput, ChemicalDemolitionRecipe::getChemicalInput));
    public static final RecipeTypeRegistryObject<SingleItemChemicalRecipeInput, MSBookCategory, MSBookInfo, InfinityOreReprocessingRecipe,
          ItemChemical<InfinityOreReprocessingRecipe>> INFINITY_ORE_REPROCESSING = register("infinity_ore_reprocessing",
          type -> new ItemChemical<>(type, InfinityOreReprocessingRecipe::getItemInput, InfinityOreReprocessingRecipe::getChemicalInput));

    private static <INPUT extends RecipeInput, RECIPE extends MekanismRecipe<INPUT, MSBookCategory, MSBookInfo>, CACHE extends IInputRecipeCache>
    RecipeTypeRegistryObject<INPUT, MSBookCategory, MSBookInfo, RECIPE, CACHE> register(String name,
          Function<MekanismRecipeType<INPUT, MSBookCategory, MSBookInfo, RECIPE, CACHE>, CACHE> cacheCreator) {
        return RECIPE_TYPES.registerMek(name, id -> new MekanismRecipeType<>(id, BOOK_TYPES, cacheCreator));
    }

    public static void clearCache() {
        MekanismRecipeType.clearCache(RECIPE_TYPES);
    }
}
