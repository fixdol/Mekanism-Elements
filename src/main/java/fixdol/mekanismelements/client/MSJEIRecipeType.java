package fixdol.mekanismelements.client;

import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import fixdol.mekanismelements.api.recipes.RadiationIrradiatingRecipe;
import fixdol.mekanismelements.common.recipe.MSRecipeType;
import fixdol.mekanismelements.common.registries.MSBlocks;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.client.recipe_viewer.type.RVRecipeTypeWrapper;

public class MSJEIRecipeType {
    public static final IRecipeViewerRecipeType<AdsorptionRecipe> ADSORPTION_SEPARATOR =
          new RVRecipeTypeWrapper<>(MSRecipeType.ADSORPTION, AdsorptionRecipe.class, -3, -3, 170, 79, MSBlocks.ADSORPTION_SEPARATOR);
    public static final IRecipeViewerRecipeType<ChemicalDemolitionRecipe> CHEMICAL_DEMOLITION_MACHINE =
          new RVRecipeTypeWrapper<>(MSRecipeType.CHEMICAL_DEMOLITION, ChemicalDemolitionRecipe.class, -3, -3, 170, 79, MSBlocks.CHEMICAL_DEMOLITION_MACHINE);
    public static final IRecipeViewerRecipeType<RadiationIrradiatingRecipe> RADIATION_IRRADIATOR =
          new RVRecipeTypeWrapper<>(MSRecipeType.RADIATION_IRRADIATING, RadiationIrradiatingRecipe.class, -3, -3, 170, 79, MSBlocks.RADIATION_IRRADIATOR);
    public static final IRecipeViewerRecipeType<InfinityOreReprocessingRecipe> INFINITY_ORE_REPROCESSING =
          new RVRecipeTypeWrapper<>(MSRecipeType.INFINITY_ORE_REPROCESSING, InfinityOreReprocessingRecipe.class, -3, -12, 170, 62, MSBlocks.INFINITY_ORE_REPROCESSING);
}
