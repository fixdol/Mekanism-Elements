package fixdol.mekanismelements.common.registries;

import fixdol.mekanismelements.common.MSLang;
import fixdol.mekanismelements.common.MekanismElements;
import mekanism.api.MekanismRegistries;
import mekanism.api.chemical.ChemicalIds;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.api.MekanismAPITags;
import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.CreativeTabDeferredRegister;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismCreativeTabs;
import mekanism.generators.common.MekanismGenerators;
import net.minecraft.world.item.CreativeModeTab;

public class MSCreativeTab {
    public static final CreativeTabDeferredRegister CREATIVE_TABS = new CreativeTabDeferredRegister(MekanismElements.MODID);

    public static final MekanismDeferredHolder<CreativeModeTab, CreativeModeTab> MEKANISM_SCIENCE = CREATIVE_TABS.registerMain(MSLang.MEKANISM_SCIENCE, MSItems.NEUTRON_SOURCE_PELLET, builder ->
              builder.withTabsBefore(MekanismCreativeTabs.MEKANISM.getId())
                      .displayItems((displayParameters, output) -> {
                          CreativeTabDeferredRegister.addToDisplay(MSItems.ITEMS, displayParameters, output);
                          CreativeTabDeferredRegister.addToDisplay(MSBlocks.BLOCKS, displayParameters, output);
                          CreativeTabDeferredRegister.addToDisplay(MSFluids.FLUIDS, displayParameters, output);
                          CreativeTabDeferredRegister.addToDisplay(MSItems.BUILDING_ITEMS, displayParameters, output);
                          CreativeTabDeferredRegister.addToDisplay(MSBlocks.BUILDING_BLOCKS, displayParameters, output);
                          // Add filled chemical tanks for our chemicals
                          displayParameters.holders().lookupOrThrow(MekanismRegistries.Keys.CHEMICAL)
                                  .listElements()
                                  .filter(holder -> {
                                      String namespace = holder.key().identifier().getNamespace();
                                      return namespace.equals(MekanismElements.MODID) && 
                                             !holder.is(MekanismAPITags.Chemicals.HIDDEN_FROM_RECIPE_VIEWERS) && 
                                             !holder.is(ChemicalIds.EMPTY);
                                  })
                                  .forEach(holder -> output.accept(ContainerType.CHEMICAL.getFilledVariant(MekanismBlocks.CREATIVE_CHEMICAL_TANK.getItemHolder(), holder, null)));
                      })
    );
}

