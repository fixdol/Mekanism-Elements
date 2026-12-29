package fixdol.mekanismelements.api.recipes.cache;

import fixdol.mekanismelements.api.recipes.RadiationIrradiatingRecipe;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jetbrains.annotations.Nullable;

/**
 * The chemical is used up every tick, the item when the recipe finishes.
 */
public class RadiationIrradiatingCachedRecipe extends CachedRecipe<RadiationIrradiatingRecipe> {

    private final IOutputHandler<ChemicalStackTemplate> outputHandler;
    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> chemicalInputHandler;
    private final IntSupplier chemicalUsage;
    private int chemicalUsageMultiplier;

    private ItemStack recipeItem = ItemStack.EMPTY;
    private ChemicalStack recipeChemical = ChemicalStack.EMPTY;
    @Nullable
    private ChemicalStackTemplate output;

    public RadiationIrradiatingCachedRecipe(RadiationIrradiatingRecipe recipe, BooleanSupplier recheckAllErrors, IInputHandler<Item, ItemStack> itemInputHandler,
          IInputHandler<Chemical, ChemicalStack> chemicalInputHandler, IntSupplier chemicalUsage, IOutputHandler<ChemicalStackTemplate> outputHandler) {
        super(recipe, recheckAllErrors);
        this.itemInputHandler = Objects.requireNonNull(itemInputHandler, "Item input handler cannot be null.");
        this.chemicalInputHandler = Objects.requireNonNull(chemicalInputHandler, "Chemical input handler cannot be null.");
        this.chemicalUsage = Objects.requireNonNull(chemicalUsage, "Chemical usage cannot be null.");
        this.outputHandler = Objects.requireNonNull(outputHandler, "Output handler cannot be null.");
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
                        outputHandler.calculateOperationsCanSupport(tracker, output);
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
            //Ensure that we check that we have enough for that the recipe matches *and* also that we have enough for how much we need to use
            if (!stored.isEmpty() && recipe.test(itemInput, stored)) {
                ChemicalStack needed = chemicalInputHandler.getRecipeInput(recipe.getChemicalInput());
                return !needed.isEmpty() && stored.amount() >= needed.amount();
            }
        }
        return false;
    }

    @Override
    protected boolean useResources(int operations, TransactionContext transaction) {
        if (chemicalUsageMultiplier <= 0 || recipeChemical.isEmpty()) {
            return true;
        }
        return chemicalInputHandler.use(recipeChemical, operations * chemicalUsageMultiplier, transaction);
    }

    @Override
    protected boolean finishProcessing(int operations, TransactionContext transaction) {
        return output != null && itemInputHandler.use(recipeItem, operations, transaction)
               && outputHandler.handleOutput(output, operations, transaction);
    }
}
