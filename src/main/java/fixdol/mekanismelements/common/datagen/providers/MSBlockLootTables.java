package fixdol.mekanismelements.common.datagen.providers;

import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.registries.MekanismDataComponents;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.CopyNameFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import fixdol.mekanismelements.common.registries.MSBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.Set;

public class MSBlockLootTables extends BlockLootSubProvider {

    protected MSBlockLootTables(HolderLookup.Provider provider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

/**
 * Same data Mekanism keeps on its own machines. Every machine has an inventory, so like Mekanism there is no explosion condition.
 */
private void dropMachine(Block block, ContainerType<?, ?, ?>... containers) {
    CopyComponentsFunction.Builder components = CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY)
          .include(MekanismDataComponents.EJECTOR.get())
          .include(MekanismDataComponents.OWNER.get())
          .include(MekanismDataComponents.REDSTONE_CONTROL.get())
          .include(MekanismDataComponents.SECURITY.get())
          .include(MekanismDataComponents.SIDE_CONFIG.get())
          .include(MekanismDataComponents.UPGRADES.get())
          .include(ContainerType.ENERGY.getComponentType().get())
          .include(ContainerType.ITEM.getComponentType().get());
    for (ContainerType<?, ?, ?> container : containers) {
        components.include(container.getComponentType().get());
    }
    add(block, LootTable.lootTable().withPool(LootPool.lootPool()
          .setRolls(ConstantValue.exactly(1))
          .add(LootItem.lootTableItem(block)
                .apply(CopyNameFunction.copyName(LootContext.BlockEntityTarget.BLOCK_ENTITY))
                .apply(components))));
}

@Override
protected void generate() {
        dropMachine(MSBlocks.ADSORPTION_SEPARATOR.get(), ContainerType.CHEMICAL, ContainerType.FLUID);
        dropMachine(MSBlocks.AIR_COMPRESSOR.get(), ContainerType.CHEMICAL);
        dropMachine(MSBlocks.RADIATION_IRRADIATOR.get(), ContainerType.CHEMICAL);
        dropMachine(MSBlocks.SEAWATER_PUMP.get(), ContainerType.FLUID);
        dropMachine(MSBlocks.CHEMICAL_DEMOLITION_MACHINE.get(), ContainerType.CHEMICAL);
        dropMachine(MSBlocks.INFINITY_ORE_REPROCESSING.get(), ContainerType.CHEMICAL);

        dropSelf(MSBlocks.HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.AQUA_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.BLACK_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.BLUE_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.GREEN_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.CYAN_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.DARK_RED_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.PURPLE_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.ORANGE_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.LIGHT_GRAY_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.GRAY_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.LIGHT_BLUE_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.LIME_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.RED_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.MAGENTA_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.YELLOW_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.WHITE_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.BROWN_HIGH_QUALITY_CONCRETE.get());
        dropSelf(MSBlocks.PINK_HIGH_QUALITY_CONCRETE.get());

        dropSelf(MSBlocks.HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.AQUA_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.BLACK_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.BLUE_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.GREEN_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.CYAN_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.DARK_RED_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.PURPLE_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.ORANGE_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.LIGHT_GRAY_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.GRAY_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.LIGHT_BLUE_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.LIME_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.RED_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.MAGENTA_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.YELLOW_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.WHITE_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.BROWN_HIGH_QUALITY_CONCRETE_STAIRS.get());
        dropSelf(MSBlocks.PINK_HIGH_QUALITY_CONCRETE_STAIRS.get());

        add(MSBlocks.HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.AQUA_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.BLACK_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.BLUE_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.GREEN_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.CYAN_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.DARK_RED_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.PURPLE_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.ORANGE_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.LIGHT_GRAY_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.GRAY_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.LIGHT_BLUE_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.LIME_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.RED_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.MAGENTA_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.YELLOW_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.WHITE_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.BROWN_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
        add(MSBlocks.PINK_HIGH_QUALITY_CONCRETE_SLABS.get(), this::createSlabItemTable);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return List.of(
                MSBlocks.ADSORPTION_SEPARATOR.get(),
                MSBlocks.AIR_COMPRESSOR.get(),
                MSBlocks.RADIATION_IRRADIATOR.get(),
                MSBlocks.SEAWATER_PUMP.get(),
                MSBlocks.CHEMICAL_DEMOLITION_MACHINE.get(),
                MSBlocks.INFINITY_ORE_REPROCESSING.get(),

                MSBlocks.HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.AQUA_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.BLACK_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.BLUE_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.GREEN_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.CYAN_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.DARK_RED_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.PURPLE_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.ORANGE_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.LIGHT_GRAY_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.GRAY_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.LIGHT_BLUE_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.LIME_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.RED_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.MAGENTA_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.YELLOW_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.WHITE_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.BROWN_HIGH_QUALITY_CONCRETE.get(),
                MSBlocks.PINK_HIGH_QUALITY_CONCRETE.get(),

                MSBlocks.HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.AQUA_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.BLACK_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.BLUE_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.GREEN_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.CYAN_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.DARK_RED_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.PURPLE_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.ORANGE_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.LIGHT_GRAY_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.GRAY_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.LIGHT_BLUE_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.LIME_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.RED_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.MAGENTA_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.YELLOW_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.WHITE_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.BROWN_HIGH_QUALITY_CONCRETE_STAIRS.get(),
                MSBlocks.PINK_HIGH_QUALITY_CONCRETE_STAIRS.get(),

                MSBlocks.HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.AQUA_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.BLACK_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.BLUE_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.GREEN_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.CYAN_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.DARK_RED_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.PURPLE_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.ORANGE_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.LIGHT_GRAY_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.GRAY_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.LIGHT_BLUE_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.LIME_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.RED_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.MAGENTA_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.YELLOW_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.WHITE_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.BROWN_HIGH_QUALITY_CONCRETE_SLABS.get(),
                MSBlocks.PINK_HIGH_QUALITY_CONCRETE_SLABS.get()
        );
    }
}