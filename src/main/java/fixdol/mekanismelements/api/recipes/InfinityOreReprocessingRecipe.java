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

public abstract class InfinityOreReprocessingRecipe extends ItemStackChemicalToObjectRecipe<ItemStackTemplate, MSBookCategory, MSBookInfo> {

    private final ItemStackIngredient itemInput;
    private final ChemicalStackIngredient chemicalInput;
    private final ItemStackTemplate output;

    protected InfinityOreReprocessingRecipe(CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, float experience,
          ItemStackTemplate output) {
        super(commonInfo, bookInfo, experience);
        this.itemInput = Objects.requireNonNull(itemInput, "Item input cannot be null.");
        this.chemicalInput = Objects.requireNonNull(chemicalInput, "Chemical input cannot be null.");
        this.output = Objects.requireNonNull(output, "Output cannot be null.");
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
    public ItemStackTemplate getOutput(TypedInstance<Item> inputItem, TypedInstance<Chemical> inputChemical) {
        return output;
    }

    public ItemStackTemplate getOutputRaw() {
        return output;
    }

    @Override
    public List<ItemStackTemplate> getOutputDefinition(ContextMap contextMap) {
        return Collections.singletonList(output);
    }

    @Override
    public SlotDisplay getOutputDisplay() {
        return new SlotDisplay.ItemStackSlotDisplay(output);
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
        return Objects.hash(itemInput, chemicalInput, output);
    }
}
