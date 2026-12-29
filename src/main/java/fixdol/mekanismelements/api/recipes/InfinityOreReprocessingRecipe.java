package fixdol.mekanismelements.api.recipes;

import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.MekanismRecipe;
import java.util.function.BiPredicate;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import mekanism.api.recipes.vanilla_input.SingleItemChemicalRecipeInput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class InfinityOreReprocessingRecipe extends MekanismRecipe<SingleItemChemicalRecipeInput> implements BiPredicate<ItemStack, ChemicalStack> {

    private final ItemStackIngredient itemInput;
    private final ChemicalStackIngredient chemicalInput;
    private final ItemStackTemplate output;

    @Nullable
    private Identifier id;

    /**
     * @param itemInput     Item input (the "dirty" ore placed in the machine).
     * @param chemicalInput Chemical input.
     * @param output        Output.
     */
    public InfinityOreReprocessingRecipe(ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, ItemStackTemplate output) {
        super();
        this.itemInput = Objects.requireNonNull(itemInput, "Item input cannot be null.");
        this.chemicalInput = Objects.requireNonNull(chemicalInput, "Chemical input cannot be null.");
        this.output = Objects.requireNonNull(output, "Output cannot be null.");
    }

    public void setId(Identifier id) {
        this.id = id;
    }

    @Nullable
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
     * Gets the input chemical ingredient.
     */
    public ChemicalStackIngredient getChemicalInput() {
        return chemicalInput;
    }

    /**
     * Gets a new output based on the given inputs.
     *
     * @param itemInput     Specific item input.
     * @param chemicalInput Specific chemical input.
     * @return Output template.
     */
    @Contract(pure = true)
    public ItemStack getOutput(ItemStack itemInput, ChemicalStack chemicalInput) {
        return output.create();
    }

    public ItemStackTemplate getOutputRaw() {
        return output;
    }

    @Override
    public boolean test(ItemStack itemStack, ChemicalStack otherStack) {
        return itemInput.test(itemStack) && chemicalInput.test(otherStack);
    }

    @Override
    public boolean isIncomplete() {
        return itemInput.hasNoMatchingInstances() || chemicalInput.hasNoMatchingInstances();
    }

    @Override
    public boolean matches(SingleItemChemicalRecipeInput input, Level level) {
        return !isIncomplete() && test(input.item(), input.chemical());
    }

    /**
     * For JEI, gets the output representations to display.
     *
     * @return Representation of the output, <strong>MUST NOT</strong> be modified.
     */
    public List<ItemStack> getOutputDefinition() {
        return Collections.singletonList(output.create());
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        InfinityOreReprocessingRecipe other = (InfinityOreReprocessingRecipe) o;
        return itemInput.equals(other.itemInput) && chemicalInput.equals(other.chemicalInput) && output.equals(other.output);
    }

    @Override
    public int hashCode() {
        int result = itemInput.hashCode();
        result = 31 * result + chemicalInput.hashCode();
        result = 31 * result + output.hashCode();
        return result;
    }
}
