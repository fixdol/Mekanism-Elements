package fixdol.mekanismelements.common.registries;

import mekanism.common.lib.transmitter.TransmissionType;
import fixdol.mekanismelements.common.MSLang;
import fixdol.mekanismelements.common.config.MSConfig;
import fixdol.mekanismelements.common.content.blocktype.MSBlockShapes;
import fixdol.mekanismelements.common.content.blocktype.MSMachine;
import fixdol.mekanismelements.common.tile.machine.*;
import mekanism.common.block.attribute.AttributeUpgradeSupport;
import mekanism.common.block.attribute.Attributes;



public class MSBlockTypes {
    public static final MSMachine<TileEntityAdsorptionSeparator> ADSORPTION_SEPARATOR = MSMachine.MSMachineBuilder
            .createMSMachine(() -> MSTileEntityTypes.ADSORPTION_SEPARATOR, MSLang.DESCRIPTION_ADSORPTION_SEPARATOR)
            .withGui(() -> MSContainerTypes.ADSORPTION_SEPARATOR)
            .withSound(MSSounds.AIR_COMPRESSOR)
            .withEnergyUsage(MSConfig.usageConfig.adsorptionSeparator)
            .withEnergyStorage(MSConfig.storageConfig.adsorptionSeparator)
            .withCustomShape(MSBlockShapes.ADSORPTION_SEPARATOR)
            .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
            .withComputerSupport("adsorptionSeparator")
            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
            .replace(Attributes.ACTIVE_LIGHT)
            .build();
    public static final MSMachine<TileEntityAirCompressor> AIR_COMPRESSOR = MSMachine.MSMachineBuilder
            .createMSMachine(() -> MSTileEntityTypes.AIR_COMPRESSOR, MSLang.DESCRIPTION_AIR_COMPRESSOR)
            .withGui(() -> MSContainerTypes.AIR_COMPRESSOR)
            .withSound(MSSounds.AIR_COMPRESSOR)
            .withEnergyUsage(MSConfig.usageConfig.airCompressor)
            .withEnergyStorage(MSConfig.storageConfig.airCompressor)
            .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
            .withComputerSupport("airCompressor")
            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
            .replace(Attributes.ACTIVE_LIGHT)
            .build();
    public static final MSMachine<TileEntityChemicalDemolitionMachine> CHEMICAL_DEMOLITION_MACHINE = MSMachine.MSMachineBuilder
    .createMSMachine(() -> MSTileEntityTypes.CHEMICAL_DEMOLITION_MACHINE, MSLang.DESCRIPTION_ADSORPTION_SEPARATOR)
    .withGui(() -> MSContainerTypes.CHEMICAL_DEMOLITION_MACHINE)
    .withEnergyUsage(MSConfig.usageConfig.adsorptionSeparator)
            .withEnergyStorage(MSConfig.storageConfig.adsorptionSeparator)
    .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
    .withComputerSupport("chemicalDemolitionMachine")
    .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
     .replace(Attributes.ACTIVE_LIGHT)
     .build();
    public static final MSMachine<TileEntityRadiationIrradiator> RADIATION_IRRADIATOR = MSMachine.MSMachineBuilder
            .createMSMachine(() -> MSTileEntityTypes.RADIATION_IRRADIATOR, MSLang.DESCRIPTION_RADIATION_IRRADIATOR)
            .withGui(() -> MSContainerTypes.RADIATION_IRRADIATOR)
            .withSound(MSSounds.AIR_COMPRESSOR) 
            .withEnergyUsage(MSConfig.usageConfig.radiationIrradiator)
            .withEnergyStorage(MSConfig.storageConfig.radiationIrradiator)
            .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
            .withComputerSupport("radiationIrradiator")
            .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
            .replace(Attributes.ACTIVE_FULL_LIGHT)
            .build();
    // public static final MSMachine<TileEntityOrganicLiquidExtractor> ORGANIC_LIQUID_EXTRACTOR = MSMachine.MSMachineBuilder
            //.createMSMachine(() -> MSTileEntityTypes.ORGANIC_LIQUID_EXTRACTOR, MSLang.DESCRIPTION_ORGANIC_LIQUID_EXTRACTOR)
            //.withGui(() -> MSContainerTypes.ORGANIC_LIQUID_EXTRACTOR)
            //.withEnergyUsage(MSConfig.usageConfig.organicLiquidExtractor)
            //.withEnergyStorage(MSConfig.storageConfig.organicLiquidExtractor)
            //.withSupportedUpgrades(EnumSet.of(Upgrade.SPEED, Upgrade.ENERGY))
            //.withComputerSupport("organicLiquidExtractor")
            //.replace(Attributes.ACTIVE)
            //.build();
    public static final MSMachine<TileEntitySeawaterPump> SEAWATER_PUMP = MSMachine.MSMachineBuilder
            .createMSMachine(() -> MSTileEntityTypes.SEAWATER_PUMP, MSLang.DESCRIPTION_SEAWATER_PUMP)
            .withGui(() -> MSContainerTypes.SEAWATER_PUMP)
            .withSound(MSSounds.AIR_COMPRESSOR)
            .withEnergyUsage(MSConfig.usageConfig.seawaterPump)
            .withEnergyStorage(MSConfig.storageConfig.seawaterPump)
            .with(AttributeUpgradeSupport.SIMPLE_MACHINE_UPGRADES)
            .withComputerSupport("seawaterPump")
            .withSideConfig(TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.ENERGY)
            .replace(Attributes.ACTIVE)
            .build();
    public static final MSMachine<TileEntityInfinityOreReprocessing> INFINITY_ORE_REPROCESSING = MSMachine.MSMachineBuilder
        .createMSMachine(() -> MSTileEntityTypes.INFINITY_ORE_REPROCESSING, MSLang.DESCRIPTION_INFINITY_ORE_REPROCESSING)
        .withGui(() -> MSContainerTypes.INFINITY_ORE_REPROCESSING)
        .withSound(MSSounds.AIR_COMPRESSOR)
        .withEnergyUsage(MSConfig.usageConfig.infinityOreReprocessing)
            .withEnergyStorage(MSConfig.storageConfig.infinityOreReprocessing)
        .with(AttributeUpgradeSupport.DEFAULT_MACHINE_UPGRADES)
        .withComputerSupport("infinityOreReprocessing")
        .withSideConfig(TransmissionType.ITEM, TransmissionType.CHEMICAL, TransmissionType.ENERGY)
        .replace(Attributes.ACTIVE_LIGHT)
        .build();

    private MSBlockTypes(){
    }
}