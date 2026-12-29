package fixdol.mekanismelements.client;

import fixdol.mekanismelements.client.gui.machine.*;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSContainerTypes;
import fixdol.mekanismelements.common.registries.MSFluids;
import mekanism.client.ClientRegistrationUtil;
import mekanism.client.registration.MenuScreenDeferredRegister;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import mekanism.client.registration.MenuScreenDeferredRegister;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@Mod(value = MekanismElements.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = MekanismElements.MODID, value = Dist.CLIENT)
public class MSClientRegistration {

    private static final MenuScreenDeferredRegister SCREENS = new MenuScreenDeferredRegister(MekanismElements.MODID);

    static {
        SCREENS.register(MSContainerTypes.ADSORPTION_SEPARATOR, GuiAdsorptionSeparator::new);
        SCREENS.register(MSContainerTypes.AIR_COMPRESSOR, GuiAirCompressor::new);
        SCREENS.register(MSContainerTypes.CHEMICAL_DEMOLITION_MACHINE, GuiChemicalDemolitionMachine::new);
        SCREENS.register(MSContainerTypes.RADIATION_IRRADIATOR, GuiRadiationIrradiator::new);
        SCREENS.register(MSContainerTypes.INFINITY_ORE_REPROCESSING, GuiInfinityOreReprocessing::new);
        //SCREENS.register(MSContainerTypes.ADSORPTION_TYPE_SEAWATER_METAL_EXTRACTOR, GuiAdsorptionTypeSeawaterMetalExtractor::new);
        //SCREENS.register(MSContainerTypes.ORGANIC_LIQUID_EXTRACTOR, GuiOrganicLiquidExtractor::new);
        SCREENS.register(MSContainerTypes.SEAWATER_PUMP, GuiSeawaterPump::new);
    }

    public MSClientRegistration(IEventBus modEventBus) {
        SCREENS.register(modEventBus);
    }

    /// Our fluids are Mekanism fluid types, so their sprites and tint are registered through Mekanism's own helpers
    @SubscribeEvent
    public static void registerFluidModels(RegisterFluidModelsEvent event) {
        ClientRegistrationUtil.registerFluidModels(event, MSFluids.FLUIDS);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        ClientRegistrationUtil.registerFluidExtensions(event, MSFluids.FLUIDS);
    }
}
