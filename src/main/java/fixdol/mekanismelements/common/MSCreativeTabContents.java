package fixdol.mekanismelements.common;

import fixdol.mekanismelements.common.registries.MSGases;
import java.util.List;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.registries.MekanismCreativeTabs;
import mekanism.common.registries.MekanismItems;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/** Adds ammonia filled jetpacks to Mekanism's own creative tab, next to the hydrogen ones. */
final class MSCreativeTabContents {

    private MSCreativeTabContents() {
    }

    static void addAmmoniaJetpacks(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().identifier().equals(MekanismCreativeTabs.MEKANISM.getId())) {
            event.getParameters().holders().get(MSGases.AMMONIA).ifPresent(ammonia -> {
                for (Holder<Item> jetpack : List.<Holder<Item>>of(MekanismItems.JETPACK, MekanismItems.ARMORED_JETPACK)) {
                    event.accept(ContainerType.CHEMICAL.getFilledVariant(jetpack, ammonia, null));
                }
            });
        }
    }
}
