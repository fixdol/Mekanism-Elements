package fixdol.mekanismelements.client.jei.machine;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapCodec;
import fixdol.mekanismelements.client.MSRecipeViewerText;
import fixdol.mekanismelements.common.registries.MSGases;
import fixdol.mekanismelements.common.tile.machine.TileEntityAirCompressor;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackSlotDisplay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiChemicalGauge;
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
import org.jetbrains.annotations.NotNull;

import java.util.List;


public class AirCompressorRecipeCategory extends BaseRecipeCategory<AirCompressorInfoRecipe> {

    private static final List<Component> DESCRIPTION = List.of(
            Component.translatable("description.mekanismelements.air_compressor")
    );

    private final GuiGauge<?> outputGauge;

    public AirCompressorRecipeCategory(IGuiHelper helper, IRecipeViewerRecipeType<AirCompressorInfoRecipe> recipeType) {
        super(helper, recipeType);
        addElement(new GuiInnerScreen(this, 5, 5, 122, 70, () -> MSRecipeViewerText.wrapForInnerScreen(DESCRIPTION.get(0))).clearFormat());
        outputGauge = addElement(GuiChemicalGauge.getDummy(GaugeType.STANDARD.with(DataType.OUTPUT), this, 131, 5));
    }

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, AirCompressorInfoRecipe recipe, @NotNull IFocusGroup focusGroup) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) {
            initChemical(builder, RecipeIngredientRole.OUTPUT, outputGauge,
                  new ChemicalStackSlotDisplay(new ChemicalStackTemplate(level.registryAccess().holderOrThrow(MSGases.COMPRESSED_AIR), TileEntityAirCompressor.AIR_PER_OPERATION)));
        }
    }

    @Override
    public Codec<AirCompressorInfoRecipe> getCodec(ICodecHelper codecHelper, IRecipeManager recipeManager) {
        return MapCodec.unitCodec(AirCompressorInfoRecipe.INSTANCE);
    }

    @Override
    public Identifier getIdentifier(AirCompressorInfoRecipe recipe) {
        return AirCompressorRecipeViewerType.INSTANCE.id();
    }

    @Override
    public List<Identifier> getSourceRecipeIds(AirCompressorInfoRecipe recipe) {
        return List.of();
    }
}