package fixdol.mekanismelements.common.capabilities;

import mekanism.api.IContentsListener;
import mekanism.common.block.attribute.Attribute;
import mekanism.common.block.attribute.AttributeEnergyStorage;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.tile.base.TileEntityMekanism;
import org.jspecify.annotations.Nullable;

/**
 * Official Mekanism derives the machine buffer from the usage alone, this keeps our storage config as the minimum buffer.
 */
public class MSMachineEnergyContainer<TILE extends TileEntityMekanism> extends MachineEnergyContainer<TILE> {

    public static <TILE extends TileEntityMekanism> MSMachineEnergyContainer<TILE> create(TILE tile, @Nullable IContentsListener listener) {
        return new MSMachineEnergyContainer<>(tile, listener);
    }

    private MSMachineEnergyContainer(TILE tile, @Nullable IContentsListener listener) {
        super(tile, listener);
    }

    @Override
    protected long calculateBufferMultiplier() {
        long multiplier = super.calculateBufferMultiplier();
        AttributeEnergyStorage storage = Attribute.get(tile.getBlockHolder(), AttributeEnergyStorage.class);
        if (storage == null) {
            return multiplier;
        }
        return Math.max(multiplier, storage.getAsLong() / Math.max(1, attributeEnergy.getUsage()));
    }
}
