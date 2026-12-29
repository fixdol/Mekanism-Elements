package fixdol.mekanismelements.mixin;

import fixdol.mekanismelements.common.registries.MSGases;
import mekanism.api.chemical.ChemicalResource;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.item.gear.ItemJetpack;
import mekanism.common.util.ChemicalUtils;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.TypedInstance;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemJetpack.class, remap = false)
public abstract class MixinItemJetpack {

    @Inject(method = "canUseJetpack", at = @At("HEAD"), cancellable = true)
    private void mekanismelements$canUseAmmonia(ItemAccess itemAccess, CallbackInfoReturnable<Boolean> cir) {
        if (ChemicalUtils.hasChemicalOfType(itemAccess, MSGases.AMMONIA)) {
            cir.setReturnValue(true);
        }
    }

    // Ammonia burns with 1.5x the thrust of hydrogen and only uses fuel on 20% of the ticks
    @Inject(method = "useJetpackFuel", at = @At("HEAD"), cancellable = true)
    private <ITEM extends TypedInstance<Item> & DataComponentGetter> void mekanismelements$useAmmonia(RegistryAccess registryAccess, ItemAccess itemAccess, ITEM primaryInstance,
          TransactionContext transaction, CallbackInfoReturnable<Double> cir) {
        if (ChemicalUtils.hasChemicalOfType(itemAccess, MSGases.AMMONIA)) {
            ResourceHandler<ChemicalResource> handler = Capabilities.CHEMICAL.getCapability(itemAccess);
            if (handler != null && Math.random() < 0.2) {
                handler.extract(ChemicalUtils.getResource(registryAccess, MSGases.AMMONIA), 1, transaction);
            }
            cir.setReturnValue(0.15 * 1.5);
        }
    }
}
