package fixdol.mekanismelements.api.recipes.cache;

import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe.DemolitionOutput;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jetbrains.annotations.Nullable;

/**
 * Item and chemical are both used up when the recipe finishes, and two items are produced.
 */
public class ChemicalDemolitionCachedRecipe extends CachedRecipe<ChemicalDemolitionRecipe> {

    private final IOutputHandler<ItemStackTemplate> firstOutputHandler;
    private final IOutputHandler<ItemStackTemplate> secondOutputHandler;
    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> chemicalInputHandler;
    private final IntSupplier chemicalUsage;
    private int chemicalUsageMultiplier;

    private ItemStack recipeItem = ItemStack.EMPTY;
    private ChemicalStack recipeChemical = ChemicalStack.EMPTY;
    @Nullable
    private DemolitionOutput output;

    public ChemicalDemolitionCachedRecipe(ChemicalDemolitionRecipe recipe, BooleanSupplier recheckAllErrors, IInputHandler<Item, ItemStack> itemInputHandler,
          IInputHandler<Chemical, ChemicalStack> chemicalInputHandler, IntSupplier chemicalUsage, IOutputHandler<ItemStackTemplate> firstOutputHandler,
          IOutputHandler<ItemStackTemplate> secondOutputHandler) {
        super(recipe, recheckAllErrors);
        this.itemInputHandler = Objects.requireNonNull(itemInputHandler, "Item input handler cannot be null.");
        this.chemicalInputHandler = Objects.requireNonNull(chemicalInputHandler, "Chemical input handler cannot be null.");
        this.chemicalUsage = Objects.requireNonNull(chemicalUsage, "Chemical usage cannot be null.");
        this.firstOutputHandler = Objects.requireNonNull(firstOutputHandler, "First output handler cannot be null.");
        this.secondOutputHandler = Objects.requireNonNull(secondOutputHandler, "Second output handler cannot be null.");
    }

    @Override
    protected void setupVariableValues() {
        chemicalUsageMultiplier = Math.max(chemicalUsage.getAsInt(), 0);
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (tracker.shouldContinueChecking()) {
            recipeItem = itemInputHandler.getRecipeInput(recipe.getItemInput());
            if (itemInputHandler.isEmpty(recipeItem)) {
                tracker.mismatchedRecipe();
            } else {
                recipeChemical = chemicalInputHandler.getRecipeInput(recipe.getChemicalInput());
                if (chemicalInputHandler.isEmpty(recipeChemical)) {
                    tracker.updateOperations(0);
                    if (!tracker.shouldContinueChecking()) {
                        return;
                    }
                }
                itemInputHandler.calculateOperationsCanSupport(tracker, recipeItem);
                if (!chemicalInputHandler.isEmpty(recipeChemical) && tracker.shouldContinueChecking()) {
                    chemicalInputHandler.calculateOperationsCanSupport(tracker, recipeChemical, false, chemicalUsageMultiplier);
                    if (tracker.shouldContinueChecking()) {
                        output = recipe.getOutput(recipeItem, recipeChemical);
                        firstOutputHandler.calculateOperationsCanSupport(tracker, output.first());
                        secondOutputHandler.calculateOperationsCanSupport(tracker, output.second());
                    }
                }
            }
        }
    }

    @Override
    public boolean isInputValid() {
        ItemStack itemInput = itemInputHandler.getInput();
        if (!itemInput.isEmpty()) {
            ChemicalStack stored = chemicalInputHandler.getInput();
            if (!stored.isEmpty() && recipe.test(itemInput, stored)) {
                ChemicalStack needed = chemicalInputHandler.getRecipeInput(recipe.getChemicalInput());
                return !needed.isEmpty() && stored.amount() >= needed.amount();
            }
        }
        return false;
    }

    @Override
    protected boolean finishProcessing(int operations, TransactionContext transaction) {
        if (output == null || !itemInputHandler.use(recipeItem, operations, transaction)) {
            return false;
        }
        if (chemicalUsageMultiplier > 0 && !chemicalInputHandler.use(recipeChemical, operations * chemicalUsageMultiplier, transaction)) {
            return false;
        }
        return firstOutputHandler.handleOutput(output.first(), operations, transaction)
               && secondOutputHandler.handleOutput(output.second(), operations, transaction);
    }
}
