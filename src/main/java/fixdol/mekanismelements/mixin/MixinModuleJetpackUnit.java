package fixdol.mekanismelements.mixin;

import fixdol.mekanismelements.common.registries.MSGases;
import java.util.function.Consumer;
import mekanism.api.chemical.ChemicalResource;
import mekanism.api.gear.IClientModuleHelper;
import mekanism.api.gear.IHUDElement;
import mekanism.api.gear.IModule;
import mekanism.api.gear.IModuleContainer;
import mekanism.api.math.MathUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.content.gear.mekasuit.ModuleJetpackUnit;
import mekanism.common.util.ItemAccessUtils;
import mekanism.common.util.ResourceUtils;
import net.minecraft.core.TypedInstance;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.transfer.ResourceHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ModuleJetpackUnit.class, remap = false)
public abstract class MixinModuleJetpackUnit {

    @Inject(method = "addHUDElements", at = @At("HEAD"), cancellable = true)
    private <ITEM extends TypedInstance<Item> & DataComponentGetter> void mekanismelements$ammoniaHud(IModule<ModuleJetpackUnit> module, IModuleContainer moduleContainer,
          ITEM instance, Player player, Consumer<IHUDElement> hudElementAdder, CallbackInfo ci) {
        if (module.isEnabled()) {
            ResourceHandler<ChemicalResource> handler = Capabilities.CHEMICAL.getCapability(ItemAccessUtils.sideEffectFreeAccess(instance, 1));
            if (handler != null) {
                long stored = ResourceUtils.getContainedResource(handler, MSGases.AMMONIA);
                if (stored > 0) {
                    ModuleJetpackUnit self = (ModuleJetpackUnit) (Object) this;
                    double ratio = MathUtils.divideToLevel(stored, handler.getCapacityAsLong(0, handler.getResource(0)));
                    hudElementAdder.accept(IClientModuleHelper.INSTANCE.hudElementPercent(self.mode().getHUDIcon(), ratio));
                    ci.cancel();
                }
            }
        }
    }
}
