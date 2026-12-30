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
import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import mekanism.api.recipes.cache.TwoInputCachedRecipe;
import mekanism.common.recipe.lookup.IDoubleRecipeLookupHandler.ItemChemicalRecipeLookupHandler;
import mekanism.common.recipe.lookup.cache.InputRecipeCache.ItemChemical;
import net.minecraft.world.item.ItemStackTemplate;

public class TileEntityInfinityOreReprocessing extends TileEntityProgressMachine<InfinityOreReprocessingRecipe> implements ItemChemicalRecipeLookupHandler<InfinityOreReprocessingRecipe> {

    private static final List<RecipeError> TRACKED_ERROR_TYPES = List.of(
          RecipeError.NOT_ENOUGH_ENERGY,
          RecipeError.NOT_ENOUGH_ENERGY_REDUCED_RATE,
          RecipeError.NOT_ENOUGH_INPUT,
          RecipeError.NOT_ENOUGH_OUTPUT_SPACE,
          RecipeError.INPUT_DOESNT_PRODUCE_OUTPUT
    );
    private static final int MAX_CHEMICAL = 10_000;
    public static final int BASE_TICKS_REQUIRED = 100;

    public IChemicalTank chemicalInputTank;
    public OutputInventorySlot outputSlot;
    public InputInventorySlot itemInputSlot;

    private final IInputHandler<Item, ItemStack> itemInputHandler;
    private final IInputHandler<Chemical, ChemicalStack> chemicalInputHandler;
    private final IOutputHandler<ItemStackTemplate> outputHandler;
    private final RecipeContainers recipeContainers;

    private MachineEnergyContainer<TileEntityInfinityOreReprocessing> energyContainer;
    private ChemicalInventorySlot chemicalInputSlot;
    private EnergyInventorySlot energySlot;

    public TileEntityInfinityOreReprocessing(BlockPos pos, BlockState state) {
        super(MSBlocks.INFINITY_ORE_REPROCESSING, pos, state, TRACKED_ERROR_TYPES, BASE_TICKS_REQUIRED);
        getConfig().setupItemIOConfig(itemInputSlot, outputSlot, energySlot);

        ConfigInfo chemicalConfig = getConfig().setupInputConfig(TransmissionType.CHEMICAL, chemicalInputTank);
        chemicalConfig.setDataType(DataType.INPUT, RelativeSide.LEFT);
        chemicalConfig.setDataType(DataType.INPUT, RelativeSide.BACK);

        ConfigInfo energyConfig = getConfig().setupInputConfig(TransmissionType.ENERGY, energyContainer);
        for (RelativeSide side : RelativeSide.values()) {
            energyConfig.setDataType(DataType.INPUT, side);
        }

        ejectorComponent.setOutputData(getConfig(), TransmissionType.ITEM);

        itemInputHandler = InputHelper.getInputHandler(itemInputSlot, RecipeError.NOT_ENOUGH_INPUT);
        chemicalInputHandler = InputHelper.getInputHandler(chemicalInputTank, RecipeError.NOT_ENOUGH_INPUT);
        outputHandler = OutputHelper.getOutputHandler(outputSlot, RecipeError.NOT_ENOUGH_OUTPUT_SPACE);
        recipeContainers = new RecipeContainers(List.of(itemInputSlot, chemicalInputTank), outputSlot);
    }

    @Override
    protected boolean hasItemOutput() {
        return true;
    }

    @Override
    protected IContainerHolder<IChemicalTank> getInitialChemicalTanks(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IChemicalTank> builder = MekContainerHelper.forSideWithChemicalConfig(this);
        builder.addContainer(chemicalInputTank = BasicChemicalTank.input(MAX_CHEMICAL, this::containsRecipeB, recipeCacheListener));
        return builder.build();
    }

    @Override
    protected ISingleContainerHolder<IEnergyContainer> getInitialEnergyContainer(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        energyContainer = MSMachineEnergyContainer.create(this, recipeCacheUnpauseListener);
        return SingleConfigHolder.energy(energyContainer, this);
    }

    @Override
    public MachineEnergyContainer<TileEntityInfinityOreReprocessing> energyContainer() {
        return energyContainer;
    }

    @Override
    protected IContainerHolder<IInventorySlot> getInitialInventory(IContentsListener listener, IContentsListener recipeCacheListener,
          IContentsListener recipeCacheUnpauseListener) {
        MekContainerHelper<IInventorySlot> builder = MekContainerHelper.forSideWithItemConfig(this);
        builder.addContainer(itemInputSlot = InputInventorySlot.at((itemType, _) -> containsRecipeA(itemType), this::containsRecipeA,
              recipeCacheListener, 21, 17, Slot.Section.INPUT));
        builder.addContainer(outputSlot = OutputInventorySlot.at(recipeCacheUnpauseListener, 116, 36, Slot.Section.RESULT));
        outputSlot.setSlotOverlay(SlotOverlay.PLUS);
        outputSlot.tracksWarnings(slot -> slot.warning(WarningType.NO_SPACE_IN_OUTPUT, getWarningCheck(RecipeError.NOT_ENOUGH_OUTPUT_SPACE)));
        builder.addContainer(chemicalInputSlot = ChemicalInventorySlot.fill(chemicalInputTank, listener, 21, 56, Slot.Section.INPUT));
        builder.addContainer(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 144, 35));
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer(ServerLevel level) {
        boolean sendUpdatePacket = super.onUpdateServer(level);
        chemicalInputSlot.fillTankFromSlot(null);
        energySlot.fillContainerOrConvert(null);
        recipeCacheLookupMonitor.updateAndProcess(level);
        return sendUpdatePacket;
    }

    @Override
    public IMekanismRecipeTypeProvider<?, ?, ?, InfinityOreReprocessingRecipe, ItemChemical<InfinityOreReprocessingRecipe>> getRecipeType() {
        return MSRecipeType.INFINITY_ORE_REPROCESSING;
    }

    @Override
    public IRecipeViewerRecipeType<InfinityOreReprocessingRecipe> recipeViewerType() {
        return MSJEIRecipeType.INFINITY_ORE_REPROCESSING;
    }

    @Override
    public RecipeHolder<InfinityOreReprocessingRecipe> getRecipe(int cacheIndex) {
        return findFirstRecipe(itemInputHandler, chemicalInputHandler);
    }

    @Override
    public CachedRecipe<InfinityOreReprocessingRecipe> createNewCachedRecipe(InfinityOreReprocessingRecipe recipe, int cacheIndex, ContextMap recipeContext) {
        return setCommonSettings(new TwoInputCachedRecipe<>(recipe, recheckAllRecipeErrors, itemInputHandler, chemicalInputHandler, outputHandler));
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
