package fixdol.mekanismelements.common.datagen.providers;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.registries.MSBlocks;
import fixdol.mekanismelements.common.registries.MSItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.resources.Identifier;

public class ModAdvancementProvider extends AdvancementSubProvider {

    public ModAdvancementProvider(BootstrapContext<Advancement> output) {
        super(output);
    }

    @Override
    public void generate() {

        // neutron_source.json -> parent: mekanism:plutonium
        AdvancementHolder neutronSource = Advancement.Builder.advancement()
                .parent(Identifier.fromNamespaceAndPath("mekanism", "plutonium"))
                .display(
                        MSItems.NEUTRON_SOURCE_PELLET.asItem(),
                        Component.translatable("advancements.mekanismelements.neutron_source.title"),
                        Component.translatable("advancements.mekanismelements.neutron_source.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("pellet_neutron_source", InventoryChangeTrigger.TriggerInstance.hasItems(MSItems.NEUTRON_SOURCE_PELLET.get()))
                .save(output, Identifier.fromNamespaceAndPath(MekanismElements.MODID, "neutron_source").toString());

        // californium.json -> parent: mekanism:plutonium
        /*
        AdvancementHolder californium = Advancement.Builder.advancement()
                .parent(Identifier.fromNamespaceAndPath("mekanism", "plutonium"))
                .display(
                        MSItems.REFINED_CALIFORNIUM_INGOT.asItem(),
                        Component.translatable("advancements.mekanismelements.californium.title"),
                        Component.translatable("advancements.mekanismelements.californium.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("pellet_neutron_source", InventoryChangeTrigger.TriggerInstance.hasItems(MSItems.REFINED_CALIFORNIUM_INGOT.get()))
                .save(output, Identifier.fromNamespaceAndPath(MekanismElements.MODID, "californium").toString());
        */

        // radiation_irradiator.json -> parent: mekanismelements:neutron_source
        Advancement.Builder.advancement()
                .parent(neutronSource)
                .display(
                        MSBlocks.RADIATION_IRRADIATOR.asItem(),
                        Component.translatable("advancements.mekanismelements.radiation_irradiator.title"),
                        Component.translatable("advancements.mekanismelements.radiation_irradiator.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("pellet_neutron_source", InventoryChangeTrigger.TriggerInstance.hasItems(MSBlocks.RADIATION_IRRADIATOR.get()))
                .save(output, Identifier.fromNamespaceAndPath(MekanismElements.MODID, "radiation_irradiator").toString());

        // seawater_pump.json -> parent: mekanism:pump
        Advancement.Builder.advancement()
                .parent(Identifier.fromNamespaceAndPath("mekanism", "pump"))
                .display(
                        MSBlocks.SEAWATER_PUMP.asItem(),
                        Component.translatable("advancements.mekanismelements.seawater_pump.title"),
                        Component.translatable("advancements.mekanismelements.seawater_pump.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("electric_pump", InventoryChangeTrigger.TriggerInstance.hasItems(MSBlocks.SEAWATER_PUMP.get()))
                .save(output, Identifier.fromNamespaceAndPath(MekanismElements.MODID, "seawater_pump").toString());
    }
}