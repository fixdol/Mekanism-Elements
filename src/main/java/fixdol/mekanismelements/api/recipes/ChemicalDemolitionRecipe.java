package fixdol.mekanismelements.api.recipes;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.world.item.ItemStackTemplate;
import mekanism.api.chemical.Chemical;
import mekanism.api.recipes.ItemStackChemicalToObjectRecipe;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.core.TypedInstance;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.jetbrains.annotations.Contract;

public abstract class ChemicalDemolitionRecipe extends ItemStackChemicalToObjectRecipe<ChemicalDemolitionRecipe.DemolitionOutput, MSBookCategory, MSBookInfo> {

    private final ItemStackIngredient itemInput;
    private final ChemicalStackIngredient chemicalInput;
    private final ItemStackTemplate firstOutput;
    private final ItemStackTemplate secondOutput;

    protected ChemicalDemolitionRecipe(CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput,
          float experience, ItemStackTemplate firstOutput, ItemStackTemplate secondOutput) {
        super(commonInfo, bookInfo, experience);
        this.itemInput = Objects.requireNonNull(itemInput, "Item input cannot be null.");
        this.chemicalInput = Objects.requireNonNull(chemicalInput, "Chemical input cannot be null.");
        this.firstOutput = Objects.requireNonNull(firstOutput, "First output cannot be null.");
        this.secondOutput = Objects.requireNonNull(secondOutput, "Second output cannot be null.");
    }

    @Override
    public ItemStackIngredient getItemInput() {
        return itemInput;
    }

    @Override
    public ChemicalStackIngredient getChemicalInput() {
        return chemicalInput;
    }

    @Override
    public boolean perTickUsage() {
        return false;
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of();
    }

    @Override
    @Contract(pure = true)
    public DemolitionOutput getOutput(TypedInstance<Item> inputItem, TypedInstance<Chemical> inputChemical) {
        return new DemolitionOutput(firstOutput, secondOutput);
    }

    public ItemStackTemplate getFirstOutputRaw() {
        return firstOutput;
    }

    public ItemStackTemplate getSecondOutputRaw() {
        return secondOutput;
    }

    @Override
    public List<DemolitionOutput> getOutputDefinition(ContextMap contextMap) {
        return Collections.singletonList(new DemolitionOutput(firstOutput, secondOutput));
    }

    @Override
    public SlotDisplay getOutputDisplay() {
        return new SlotDisplay.ItemStackSlotDisplay(firstOutput);
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChemicalDemolitionRecipe other = (ChemicalDemolitionRecipe) o;
        return itemInput.equals(other.itemInput) && chemicalInput.equals(other.chemicalInput) && firstOutput.equals(other.firstOutput)
               && secondOutput.equals(other.secondOutput);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemInput, chemicalInput, firstOutput, secondOutput);
    }

    public record DemolitionOutput(ItemStackTemplate first, ItemStackTemplate second) {
    }
}
