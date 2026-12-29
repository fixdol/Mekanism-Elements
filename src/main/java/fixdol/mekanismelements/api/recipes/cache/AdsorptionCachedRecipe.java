package fixdol.mekanismelements.api.recipes.cache;

import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.outputs.IOutputHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jetbrains.annotations.Nullable;

/**
 * The item is a catalyst (never consumed), only the fluid is used up every tick.
 */
public class AdsorptionCachedRecipe extends CachedRecipe<AdsorptionRecipe> {

    private final IOutputHandler<ChemicalStackTemplate> outputHandler;
    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Fluid, FluidStack> fluidInputHandler;
    private final IntSupplier fluidUsage;
    private int fluidUsageMultiplier;

    private ItemStack recipeItem = ItemStack.EMPTY;
    private FluidStack recipeFluid = FluidStack.EMPTY;
    @Nullable
    private ChemicalStackTemplate output;

    public AdsorptionCachedRecipe(AdsorptionRecipe recipe, BooleanSupplier recheckAllErrors, IInputHandler<Item, ItemStack> itemInputHandler,
          IInputHandler<Fluid, FluidStack> fluidInputHandler, IntSupplier fluidUsage, IOutputHandler<ChemicalStackTemplate> outputHandler) {
        super(recipe, recheckAllErrors);
        this.itemInputHandler = Objects.requireNonNull(itemInputHandler, "Item input handler cannot be null.");
        this.fluidInputHandler = Objects.requireNonNull(fluidInputHandler, "Fluid input handler cannot be null.");
        this.fluidUsage = Objects.requireNonNull(fluidUsage, "Fluid usage cannot be null.");
        this.outputHandler = Objects.requireNonNull(outputHandler, "Output handler cannot be null.");
    }

    @Override
    protected void setupVariableValues() {
        fluidUsageMultiplier = Math.max(fluidUsage.getAsInt(), 0);
    }

    @Override
    protected void calculateOperationsThisTick(OperationTracker tracker) {
        super.calculateOperationsThisTick(tracker);
        if (tracker.shouldContinueChecking()) {
            recipeItem = itemInputHandler.getRecipeInput(recipe.getItemInput());
            if (itemInputHandler.isEmpty(recipeItem)) {
                tracker.mismatchedRecipe();
            } else {
                recipeFluid = fluidInputHandler.getRecipeInput(recipe.getFluidInput());
                if (fluidInputHandler.isEmpty(recipeFluid)) {
                    tracker.updateOperations(0);
                    if (!tracker.shouldContinueChecking()) {
                        return;
                    }
                }
                itemInputHandler.calculateOperationsCanSupport(tracker, recipeItem);
                if (!fluidInputHandler.isEmpty(recipeFluid) && tracker.shouldContinueChecking()) {
                    fluidInputHandler.calculateOperationsCanSupport(tracker, recipeFluid, false, fluidUsageMultiplier);
                    if (tracker.shouldContinueChecking()) {
                        output = recipe.getOutput(recipeItem, recipeFluid);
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
            FluidStack fluidStack = fluidInputHandler.getInput();
            if (!fluidStack.isEmpty() && recipe.test(itemInput, fluidStack)) {
                FluidStack needed = fluidInputHandler.getRecipeInput(recipe.getFluidInput());
                return !needed.isEmpty() && fluidStack.getAmount() >= needed.getAmount();
            }
        }
        return false;
    }

    @Override
    protected boolean useResources(int operations, TransactionContext transaction) {
        if (fluidUsageMultiplier <= 0 || recipeFluid.isEmpty()) {
            return true;
        }
        return fluidInputHandler.use(recipeFluid, operations * fluidUsageMultiplier, transaction);
    }

    @Override
    protected boolean finishProcessing(int operations, TransactionContext transaction) {
        return output != null && outputHandler.handleOutput(output, operations, transaction);
    }
}
