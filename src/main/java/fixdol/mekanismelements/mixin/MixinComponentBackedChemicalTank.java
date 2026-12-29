package fixdol.mekanismelements.mixin;

import fixdol.mekanismelements.common.registries.MSGases;
import java.util.function.Predicate;
import mekanism.api.chemical.ChemicalResource;
import mekanism.common.component.containers.chemical.ComponentBackedChemicalTank;
import mekanism.common.item.gear.ItemJetpack;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = ComponentBackedChemicalTank.class, remap = false)
public abstract class MixinComponentBackedChemicalTank {

    @ModifyVariable(method = "<init>(Lnet/neoforged/neoforge/transfer/access/ItemAccess;ILjava/util/function/BiPredicate;Ljava/util/function/BiPredicate;Ljava/util/function/Predicate;Ljava/util/function/LongSupplier;Ljava/util/function/IntSupplier;Lmekanism/api/chemical/ChemicalAttributeValidator;)V",
          at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private static Predicate<ChemicalResource> mekanismelements$acceptAmmonia(Predicate<ChemicalResource> validator, ItemAccess attachedAccess) {
        if (attachedAccess.getResource().getItem() instanceof ItemJetpack) {
            return chemical -> validator.test(chemical) || chemical.is(MSGases.AMMONIA);
        }
        return validator;
    }
}
