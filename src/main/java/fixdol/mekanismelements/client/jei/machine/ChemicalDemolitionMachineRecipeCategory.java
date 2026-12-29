package fixdol.mekanismelements.client.jei.machine;

import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import fixdol.mekanismelements.common.tile.machine.TileEntityChemicalDemolitionMachine;
import mekanism.api.chemical.ChemicalStack;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.client.recipe_viewer.jei.HolderRecipeCategory;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.tile.component.config.DataType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import org.jetbrains.annotations.NotNull;

public class ChemicalDemolitionMachineRecipeCategory extends HolderRecipeCategory<ChemicalDemolitionRecipe> {
    private final GuiGauge<?> inputGauge;
    private final GuiSlot firstOutputSlot;
    private final GuiSlot secondOutputSlot;
    private final GuiSlot inputSlot;

    public ChemicalDemolitionMachineRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<ChemicalDemolitionRecipe> recipeType) {
        super(helper, recipeType);
        inputGauge = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.INPUT), this, 7, 4));
        firstOutputSlot = addSlot(SlotType.OUTPUT, 116, 35);
        secondOutputSlot = addSlot(SlotType.OUTPUT, 134, 35);
        inputSlot = addSlot(SlotType.INPUT, 28, 36);
        addSlot(SlotType.EXTRA, 8, 65).with(SlotOverlay.MINUS);
        addSlot(SlotType.POWER, 154, 62).with(SlotOverlay.POWER);
        addSimpleProgress(ProgressType.LARGE_RIGHT, 54, 40);
        addElement(new GuiVerticalPowerBar(this, () -> 1.0, 164, 5));
    }

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, RecipeHolder<ChemicalDemolitionRecipe> recipeHolder, @NotNull IFocusGroup focusGroup) {
        ChemicalDemolitionRecipe recipe = recipeHolder.value();
        initItem(builder, RecipeIngredientRole.INPUT, inputSlot, recipe.getItemInput().display());
        initChemical(builder, RecipeIngredientRole.INPUT, inputGauge, recipe.getChemicalInput().display().scale(TileEntityChemicalDemolitionMachine.BASE_TICKS_REQUIRED));
        initItem(builder, RecipeIngredientRole.OUTPUT, firstOutputSlot, new SlotDisplay.ItemStackSlotDisplay(recipe.getFirstOutputRaw()));
        initItem(builder, RecipeIngredientRole.OUTPUT, secondOutputSlot, new SlotDisplay.ItemStackSlotDisplay(recipe.getSecondOutputRaw()));
    }

}
