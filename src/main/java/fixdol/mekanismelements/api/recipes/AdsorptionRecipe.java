package fixdol.mekanismelements.api.recipes;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import fixdol.mekanismelements.api.recipes.vanilla_input.SingleItemFluidRecipeInput;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.MekanismRecipe;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

/**
 * Item + fluid to chemical. The item is not consumed.
 */
public abstract class AdsorptionRecipe extends MekanismRecipe<SingleItemFluidRecipeInput, MSBookCategory, MSBookInfo> implements BiPredicate<ItemStack, FluidStack> {

    private final ItemStackIngredient itemInput;
    private final FluidStackIngredient fluidInput;
    private final ChemicalStackTemplate output;
    @Nullable
    private PlacementInfo placementInfo;

    protected AdsorptionRecipe(CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, FluidStackIngredient fluidInput, float experience,
          ChemicalStackTemplate output) {
        super(commonInfo, bookInfo, experience);
        this.itemInput = Objects.requireNonNull(itemInput, "Item input cannot be null.");
        this.fluidInput = Objects.requireNonNull(fluidInput, "Fluid input cannot be null.");
        this.output = Objects.requireNonNull(output, "Output cannot be null.");
    }

    public ItemStackIngredient getItemInput() {
        return itemInput;
    }

    public FluidStackIngredient getFluidInput() {
        return fluidInput;
    }

    @Contract(pure = true)
    public ChemicalStackTemplate getOutput(ItemStack inputItem, FluidStack inputFluid) {
        return output;
    }

    public ChemicalStackTemplate getOutputRaw() {
        return output;
    }

    public List<ChemicalStackTemplate> getOutputDefinition() {
        return Collections.singletonList(output);
    }

    public SlotDisplay getOutputDisplay() {
        return new ChemicalStackSlotDisplay(output);
    }

    @Override
    public boolean test(ItemStack itemStack, FluidStack fluidStack) {
        return itemInput.test(itemStack) && fluidInput.test(fluidStack);
    }

    @Override
    public boolean matches(SingleItemFluidRecipeInput input, Level level) {
        return test(input.item(), input.fluid());
    }

    @Override
    public PlacementInfo placementInfo() {
        if (placementInfo == null) {
            placementInfo = fluidInput.hasNoMatchingInstances() ? PlacementInfo.NOT_PLACEABLE : PlacementInfo.create(itemInput.ingredient().ingredient());
        }
        return placementInfo;
    }

    @Override
    public void logMissingTags() {
        itemInput.logMissingTags();
        fluidInput.logMissingTags();
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of();
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdsorptionRecipe other = (AdsorptionRecipe) o;
        return itemInput.equals(other.itemInput) && fluidInput.equals(other.fluidInput) && output.equals(other.output);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemInput, fluidInput, output);
    }
}
