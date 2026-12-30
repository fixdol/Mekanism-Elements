package fixdol.mekanismelements.common.tile;

import mekanism.api.RelativeSide;
import mekanism.common.attachments.component.AttachedSideConfig;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import org.jetbrains.annotations.Nullable;

public final class MSSideConfigHelper {

    private MSSideConfigHelper() {
    }

    /**
     * The side config stored on an item does not list sides set to none, and our machines set default sides in their constructor, so those defaults have to be cleared
     * before the stored config is applied, or sides the player disabled would be enabled again.
     */
    public static void clearStoredSides(TileComponentConfig config, @Nullable AttachedSideConfig stored) {
        if (stored != null) {
            for (TransmissionType type : stored.configInfo().keySet()) {
                ConfigInfo info = config.getConfig(type);
                if (info != null) {
                    for (RelativeSide side : RelativeSide.values()) {
                        info.setDataType(DataType.NONE, side);
                    }
                }
            }
        }
    }
}
