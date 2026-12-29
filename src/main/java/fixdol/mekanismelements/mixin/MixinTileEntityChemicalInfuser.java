package fixdol.mekanismelements.mixin;

import java.util.function.BiPredicate;
import java.util.function.Predicate;
import mekanism.api.AutomationType;
import mekanism.api.IContentsListener;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalAttributeValidator;
import mekanism.api.chemical.ChemicalResource;
import mekanism.api.chemical.IChemicalTank;
import mekanism.api.functions.ConstantPredicates;
import mekanism.common.tile.machine.TileEntityChemicalInfuser;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = TileEntityChemicalInfuser.class, remap = false)
public abstract class MixinTileEntityChemicalInfuser {

    // Radioactive chemicals (spent nuclear waste) are rejected by the default input tanks
    @Redirect(method = "getInitialChemicalTanks", at = @At(value = "INVOKE",
          target = "Lmekanism/api/chemical/BasicChemicalTank;input(JLjava/util/function/BiPredicate;Ljava/util/function/Predicate;Lmekanism/api/IContentsListener;)Lmekanism/api/chemical/IChemicalTank;"))
    private IChemicalTank mekanismelements$radioactiveInput(long capacity, BiPredicate<ChemicalResource, AutomationType> canInsert, Predicate<ChemicalResource> validator,
          IContentsListener listener) {
        return BasicChemicalTank.create(capacity, ConstantPredicates.notExternal(), canInsert, validator, ChemicalAttributeValidator.ALWAYS_ALLOW, listener);
    }
}
