package fixdol.mekanismelements.client.jei.machine;

import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import net.minecraft.world.item.crafting.RecipeHolder;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.tile.component.config.DataType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import org.jetbrains.annotations.NotNull;

public class InfinityOreReprocessingRecipeCategory extends HolderRecipeCategory<InfinityOreReprocessingRecipe> {

    private final GuiSlot itemInput;
    private final GuiGauge<?> chemicalInput;
    private final GuiSlot output;

    public InfinityOreReprocessingRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<InfinityOreReprocessingRecipe> recipeType) {
        super(helper, recipeType);
        chemicalInput = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT), this, 42, 13));
        itemInput = addSlot(SlotType.INPUT, 21, 17).with(SlotOverlay.MINUS);
        addConstantProgress(ProgressType.LARGE_RIGHT, 64, 40);
        output = addSlot(SlotType.OUTPUT, 116, 36);
        addElement(new GuiVerticalPowerBar(this, () -> 1.0, 164, 15));
        addSlot(SlotType.POWER, 144, 35).with(SlotOverlay.POWER);
    }

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, RecipeHolder<InfinityOreReprocessingRecipe> recipeHolder, @NotNull IFocusGroup focusGroup) {
        InfinityOreReprocessingRecipe recipe = recipeHolder.value();
        initItem(builder, RecipeIngredientRole.INPUT, itemInput, recipe.getItemInput().display());
        initChemical(builder, RecipeIngredientRole.INPUT, chemicalInput, recipe.getChemicalInput().display());
        initItem(builder, RecipeIngredientRole.OUTPUT, output, recipe.getOutputDisplay());
    }

}
