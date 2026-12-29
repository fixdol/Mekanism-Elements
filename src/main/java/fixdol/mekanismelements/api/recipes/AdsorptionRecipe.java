package fixdol.mekanismelements.api.recipes;

import fixdol.mekanismelements.api.recipes.vanilla_input.SingleItemFluidRecipeInput;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.MekanismRecipe;
import java.util.function.BiPredicate;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Contract;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class AdsorptionRecipe extends MekanismRecipe<SingleItemFluidRecipeInput> implements BiPredicate<ItemStack, FluidStack> {
    private final ItemStackIngredient itemInput;
    private final FluidStackIngredient fluidInput;
    private final ChemicalStack output;

    /**
     * @param itemInput  Item input.
     * @param fluidInput Fluid input.
     * @param output     Output.
     */
    public AdsorptionRecipe(ItemStackIngredient itemInput, FluidStackIngredient fluidInput, ChemicalStack output) {
        super();
        this.itemInput = Objects.requireNonNull(itemInput, "Item input cannot be null.");
        this.fluidInput = Objects.requireNonNull(fluidInput, "Fluid input cannot be null.");
        Objects.requireNonNull(output, "Output cannot be null.");
        if (output.isEmpty()) {
            throw new IllegalArgumentException("Output cannot be empty.");
        }
        this.output = output.copy();
    }

    private Identifier id;

    public void setId(Identifier id) {
        this.id = id;
    }

    public Identifier getId() {
        return id;
    }

    /**
     * Gets the input item ingredient.
     */
    public ItemStackIngredient getItemInput() {
        return itemInput;
    }

    /**
     * Gets the input fluid ingredient.
     */
    public FluidStackIngredient getFluidInput() {
        return fluidInput;
    }

    /**
     * Gets a new output based on the given inputs.
     *
     * @param inputItem  Specific item input.
     * @param inputFluid Specific fluid input.
     * @return Output template.
     */
    @Contract(pure = true)
    public ChemicalStack getOutput(ItemStack inputItem, FluidStack inputFluid) {
        return output.copy();
    }

    public ChemicalStack getOutputRaw() {
        return output.copy();
    }

    @Override
    public boolean test(ItemStack itemStack, FluidStack otherStack) {
        return itemInput.test(itemStack) && fluidInput.test(otherStack);
    }

    @Override
    public boolean isIncomplete() {
        return itemInput.hasNoMatchingInstances() || fluidInput.hasNoMatchingInstances();
    }

    @Override
    public boolean matches(SingleItemFluidRecipeInput input, Level level) {
        return !isIncomplete() && test(input.item(), input.fluid());
    }

    /**
     * For JEI, gets the output representations to display.
     *
     * @return Representation of the output, <strong>MUST NOT</strong> be modified.
     */
    public List<ChemicalStack> getOutputDefinition() {
        return Collections.singletonList(output);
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
        int result = itemInput.hashCode();
        result = 31 * result + fluidInput.hashCode();
        result = 31 * result + output.hashCode();
        return result;
    }
}
