package fixdol.mekanismelements.client.gui.machine;

import mekanism.client.gui.recipe_book.MekanismRecipeBookComponent;
import org.jspecify.annotations.Nullable;
import fixdol.mekanismelements.common.tile.machine.TileEntitySeawaterPump;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.GuiInnerScreen;
import mekanism.client.gui.element.bar.GuiVerticalPowerBar;
import mekanism.client.gui.element.gauge.GaugeType;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.tab.GuiEnergyTab;
import mekanism.common.MekanismLang;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.inventory.warning.WarningTracker;
import mekanism.common.util.text.TextUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;


public class GuiSeawaterPump extends GuiConfigurableTile<TileEntitySeawaterPump, MekanismTileContainer<TileEntitySeawaterPump>> {
    public GuiSeawaterPump(MekanismTileContainer<TileEntitySeawaterPump> container, Inventory inv, Component title) {
        super(container, inv, title);
        inventoryLabelY += 2;
        dynamicSlots = true;
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiInnerScreen(this, 54, 23, 80, 41, () -> {
            List<Component> list = new ArrayList<>();
            list.add(energyDisplayOf(tile.energyContainer()).getTextComponent());
            FluidResource fluid = tile.fluidTank.resource();
            if (fluid.isEmpty()) {
                list.add(MekanismLang.NO_FLUID.translate());
            } else {
                list.add(MekanismLang.GENERIC_STORED_MB.translate(fluid, TextUtils.format(tile.fluidTank.amountAsLong())));
            }
            return list;
        }));
        addRenderableWidget(new GuiVerticalPowerBar(this, tile.energyContainer(), 164, 15))
                .warning(WarningTracker.WarningType.NOT_ENOUGH_ENERGY, () -> {
                    MachineEnergyContainer<TileEntitySeawaterPump> energyContainer = tile.energyContainer();
                    return energyContainer.getEnergyPerTick() > energyContainer.getAmountAsLong();
                });
        addRenderableWidget(new GuiFluidGauge(() -> tile.fluidTank, () -> tile.getFluidTanks(), GaugeType.STANDARD, this, 6, 13))
                .warning(WarningTracker.WarningType.NO_SPACE_IN_OUTPUT, () -> tile.fluidTank.getNeededAsInt(tile.fluidTank.resource()) < TileEntitySeawaterPump.SEAWATER_PER_OPERATION);

        addRenderableWidget(new GuiEnergyTab(this, tile.energyContainer(), tile::getActive));
    }


    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics) {
        renderTitleText(graphics);
        renderInventoryText(graphics);
    }
}


