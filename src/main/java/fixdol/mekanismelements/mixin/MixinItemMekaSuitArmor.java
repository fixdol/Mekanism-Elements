package fixdol.mekanismelements.mixin;

import fixdol.mekanismelements.common.registries.MSGases;
import java.util.List;
import mekanism.api.chemical.ChemicalIds;
import mekanism.api.chemical.ChemicalResource;
import mekanism.api.gear.IModule;
import mekanism.api.gear.IModuleHelper;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.capabilities.GenericTankSpec;
import mekanism.common.config.MekanismConfig;
import mekanism.common.content.gear.IModuleContainerItem;
import mekanism.common.content.gear.mekasuit.ModuleJetpackUnit;
import mekanism.common.item.gear.ItemMekaSuitArmor;
import mekanism.common.registries.MekanismModules;
import mekanism.common.util.ChemicalUtils;
import mekanism.common.util.ResourceUtils;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.TypedInstance;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemMekaSuitArmor.class, remap = false)
public abstract class MixinItemMekaSuitArmor {

    @Shadow
    @Final
    private List<GenericTankSpec<ChemicalResource>> chemicalTankSpecs;

    // The chestplate jetpack tank accepts ammonia as well as hydrogen
    @Inject(method = "<init>", at = @At("RETURN"))
    private void mekanismelements$addAmmoniaTank(ArmorType armorType, Item.Properties properties, CallbackInfo ci) {
        if (armorType == ArmorType.CHESTPLATE) {
            IModuleContainerItem self = (IModuleContainerItem) (Object) this;
            chemicalTankSpecs.clear();
            chemicalTankSpecs.add(GenericTankSpec.createFillOnly(MekanismConfig.gear.mekaSuitJetpackTransferRate, (ItemAccess itemAccess) -> {
                ItemResource itemType = itemAccess.getResource();
                if (itemType.isEmpty()) {
                    return 0L;
                }
                IModule<ModuleJetpackUnit> module = IModuleHelper.INSTANCE.getModule(itemType, MekanismModules.JETPACK_UNIT);
                return module == null ? 0L : MekanismConfig.gear.mekaSuitJetpackMaxStorage.get() * module.getInstalledCount();
            }, chemical -> chemical.is(ChemicalIds.HYDROGEN) || chemical.is(MSGases.AMMONIA), itemType -> self.hasModule(itemType, MekanismModules.JETPACK_UNIT)));
        }
    }

    @Inject(method = "canUseJetpack", at = @At("HEAD"), cancellable = true)
    private void mekanismelements$canUseAmmonia(ItemAccess itemAccess, CallbackInfoReturnable<Boolean> cir) {
        IModuleContainerItem self = (IModuleContainerItem) (Object) this;
        if (self.isModuleEnabled(itemAccess.getResource(), MekanismModules.JETPACK_UNIT) && ChemicalUtils.hasChemicalOfType(itemAccess, MSGases.AMMONIA)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "useJetpackFuel", at = @At("HEAD"), cancellable = true)
    private <ITEM extends TypedInstance<Item> & DataComponentGetter> void mekanismelements$useAmmonia(RegistryAccess registryAccess, ItemAccess itemAccess, ITEM primaryInstance,
          TransactionContext transaction, CallbackInfoReturnable<Double> cir) {
        IModuleContainerItem self = (IModuleContainerItem) (Object) this;
        IModule<ModuleJetpackUnit> module = self.getEnabledModule(primaryInstance, MekanismModules.JETPACK_UNIT);
        if (module != null && ChemicalUtils.hasChemicalOfType(itemAccess, MSGases.AMMONIA)) {
            ResourceHandler<ChemicalResource> handler = Capabilities.CHEMICAL.getCapability(itemAccess);
            if (handler != null) {
                // Same as hydrogen: scale the thrust down when there is not enough chemical left
                float thrustMultiplier = Math.min(module.getCustomInstance().getThrustMultiplier(), ResourceUtils.getContainedResource(handler, MSGases.AMMONIA));
                if (Math.random() < 0.2) {
                    handler.extract(ChemicalUtils.getResource(registryAccess, MSGases.AMMONIA), Mth.ceil(thrustMultiplier), transaction);
                }
                cir.setReturnValue(0.15 * 1.5 * thrustMultiplier);
            }
        }
    }
}
