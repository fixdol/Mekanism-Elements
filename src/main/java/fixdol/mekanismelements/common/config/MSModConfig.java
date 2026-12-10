package fixdol.mekanismelements.common.config;

import mekanism.common.config.IMekanismConfig;
import mekanism.common.config.MekanismModConfig;
import net.minecraftforge.fml.ModContainer;

/**
 * Mekanism's mod config, saved in our own folder instead of the Mekanism one.
 */
class MSModConfig extends MekanismModConfig {

    static final String FOLDER = "MekanismElements";

    MSModConfig(ModContainer container, IMekanismConfig config) {
        super(container, config);
    }

    //Also called by the super constructor, so it cannot depend on fields of this class
    @Override
    public String getFileName() {
        return super.getFileName().replaceFirst("^Mekanism/", FOLDER + "/");
    }
}
