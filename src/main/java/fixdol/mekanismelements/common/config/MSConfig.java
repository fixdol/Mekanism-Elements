package fixdol.mekanismelements.common.config;

import com.mojang.logging.LogUtils;
import mekanism.common.config.IMekanismConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.loading.FMLPaths;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MSConfig {
    private MSConfig() {
    }

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String FOLDER = "MekanismElements";
    private static final String OLD_FOLDER = "Mekanism";

    public static final MSStorageConfig storageConfig = new MSStorageConfig();
    public static final MSUsageConfig usageConfig = new MSUsageConfig();
    public static final MSGeneralConfig generalConfig = new MSGeneralConfig();

    public static void registerConfigs(ModLoadingContext modLoadingContext) {
        ModContainer modContainer = modLoadingContext.getActiveContainer();
        register(modContainer, storageConfig);
        register(modContainer, usageConfig);
        register(modContainer, generalConfig);
    }

    private static void register(ModContainer modContainer, IMekanismConfig config) {
        String fileName = config.getFileName() + ".toml";
        moveOldFile(fileName);
        modContainer.registerConfig(config.getConfigType(), config.getConfigSpec(), FOLDER + "/" + fileName);
    }

    //Keeps the values of configs created by older versions in the Mekanism folder
    private static void moveOldFile(String fileName) {
        Path configDir = FMLPaths.CONFIGDIR.get();
        Path oldFile = configDir.resolve(OLD_FOLDER).resolve(fileName);
        Path newFile = configDir.resolve(FOLDER).resolve(fileName);
        try {
            Files.createDirectories(newFile.getParent());
            if (Files.exists(oldFile) && Files.notExists(newFile)) {
                Files.move(oldFile, newFile);
            }
        } catch (IOException e) {
            LOGGER.error("Could not move config file {} to {}", oldFile, newFile, e);
        }
    }
}
