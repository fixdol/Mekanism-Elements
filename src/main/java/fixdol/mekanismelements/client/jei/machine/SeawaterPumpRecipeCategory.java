package fixdol.mekanismelements.client.jei.machine;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapCodec;
import fixdol.mekanismelements.client.MSRecipeViewerText;
import fixdol.mekanismelements.common.registries.MSFluids;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.recipe_viewer.jei.BaseRecipeCategory;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.tile.component.config.DataType;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.ICodecHelper;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import fixdol.mekanismelements.common.tile.machine.TileEntitySeawaterPump;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.neoforged.neoforge.fluids.crafting.display.FluidStackSlotDisplay;
import org.jetbrains.annotations.NotNull;

import java.util.List;


public class SeawaterPumpRecipeCategory extends BaseRecipeCategory<SeawaterPumpInfoRecipe> {

    private static final List<Component> DESCRIPTION = List.of(
            Component.translatable("description.mekanismelements.seawater_pump")
    );

    private final GuiGauge<?> outputGauge;

    public SeawaterPumpRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<SeawaterPumpInfoRecipe> recipeType) {
        super(helper, recipeType);
        addElement(new GuiInnerScreen(this, 5, 5, 122, 70, () -> MSRecipeViewerText.wrapForInnerScreen(DESCRIPTION.get(0))).clearFormat());
        outputGauge = addElement(GuiFluidGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT), this, 131, 5));
    }

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, SeawaterPumpInfoRecipe recipe, @NotNull IFocusGroup focusGroup) {
        initFluid(builder, RecipeIngredientRole.OUTPUT, outputGauge, new FluidStackSlotDisplay(new FluidStackTemplate(MSFluids.SEAWATER.get(), TileEntitySeawaterPump.SEAWATER_PER_OPERATION)));
    }

    @Override
    public Codec<SeawaterPumpInfoRecipe> getCodec(ICodecHelper codecHelper, IRecipeManager recipeManager) {
        return MapCodec.unitCodec(SeawaterPumpInfoRecipe.INSTANCE);
    }

    @Override
    public Identifier getIdentifier(SeawaterPumpInfoRecipe recipe) {
        return SeawaterPumpRecipeViewerType.INSTANCE.id();
    }

    @Override
    public List<Identifier> getSourceRecipeIds(SeawaterPumpInfoRecipe recipe) {
        return List.of();
    }
}