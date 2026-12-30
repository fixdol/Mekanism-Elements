package fixdol.mekanismelements.common.datagen.providers;

import fixdol.mekanismelements.common.registries.MSBlocks;
import mekanism.common.registries.MekanismDataComponents;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.CopyNameFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.Set;

public class MSBlockLootTables extends BlockLootSubProvider {

    protected MSBlockLootTables(HolderLookup.Provider provider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

    @Override
    protected void generate() {
        //Machines keep their data, same as Mekanism's machines
        dropSelfWithContents(MSBlocks.ADSORPTION_SEPARATOR.get(), MekanismDataComponents.ATTACHED_FLUIDS.get(), MekanismDataComponents.ATTACHED_CHEMICALS.get());
        dropSelfWithContents(MSBlocks.AIR_COMPRESSOR.get(), MekanismDataComponents.ATTACHED_CHEMICALS.get());
        dropSelfWithContents(MSBlocks.RADIATION_IRRADIATOR.get(), MekanismDataComponents.ATTACHED_CHEMICALS.get());
        dropSelfWithContents(MSBlocks.SEAWATER_PUMP.get(), MekanismDataComponents.ATTACHED_FLUIDS.get());
        dropSelfWithContents(MSBlocks.CHEMICAL_DEMOLITION_MACHINE.get(), MekanismDataComponents.ATTACHED_CHEMICALS.get());
        dropSelfWithContents(MSBlocks.INFINITY_ORE_REPROCESSING.get(), MekanismDataComponents.ATTACHED_CHEMICALS.get());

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

    //Mirrors Mekanism's BaseBlockLootTables#dropSelfWithContents. No explosion condition, so that the contents are never destroyed
    private void dropSelfWithContents(Block block, DataComponentType<?>... contents) {
        CopyComponentsFunction.Builder components = CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                .include(MekanismDataComponents.EJECTOR.get())
                .include(MekanismDataComponents.OWNER.get())
                .include(MekanismDataComponents.REDSTONE_CONTROL.get())
                .include(MekanismDataComponents.SECURITY.get())
                .include(MekanismDataComponents.SIDE_CONFIG.get())
                .include(MekanismDataComponents.UPGRADES.get())
                .include(MekanismDataComponents.ATTACHED_ENERGY.get())
                .include(MekanismDataComponents.ATTACHED_ITEMS.get());
        for (DataComponentType<?> component : contents) {
            components.include(component);
        }
        add(block, LootTable.lootTable().withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(block)
                        .apply(CopyNameFunction.copyName(CopyNameFunction.NameSource.BLOCK_ENTITY))
                        .apply(components))));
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