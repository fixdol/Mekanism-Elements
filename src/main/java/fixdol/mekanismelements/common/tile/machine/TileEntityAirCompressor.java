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
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalResource;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.upgrade.Upgrade;
import mekanism.api.upgrade.UpgradeIds;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.component.containers.type.IContainerType;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import mekanism.common.util.ResourceUtils;
import mekanism.common.util.UpgradeUtils;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.Nullable;

public class TileEntityAirCompressor extends TileEntityConfigurableMachine {

    private static final int BASE_TICKS_REQUIRED = 19;
    private static final int MAX_CHEMICAL = 10_000;
    public static final int AIR_PER_OPERATION = 200;

    public IChemicalTank chemicalTank;
    public int ticksRequired = BASE_TICKS_REQUIRED;
    public int operatingTicks;
    private int speedUpgrades;
    @Nullable
    private BlockCapabilityCache<ResourceHandler<ChemicalResource>, @Nullable Direction> chemicalHandlerAbove;

    private MachineEnergyContainer<TileEntityAirCompressor> energyContainer;
    ChemicalInventorySlot inputSlot;
    ChemicalInventorySlot outputSlot;
    private EnergyInventorySlot energySlot;

    public TileEntityAirCompressor(BlockPos pos, BlockState state) {
        super(MSBlocks.AIR_COMPRESSOR, pos, state);
        getConfig().setupItemIOConfig(List.of(inputSlot), List.of(outputSlot), energySlot, true);

        ConfigInfo chemicalConfig = getConfig().setupOutputConfig(TransmissionType.CHEMICAL, chemicalTank);
        chemicalConfig.setDataType(DataType.OUTPUT, RelativeSide.TOP);
        chemicalConfig.setDataType(DataType.OUTPUT, RelativeSide.RIGHT);
        chemicalConfig.setDataType(DataType.OUTPUT, RelativeSide.FRONT);

        ConfigInfo energyConfig = getConfig().setupInputConfig(TransmissionType.ENERGY, energyContainer);
        for (RelativeSide side : RelativeSide.values()) {
            energyConfig.setDataType(DataType.INPUT, side);
        }

        ejectorComponent.setOutputData(getConfig(), TransmissionType.ITEM, TransmissionType.CHEMICAL)
              .setCanEject(type -> canFunction());
    }

    @Override
    public IContainerHolder<IChemicalTank> getInitialChemicalTanks(IContentsListener listener) {
        MekContainerHelper<IChemicalTank> builder = MekContainerHelper.forSideWithChemicalConfig(this);
        builder.addContainer(chemicalTank = BasicChemicalTank.output(MAX_CHEMICAL, listener));
        return builder.build();
    }

    @Override
    protected ISingleContainerHolder<IEnergyContainer> getInitialEnergyContainer(IContentsListener listener) {
        energyContainer = MSMachineEnergyContainer.create(this, listener);
        return SingleConfigHolder.energy(energyContainer, this);
    }

    @Override
    protected IContainerHolder<IInventorySlot> getInitialInventory(IContentsListener listener) {
        MekContainerHelper<IInventorySlot> builder = MekContainerHelper.forSideWithItemConfig(this);
        builder.addContainer(inputSlot = ChemicalInventorySlot.drain(chemicalTank, listener, 28, 20, Slot.Section.INPUT));
        builder.addContainer(outputSlot = ChemicalInventorySlot.drain(chemicalTank, listener, 28, 51, Slot.Section.RESULT));
        builder.addContainer(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 143, 35));
        outputSlot.setSlotType(ContainerSlotType.OUTPUT);
        inputSlot.setSlotOverlay(SlotOverlay.MINUS);
        outputSlot.setSlotOverlay(SlotOverlay.PLUS);
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer(ServerLevel level) {
        boolean sendUpdatePacket = super.onUpdateServer(level);
        energySlot.fillContainerOrConvert(null);
        outputSlot.drainTankIntoSlot(null);

        Direction frontDirection = RelativeSide.FRONT.getDirection(getDirection());
        boolean isBlocked = !level.isEmptyBlock(getBlockPos().relative(frontDirection));
        ChemicalResource air = ChemicalResource.of(level.registryAccess().holderOrThrow(MSGases.COMPRESSED_AIR));

        if (!isBlocked && canFunction() && AIR_PER_OPERATION <= chemicalTank.getNeededAsInt(air)) {
            int energyPerTick = energyContainer.getEnergyPerTick();
            try (Transaction transaction = Transaction.openRoot()) {
                if (energyContainer.extract(energyPerTick, transaction, AutomationType.INTERNAL) == energyPerTick) {
                    operatingTicks++;
                    if (operatingTicks >= ticksRequired) {
                        operatingTicks = 0;
                        chemicalTank.insert(air, AIR_PER_OPERATION, transaction, AutomationType.INTERNAL);
                    }
                    transaction.commit();
                } else {
                    operatingTicks = 0;
                }
            }
        } else {
            operatingTicks = 0;
        }

        if (!chemicalTank.isEmpty()) {
            if (chemicalHandlerAbove == null) {
                chemicalHandlerAbove = Capabilities.CHEMICAL.createCache(level, worldPosition.above(), Direction.DOWN);
            }
            ResourceUtils.emit(chemicalHandlerAbove.getCapability(), chemicalTank, 256 * (1 + speedUpgrades), null);
        }

        setActive(!isBlocked && canFunction() && AIR_PER_OPERATION <= chemicalTank.getNeededAsInt(air)
                  && energyContainer.getAmountAsInt() >= energyContainer.getEnergyPerTick());
        return sendUpdatePacket;
    }

    @Override
    public void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("progress", operatingTicks);
    }

    @Override
    public void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        operatingTicks = input.getIntOr("progress", 0);
    }

    @Override
    public void recalculateUpgrades(HolderGetter<Upgrade> upgrades, Holder<Upgrade> upgrade, int totalInstalled) {
        if (upgrade.is(UpgradeIds.SPEED)) {
            ticksRequired = UpgradeUtils.getTicks(BASE_TICKS_REQUIRED, upgrade, totalInstalled);
            speedUpgrades = totalInstalled;
        }
        super.recalculateUpgrades(upgrades, upgrade, totalInstalled);
    }

    @Override
    public int getRedstoneLevel() {
        return ContainerType.CHEMICAL.getRedstoneSignalFromContainer(chemicalTank);
    }

    @Override
    protected boolean makesComparatorDirty(IContainerType<?, ?> type) {
        return type == ContainerType.CHEMICAL;
    }

    public MachineEnergyContainer<TileEntityAirCompressor> energyContainer() {
        return energyContainer;
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter input) {
        MSSideConfigHelper.clearStoredSides(getConfig(), input.get(MekanismDataComponents.SIDE_CONFIG));
        super.applyImplicitComponents(input);
    }
}
