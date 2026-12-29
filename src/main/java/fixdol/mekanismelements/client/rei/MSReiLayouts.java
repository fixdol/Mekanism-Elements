package fixdol.mekanismelements.client.rei;

import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import fixdol.mekanismelements.api.recipes.RadiationIrradiatingRecipe;
import fixdol.mekanismelements.client.MSJEIRecipeType;
import fixdol.mekanismelements.client.jei.machine.AirCompressorRecipeViewerType;
import fixdol.mekanismelements.client.jei.machine.SeawaterPumpRecipeViewerType;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.tile.machine.TileEntityAdsorptionSeparator;
import fixdol.mekanismelements.common.tile.machine.TileEntityAirCompressor;
import fixdol.mekanismelements.common.tile.machine.TileEntityChemicalDemolitionMachine;
import fixdol.mekanismelements.common.tile.machine.TileEntityRadiationIrradiator;
import fixdol.mekanismelements.common.tile.machine.TileEntitySeawaterPump;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;
import mekanism.api.chemical.ChemicalStack;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.progress.ProgressType;
import mekanism.client.gui.element.slot.GuiSlot;
import mekanism.client.gui.element.slot.SlotType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.tile.component.config.DataType;
import fixdol.mekanismelements.common.registries.MSFluids;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.recipes.ingredients.chemical.display.ChemicalStackContentsFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.DisplayContentsFactory;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.neoforged.neoforge.fluids.crafting.display.FluidStackContentsFactory;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.List;
import java.util.Optional;

/**
 * The layout of each machine, with the same coordinates as its JEI and EMI categories.
 */
final class MSReiLayouts {
        private MSReiLayouts() {
    }

    static MSReiDisplay adsorption(RecipeHolder<AdsorptionRecipe> holder) {
        AdsorptionRecipe recipe = holder.value();
        EntryIngredient item = EntryIngredients.ofSlotDisplay(recipe.getItemInput().display());
        // The machine consumes the fluid for the whole operation, so show the scaled amount like the JEI category does
        List<FluidStack> fluids = resolve(recipe.getFluidInput().display().scale(TileEntityAdsorptionSeparator.BASE_TICKS_REQUIRED), FluidStackContentsFactory.INSTANCE);
        FluidStack fluid = fluids.isEmpty() ? FluidStack.EMPTY : fluids.get(0);
        ChemicalStack output = first(resolve(recipe.getOutputDisplay(), ChemicalStackContentsFactory.INSTANCE));
        return new MSReiDisplay(MSJEIRecipeType.ADSORPTION_SEPARATOR, List.of(item, fluidEntries(fluids)), List.of(),
                Optional.of(holder.id().identifier()), b -> {
            b.fluidGauge(GaugeType.MEDIUM, DataType.INPUT, 17, 13, fluid);
            b.chemicalGauge(GaugeType.STANDARD, DataType.OUTPUT, 131, 13, output);
            GuiSlot input = b.slot(SlotType.INPUT, 80, 22);
            b.entries(input, item, false);
            b.slot(SlotType.OUTPUT, 152, 55).with(SlotOverlay.PLUS);
            b.slot(SlotType.POWER, 152, 14).with(SlotOverlay.POWER);
            b.progress(ProgressType.LARGE_RIGHT, 64, 40, TileEntityAdsorptionSeparator.BASE_TICKS_REQUIRED);
            b.horizontalPowerBar(115, 75);
        });
    }

    static MSReiDisplay chemicalDemolition(RecipeHolder<ChemicalDemolitionRecipe> holder) {
        ChemicalDemolitionRecipe recipe = holder.value();
        EntryIngredient item = EntryIngredients.ofSlotDisplay(recipe.getItemInput().display());
        ChemicalStack input = first(resolve(recipe.getChemicalInput().display().scale(TileEntityChemicalDemolitionMachine.BASE_TICKS_REQUIRED), ChemicalStackContentsFactory.INSTANCE));
        EntryIngredient first = EntryIngredients.ofSlotDisplay(new SlotDisplay.ItemStackSlotDisplay(recipe.getFirstOutputRaw()));
        EntryIngredient second = EntryIngredients.ofSlotDisplay(new SlotDisplay.ItemStackSlotDisplay(recipe.getSecondOutputRaw()));
        return new MSReiDisplay(MSJEIRecipeType.CHEMICAL_DEMOLITION_MACHINE, List.of(item), List.of(first, second),
                Optional.of(holder.id().identifier()), b -> {
            b.chemicalGauge(GaugeType.STANDARD, DataType.INPUT, 7, 4, input);
            b.entries(b.slot(SlotType.OUTPUT, 115, 34), first, true);
            b.entries(b.slot(SlotType.OUTPUT, 133, 34), second, true);
            GuiSlot inputSlot = b.slot(SlotType.INPUT, 28, 36);
            b.entries(inputSlot, item, false);
            b.slot(SlotType.EXTRA, 8, 65).with(SlotOverlay.MINUS);
            b.slot(SlotType.POWER, 154, 62).with(SlotOverlay.POWER);
            b.progress(ProgressType.LARGE_RIGHT, 54, 40, TileEntityChemicalDemolitionMachine.BASE_TICKS_REQUIRED);
            b.verticalPowerBar(164, 5);
        });
    }

