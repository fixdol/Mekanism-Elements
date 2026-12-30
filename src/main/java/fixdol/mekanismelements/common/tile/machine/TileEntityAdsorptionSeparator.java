package fixdol.mekanismelements.common.tile.machine;

import fixdol.mekanismelements.common.tile.MSSideConfigHelper;
import mekanism.common.registries.MekanismDataComponents;
import net.minecraft.core.component.DataComponentGetter;
import fixdol.mekanismelements.common.capabilities.MSMachineEnergyContainer;
import fixdol.mekanismelements.common.registries.MSBlocks;
import java.util.List;
import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.inventory.IInventorySlot;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.capabilities.holder.container.IContainerHolder;
import mekanism.common.capabilities.holder.container.MekContainerHelper;
import mekanism.common.capabilities.holder.single.ISingleContainerHolder;
import mekanism.common.capabilities.holder.single.SingleConfigHolder;
import mekanism.common.inventory.container.slot.ContainerSlotType;
import mekanism.common.inventory.container.slot.SlotOverlay;
import mekanism.common.inventory.slot.ChemicalInventorySlot;
import mekanism.common.inventory.slot.EnergyInventorySlot;
import mekanism.common.inventory.slot.FluidInventorySlot;
import mekanism.common.inventory.slot.InputInventorySlot;
import mekanism.common.inventory.slot.OutputInventorySlot;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.block.state.BlockState;
import fixdol.mekanismelements.client.MSJEIRecipeType;
import fixdol.mekanismelements.common.recipe.MSRecipeType;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.recipes.cache.CachedRecipe;
import mekanism.api.recipes.cache.CachedRecipe.OperationTracker.RecipeError;
import mekanism.api.recipes.inputs.IInputHandler;
import mekanism.api.recipes.inputs.InputHelper;
import mekanism.api.recipes.outputs.IOutputHandler;
import mekanism.api.recipes.outputs.OutputHelper;
import mekanism.client.recipe_viewer.type.IRecipeViewerRecipeType;
import mekanism.common.inventory.warning.WarningTracker.WarningType;
import mekanism.common.recipe.IMekanismRecipeTypeProvider;
import mekanism.common.tile.prefab.TileEntityProgressMachine;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import fixdol.mekanismelements.api.recipes.cache.AdsorptionCachedRecipe;
import fixdol.mekanismelements.common.recipe.lookup.ItemFluidInputRecipeCache;
import mekanism.api.fluid.IFluidTank;
import mekanism.common.capabilities.fluid.BasicFluidTank;
import mekanism.common.recipe.lookup.IDoubleRecipeLookupHandler;
import mekanism.common.util.StatUtils;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class TileEntityAdsorptionSeparator extends TileEntityProgressMachine<AdsorptionRecipe> implements
      IDoubleRecipeLookupHandler<Item, ItemStack, Fluid, FluidStack, AdsorptionRecipe, ItemFluidInputRecipeCache<AdsorptionRecipe>> {

    private static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
          RecipeError.NOT_ENOUGH_ENERGY,
          RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
          RecipeError.NOT_ENOUGH_INPUT,
          RecipeError.NOT_ENOUGH_SECONDARY_INPUT,
          RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
          RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT
    );
    private static final int MAX_AMOUNT = 10_000;
    public static final int BASE_TICKS_REQUIRED = 20;

    public IFluidTank inputTank;
    public IChemicalTank chemicalOutputTank;
    public double injectUsage = 1;

    private final IOutputHandler<mekanism.api.chemical.ChemicalStackTemplate> outputHandler;
    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Fluid, FluidStack> fluidInputHandler;
    private final RecipeContainers recipeContainers;

    private MachineEnergyContainer<TileEntityAdsorptionSeparator> energyContainer;
    InputInventorySlot inputSlot;
    ChemicalInventorySlot outputSlot;
    EnergyInventorySlot energySlot;

    public TileEntityAdsorptionSeparator(BlockPos pos, BlockState state) {
        super(MSBlocks.ADSORPTION_SEPARATOR, pos, state, TRACKED_ERROR_TYPES, BASE_TICKS_REQUIRED);
        getConfig().setupItemIOConfig(inputSlot, outputSlot, energySlot);

        ConfigInfo fluidConfig = getConfig().setupInputConfig(TransmissionType.FLUID, inputTank);
        fluidConfig.setDataType(DataType.INPUT, RelativeSide.LEFT);
        fluidConfig.setDataType(DataType.INPUT, RelativeSide.BACK);

        ConfigInfo chemicalConfig = getConfig().setupOutputConfig(TransmissionType.CHEMICAL, chemicalOutputTank);
        chemicalConfig.setDataType(DataType.OUTPUT, RelativeSide.RIGHT);
        chemicalConfig.setDataType(DataType.OUTPUT, RelativeSide.FRONT);

        ConfigInfo energyConfig = getConfig().setupInputConfig(TransmissionType.ENERGY, energyContainer);
        for (RelativeSide side : RelativeSide.values()) {
            energyConfig.setDataType(DataType.INPUT, side);
        }

        ejectorComponent.setOutputData(getConfig(), TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL)
              .setCanFluidTankEject((type, tank) -> tank != inputTank);

        itemInputHandler = InputHelper.getInputHandler(inputSlot, RecipeError.NOT_ENOUGH_INPUT);
        fluidInputHandler = InputHelper.getInputHandler(inputTank, RecipeError.NOT_ENOUGH_SECONDARY_INPUT);
        outputHandler = OutputHelper.getOutputHandler(chemicalOutputTank, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        recipeContainers = new RecipeContainers(List.of(inputSlot, inputTank), chemicalOutputTank);
    }

    @Override
    protected boolean hasItemOutput() {
        return false;
    }

    @Override
    protected IContainerHolder<IFluidTank> getInitialFluidTanks(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IFluidTank> builder = MekContainerHelper.forSideWithFluidConfig(this);
        builder.addContainer(inputTank = BasicFluidTank.input(MAX_AMOUNT, this::containsRecipeB, recipeCacheListener));
        return builder.build();
    }

    @Override
    protected IContainerHolder<IChemicalTank> getInitialChemicalTanks(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IChemicalTank> builder = MekContainerHelper.forSideWithChemicalConfig(this);
        builder.addContainer(chemicalOutputTank = BasicChemicalTank.output(MAX_AMOUNT, recipeCacheUnpauseListener));
        return builder.build();
    }

    @Override
    protected ISingleContainerHolder<IEnergyContainer> getInitialEnergyContainer(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        energyContainer = MSMachineEnergyContainer.create(this, recipeCacheUnpauseListener);
        return SingleConfigHolder.energy(energyContainer, this);
    }

    @Override
    public MachineEnergyContainer<TileEntityAdsorptionSeparator> energyContainer() {
        return energyContainer;
    }

    @Override
    protected IContainerHolder<IInventorySlot> getInitialInventory(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IInventorySlot> builder = MekContainerHelper.forSideWithItemConfig(this);
        builder.addContainer(inputSlot = InputInventorySlot.at((itemType, _) -> containsRecipeAB(itemType, inputTank.resource()), this::containsRecipeA,
                    recipeCacheListener, 80, 22, Slot.Section.INPUT))
              .tracksWarnings(slot -> slot.warning(WarningType.NO_MATCHING_RECIPE, getWarningCheck(RecipeError.NOT_ENOUGH_INPUT)));
        builder.addContainer(outputSlot = ChemicalInventorySlot.drain(chemicalOutputTank, listener, 152, 55, Slot.Section.RESULT));
        builder.addContainer(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 152, 14));
        outputSlot.setSlotOverlay(SlotOverlay.PLUS);
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer(ServerLevel level) {
        boolean sendUpdatePacket = super.onUpdateServer(level);
        energySlot.fillContainerOrConvert(null);
        outputSlot.drainTankIntoSlot(null);
        recipeCacheLookupMonitor.updateAndProcess(level);
        return sendUpdatePacket;
    }

    @Override
    public IMekanismRecipeTypeProvider<?, ?, ?, AdsorptionRecipe, ItemFluidInputRecipeCache<AdsorptionRecipe>> getRecipeType() {
        return MSRecipeType.ADSORPTION;
    }

    @Override
    public IRecipeViewerRecipeType<AdsorptionRecipe> recipeViewerType() {
        return MSJEIRecipeType.ADSORPTION_SEPARATOR;
    }

    @Override
    public RecipeHolder<AdsorptionRecipe> getRecipe(int cacheIndex) {
        return findFirstRecipe(itemInputHandler, fluidInputHandler);
    }

    @Override
    public CachedRecipe<AdsorptionRecipe> createNewCachedRecipe(AdsorptionRecipe recipe, int cacheIndex, ContextMap recipeContext) {
        return setCommonSettings(new AdsorptionCachedRecipe(recipe, recheckAllRecipeErrors, itemInputHandler, fluidInputHandler,
              () -> StatUtils.inversePoisson(injectUsage), outputHandler));
    }

    @Override
    public RecipeContainers getRecipeContainers(int cacheIndex) {
        return recipeContainers;
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter input) {
        MSSideConfigHelper.clearStoredSides(getConfig(), input.get(MekanismDataComponents.SIDE_CONFIG));
        super.applyImplicitComponents(input);
    }
}
