package fixdol.mekanismelements.common.datagen;

import fixdol.mekanismelements.common.datagen.providers.MSBlockLootTables;
import fixdol.mekanismelements.common.datagen.providers.ModAdvancementProvider;
import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.MekanismRegistries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.datagen.providers.LanguageGenerator;
import fixdol.mekanismelements.common.datagen.providers.ModDataMapProvider;
import fixdol.mekanismelements.common.datagen.providers.ModRecipeProvider;
import fixdol.mekanismelements.common.datagen.providers.ChemLibRecipeProvider;
import fixdol.mekanismelements.common.datagen.providers.MSBlockStateProvider;
import fixdol.mekanismelements.common.datagen.providers.MSFluidTagsProvider;
import fixdol.mekanismelements.common.datagen.providers.MSItemTagsProvider;
import fixdol.mekanismelements.common.datagen.providers.MSBlockTagsProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;


@EventBusSubscriber(modid = MekanismElements.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(MekanismRegistries.Keys.CHEMICAL, MSGases::bootstrap)
              .lootTable(new LootTableProvider.SubProviderEntry(MSBlockLootTables::new, LootContextParamSets.BLOCK))
              .advancement(ModAdvancementProvider::new)
              .recipe(ModRecipeProvider::new);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(output -> new MSBlockTagsProvider(output, event.registries()));
        event.addProvider(output -> new MSItemTagsProvider(output, event.registries()));
        event.addProvider(output -> new MSFluidTagsProvider(output, event.registries()));
        event.addProvider(ChemLibRecipeProvider::new);
        event.addProvider(output -> new ModDataMapProvider(output, event.registries()));

        // Models and blockstates
        event.addProvider(MSBlockStateProvider::new);

        // Language Generation
        event.addProvider(LanguageGenerator::new);
        event.addProvider(output -> new LanguageGenerator.ESES(output));
        event.addProvider(output -> new LanguageGenerator.ESES(output, "es_ar"));
        event.addProvider(output -> new LanguageGenerator.ESES(output, "es_mx"));
        event.addProvider(LanguageGenerator.JAJP::new);
        event.addProvider(LanguageGenerator.ZHCN::new);
        event.addProvider(LanguageGenerator.RURU::new);
        event.addProvider(LanguageGenerator.RPR::new);
    }
}