    static MSReiDisplay radiationIrradiating(RecipeHolder<RadiationIrradiatingRecipe> holder) {
        RadiationIrradiatingRecipe recipe = holder.value();
        EntryIngredient item = EntryIngredients.ofSlotDisplay(recipe.getItemInput().display());
        ChemicalStack input = first(resolve(recipe.getChemicalInput().display().scale(TileEntityRadiationIrradiator.BASE_TICKS_REQUIRED), ChemicalStackContentsFactory.INSTANCE));
        ChemicalStack output = first(resolve(recipe.getOutputDisplay(), ChemicalStackContentsFactory.INSTANCE));
        return new MSReiDisplay(MSJEIRecipeType.RADIATION_IRRADIATOR, List.of(item), List.of(),
                Optional.of(holder.id().identifier()), b -> {
            b.chemicalGauge(GaugeType.STANDARD, DataType.INPUT, 28, 13, input);
            b.chemicalGauge(GaugeType.STANDARD, DataType.OUTPUT, 131, 13, output);
            GuiSlot inputSlot = b.slot(SlotType.INPUT, 7, 36);
            b.entries(inputSlot, item, false);
            b.slot(SlotType.EXTRA, 7, 55).with(SlotOverlay.MINUS);
            b.slot(SlotType.OUTPUT, 152, 55).with(SlotOverlay.PLUS);
            b.slot(SlotType.POWER, 152, 14).with(SlotOverlay.POWER);
            b.progress(ProgressType.LARGE_RIGHT, 64, 40, TileEntityRadiationIrradiator.BASE_TICKS_REQUIRED);
            b.horizontalPowerBar(115, 75);
        });
    }

    static MSReiDisplay infinityOreReprocessing(RecipeHolder<InfinityOreReprocessingRecipe> holder) {
        InfinityOreReprocessingRecipe recipe = holder.value();
        EntryIngredient item = EntryIngredients.ofSlotDisplay(recipe.getItemInput().display());
        ChemicalStack chemical = first(resolve(recipe.getChemicalInput().display(), ChemicalStackContentsFactory.INSTANCE));
        EntryIngredient output = EntryIngredients.ofSlotDisplay(recipe.getOutputDisplay());
        return new MSReiDisplay(MSJEIRecipeType.INFINITY_ORE_REPROCESSING, List.of(item), List.of(output),
                Optional.of(holder.id().identifier()), b -> {
            b.chemicalGauge(GaugeType.STANDARD, DataType.INPUT, 42, 13, chemical);
            GuiSlot itemInput = b.slot(SlotType.INPUT, 21, 17).with(SlotOverlay.MINUS);
            b.entries(itemInput, item, false);
            b.constantProgress(ProgressType.LARGE_RIGHT, 64, 40);
            GuiSlot outputSlot = b.slot(SlotType.OUTPUT, 116, 36);
            b.entries(outputSlot, output, true);
            b.verticalPowerBar(164, 15);
            b.slot(SlotType.POWER, 144, 35).with(SlotOverlay.POWER);
        });
    }

    static MSReiDisplay airCompressor() {
        ChemicalStack compressedAir = new ChemicalStack(Minecraft.getInstance().level.registryAccess().holderOrThrow(MSGases.COMPRESSED_AIR), TileEntityAirCompressor.AIR_PER_OPERATION);
        Component description = Component.translatable("description.mekanismelements.air_compressor");
        return new MSReiDisplay(AirCompressorRecipeViewerType.INSTANCE, List.of(), List.of(),
                Optional.of(MekanismElements.rl("/air_compressor")), b -> {
            b.infoScreen(5, 5, 122, 70, description);
            b.chemicalGauge(GaugeType.STANDARD, DataType.OUTPUT, 131, 5, compressedAir);
        });
    }

    static MSReiDisplay seawaterPump() {
        FluidStack seawater = new FluidStack(MSFluids.SEAWATER.get(), TileEntitySeawaterPump.SEAWATER_PER_OPERATION);
        Component description = Component.translatable("description.mekanismelements.seawater_pump");
        return new MSReiDisplay(SeawaterPumpRecipeViewerType.INSTANCE, List.of(), List.of(fluidEntries(List.of(seawater))),
                Optional.of(MekanismElements.rl("/seawater_pump")), b -> {
            b.infoScreen(5, 5, 122, 70, description);
            b.fluidGauge(GaugeType.STANDARD, DataType.OUTPUT, 131, 5, seawater);
        });
    }


    private static <T> List<T> resolve(SlotDisplay display, DisplayContentsFactory<T> factory) {
        return display.resolve(EntryIngredients.slotDisplayContext(), factory).toList();
    }

    private static EntryIngredient fluidEntries(List<FluidStack> fluids) {
        EntryIngredient.Builder builder = EntryIngredient.builder();
        for (FluidStack fluid : fluids) {
            builder.add(EntryStacks.of(fluid.typeHolder().value(), fluid.amount()));
        }
        return builder.build();
    }

    private static ChemicalStack first(List<ChemicalStack> stacks) {
        return stacks.isEmpty() ? ChemicalStack.EMPTY : stacks.get(0);
    }
}
