package fixdol.mekanismelements.common.datagen.providers;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSFluids;
import mekanism.common.registration.impl.FluidRegistryObject;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;


import java.util.concurrent.CompletableFuture;

public class MSFluidTagsProvider extends FluidTagsProvider {

    public MSFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MekanismElements.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        common("ammonia", MSFluids.AMMONIA);
        common("ammonium_nitrate", MSFluids.AMMONIUM_NITRATE);
        common("beryllium", MSFluids.BERYLLIUM);
        common("bromine", MSFluids.BROMINE);
        common("compressed_air", MSFluids.COMPRESSED_AIR);
        common("helium", MSFluids.HELIUM);
        common("iodine", MSFluids.IODINE);
        common("nitric_acid", MSFluids.NITRIC_ACID);
        common("nitric_oxide", MSFluids.NITRIC_OXIDE);
        common("nitrogen", MSFluids.NITROGEN);
        common("nitrogen_dioxide", MSFluids.NITROGEN_DIOXIDE);
        common("potassium_chloride", MSFluids.POTASSIUM_CHLORIDE);
        common("potassium_hydroxide", MSFluids.POTASSIUM_HYDROXIDE);
        common("potassium_iodide", MSFluids.POTASSIUM_IODIDE);
        common("strontium", MSFluids.STRONTIUM);
        common("water", MSFluids.SEAWATER);
        common("yttrium", MSFluids.YTTRIUM);

        tag(fluidTag("create", "no_infinite_draining")).add(
              key(MSFluids.AMMONIA.get()),
              key(MSFluids.AMMONIUM_NITRATE.get()),
              key(MSFluids.BROMINE.get()),
              key(MSFluids.BERYLLIUM.get()),
              key(MSFluids.COMPRESSED_AIR.get()),
              key(MSFluids.SEAWATER.get()),
              key(MSFluids.IODINE.get()),
              key(MSFluids.POTASSIUM_HYDROXIDE.get()),
              key(MSFluids.POTASSIUM_IODIDE.get()),
              key(MSFluids.POTASSIUM_CHLORIDE.get()),
              key(MSFluids.NITROGEN.get()),
              key(MSFluids.NITRIC_OXIDE.get()),
              key(MSFluids.NITROGEN_DIOXIDE.get()),
              key(MSFluids.NITRIC_ACID.get()),
              key(MSFluids.XENON.get()),
              key(MSFluids.HELIUM.get()),
              key(MSFluids.SUPERHEATED_HELIUM.get()),
              key(MSFluids.STRONTIUM.get()),
              key(MSFluids.YTTRIUM.get())
        );
    }

    private void common(String path, FluidRegistryObject<?, ?, ?, ?, ?> fluid) {
        tag(fluidTag("c", path)).add(key(fluid.get()), key(fluid.getFlowingFluid().get()));
    }

    private static ResourceKey<Fluid> key(Fluid fluid) {
        return fluid.builtInRegistryHolder().key();
    }

    private static TagKey<Fluid> fluidTag(String namespace, String path) {
        return TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath(namespace, path));
    }
}
