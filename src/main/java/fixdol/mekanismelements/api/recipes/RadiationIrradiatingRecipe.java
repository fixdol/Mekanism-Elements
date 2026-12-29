package fixdol.mekanismelements.api.recipes;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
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

public abstract class RadiationIrradiatingRecipe extends ItemStackChemicalToObjectRecipe<ChemicalStackTemplate, MSBookCategory, MSBookInfo> {

    private final ItemStackIngredient itemInput;
    private final ChemicalStackIngredient chemicalInput;
    private final ChemicalStackTemplate output;

    protected RadiationIrradiatingRecipe(CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, float experience,
          ChemicalStackTemplate output) {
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
        return true;
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of();
    }

    @Override
    @Contract(pure = true)
    public ChemicalStackTemplate getOutput(TypedInstance<Item> inputItem, TypedInstance<Chemical> inputChemical) {
        return output;
    }

    public ChemicalStackTemplate getOutputRaw() {
        return output;
    }

    @Override
    public List<ChemicalStackTemplate> getOutputDefinition(ContextMap contextMap) {
        return Collections.singletonList(output);
    }

    @Override
    public SlotDisplay getOutputDisplay() {
        return new ChemicalStackSlotDisplay(output);
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RadiationIrradiatingRecipe other = (RadiationIrradiatingRecipe) o;
        return itemInput.equals(other.itemInput) && chemicalInput.equals(other.chemicalInput) && output.equals(other.output);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemInput, chemicalInput, output);
    }
}
