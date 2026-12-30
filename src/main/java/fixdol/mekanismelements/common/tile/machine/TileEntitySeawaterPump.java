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
import fixdol.mekanismelements.common.content.SeawaterPumpLocations;
import fixdol.mekanismelements.common.registries.MSFluids;
import mekanism.api.IConfigurable;
import mekanism.api.fluid.IFluidTank;
import mekanism.api.upgrade.Upgrade;
import mekanism.api.upgrade.UpgradeIds;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.capabilities.fluid.BasicFluidTank;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.component.containers.type.IContainerType;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import mekanism.common.util.ResourceUtils;
import mekanism.common.util.UpgradeUtils;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.Nullable;

public class TileEntitySeawaterPump extends TileEntityConfigurableMachine implements IConfigurable {

    private static final int BASE_TICKS_REQUIRED = 19;
    private static final int MAX_FLUID = 10_000;
    public static final int SEAWATER_PER_OPERATION = 200;

    public IFluidTank fluidTank;
    public int ticksRequired = BASE_TICKS_REQUIRED;
    public int operatingTicks;
    private int speedUpgrades;
    @Nullable
    private BlockCapabilityCache<ResourceHandler<FluidResource>, @Nullable Direction> fluidHandlerAbove;

    private MachineEnergyContainer<TileEntitySeawaterPump> energyContainer;
    FluidInventorySlot inputSlot;
    OutputInventorySlot outputSlot;
    private EnergyInventorySlot energySlot;

    public TileEntitySeawaterPump(BlockPos pos, BlockState state) {
        super(MSBlocks.SEAWATER_PUMP, pos, state);
        getConfig().setupItemIOConfig(List.of(inputSlot), List.of(outputSlot), energySlot, true);

        ConfigInfo fluidConfig = getConfig().setupOutputConfig(TransmissionType.FLUID, fluidTank);
        fluidConfig.setDataType(DataType.OUTPUT, RelativeSide.TOP);
        fluidConfig.setDataType(DataType.OUTPUT, RelativeSide.RIGHT);
        fluidConfig.setDataType(DataType.OUTPUT, RelativeSide.FRONT);

        ConfigInfo energyConfig = getConfig().setupInputConfig(TransmissionType.ENERGY, energyContainer);
        for (RelativeSide side : RelativeSide.values()) {
            energyConfig.setDataType(DataType.INPUT, side);
        }

        ejectorComponent.setOutputData(getConfig(), TransmissionType.ITEM, TransmissionType.FLUID)
              .setCanEject(type -> canFunction());
    }

    @Override
    protected IContainerHolder<IFluidTank> getInitialFluidTanks(IContentsListener listener) {
        MekContainerHelper<IFluidTank> builder = MekContainerHelper.forSideWithFluidConfig(this);
        builder.addContainer(fluidTank = BasicFluidTank.output(MAX_FLUID, listener));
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
        builder.addContainer(inputSlot = FluidInventorySlot.drain(fluidTank, listener, 28, 20, Slot.Section.INPUT));
        builder.addContainer(outputSlot = OutputInventorySlot.at(listener, 28, 51, Slot.Section.RESULT));
        builder.addContainer(energySlot = EnergyInventorySlot.fillOrConvert(energyContainer, this::getLevel, listener, 143, 35));
        return builder.build();
    }

    @Override
    protected boolean onUpdateServer(ServerLevel level) {
        boolean sendUpdatePacket = super.onUpdateServer(level);
        if (!SeawaterPumpLocations.canPump(level, getBlockPos())) {
            return sendUpdatePacket;
        }
        FluidState below = level.getBlockState(getBlockPos().below()).getFluidState();
        if (!below.isSource() || below.getType() != Fluids.WATER) {
            return sendUpdatePacket;
        }
        energySlot.fillContainerOrConvert(null);
        inputSlot.drainTankIntoSlot(outputSlot, null);

        FluidResource seawater = FluidResource.of(MSFluids.SEAWATER.get());
        if (canFunction() && SEAWATER_PER_OPERATION <= fluidTank.getNeededAsInt(seawater)) {
            int energyPerTick = energyContainer.getEnergyPerTick();
            try (Transaction transaction = Transaction.openRoot()) {
                if (energyContainer.extract(energyPerTick, transaction, AutomationType.INTERNAL) == energyPerTick) {
                    operatingTicks++;
                    //Energy is only committed on the tick that produces seawater
                    if (operatingTicks >= ticksRequired) {
                        operatingTicks = 0;
                        fluidTank.insert(seawater, SEAWATER_PER_OPERATION, transaction, AutomationType.INTERNAL);
                        transaction.commit();
                    }
                }
            }
        }
        if (!fluidTank.isEmpty()) {
            if (fluidHandlerAbove == null) {
                fluidHandlerAbove = Capabilities.FLUID.createCache(level, worldPosition.above(), Direction.DOWN);
            }
            ResourceUtils.emit(fluidHandlerAbove.getCapability(), fluidTank, 256 * (1 + speedUpgrades), null);
        }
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
    public InteractionResult onSneakRightClick(Level level, Player player) {
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult onRightClick(Level level, Player player) {
        return InteractionResult.PASS;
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
        return ContainerType.FLUID.getRedstoneSignalFromContainer(fluidTank);
    }

    @Override
    protected boolean makesComparatorDirty(IContainerType<?, ?> type) {
        return type == ContainerType.FLUID;
    }

    public MachineEnergyContainer<TileEntitySeawaterPump> energyContainer() {
        return energyContainer;
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter input) {
        MSSideConfigHelper.clearStoredSides(getConfig(), input.get(MekanismDataComponents.SIDE_CONFIG));
        super.applyImplicitComponents(input);
    }
}
