package fixdol.mekanismelements.common.registries;

import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.content.blocktype.MSMachine;
import fixdol.mekanismelements.common.tile.machine.*;
import mekanism.common.block.interfaces.IHasDescription;
import mekanism.common.attachments.component.AttachedEjector;
import mekanism.common.attachments.containers.ContainerType;
import mekanism.common.attachments.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.attachments.containers.fluid.FluidTanksBuilder;
import mekanism.common.attachments.containers.item.ItemSlotsBuilder;
import mekanism.common.block.prefab.BlockTile;
import mekanism.common.item.block.ItemBlockTooltip;
import mekanism.common.item.block.ItemBlockTooltip;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.resource.BlockResourceInfo;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

import java.util.function.Supplier;

import static net.minecraft.world.item.Items.registerBlock;

public class MSBlocks {
    public static final BlockDeferredRegister BLOCKS = new BlockDeferredRegister(MekanismElements.MODID);
    public static final BlockDeferredRegister BUILDING_BLOCKS = new BlockDeferredRegister(MekanismElements.MODID);

    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityAdsorptionSeparator,MSMachine<TileEntityAdsorptionSeparator>>,ItemBlockTooltip> ADSORPTION_SEPARATOR;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityAirCompressor,MSMachine<TileEntityAirCompressor>>,ItemBlockTooltip> AIR_COMPRESSOR;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityChemicalDemolitionMachine,MSMachine<TileEntityChemicalDemolitionMachine>>,ItemBlockTooltip> CHEMICAL_DEMOLITION_MACHINE;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityRadiationIrradiator,MSMachine<TileEntityRadiationIrradiator>>,ItemBlockTooltip> RADIATION_IRRADIATOR;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntitySeawaterPump,MSMachine<TileEntitySeawaterPump>>,ItemBlockTooltip> SEAWATER_PUMP;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityInfinityOreReprocessing,MSMachine<TileEntityInfinityOreReprocessing>>,ItemBlockTooltip> INFINITY_ORE_REPROCESSING;

    public static final BlockRegistryObject<Block,BlockItem> HIGH_QUALITY_CONCRETE ;
    public static final BlockRegistryObject<Block,BlockItem> AQUA_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> BLACK_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> BLUE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> GREEN_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> CYAN_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> DARK_RED_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> PURPLE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> ORANGE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> LIGHT_GRAY_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> GRAY_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> LIGHT_BLUE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> LIME_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> RED_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> MAGENTA_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> YELLOW_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> WHITE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> BROWN_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block,BlockItem> PINK_HIGH_QUALITY_CONCRETE;

    public static final BlockRegistryObject<Block,BlockItem> HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> AQUA_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> BLACK_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> BLUE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> GREEN_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> CYAN_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> DARK_RED_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> PURPLE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> ORANGE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> LIGHT_GRAY_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> GRAY_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> LIGHT_BLUE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> LIME_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> RED_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> MAGENTA_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> YELLOW_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> WHITE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> BROWN_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block,BlockItem> PINK_HIGH_QUALITY_CONCRETE_STAIRS;

    public static final BlockRegistryObject<Block,BlockItem> HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> AQUA_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> BLACK_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> BLUE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> GREEN_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> CYAN_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> DARK_RED_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> PURPLE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> ORANGE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> LIGHT_GRAY_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> GRAY_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> LIGHT_BLUE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> LIME_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> RED_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> MAGENTA_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> YELLOW_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> WHITE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> BROWN_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block,BlockItem> PINK_HIGH_QUALITY_CONCRETE_SLABS;

    //Registers the machine's block item with the data components Mekanism uses to keep a machine's data when broken and placed again
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <BLOCK extends BlockTile<?, ?>> BlockRegistryObject<BLOCK, ItemBlockTooltip> registerMachine(String name, Supplier<BLOCK> block) {
        return BLOCKS.<BLOCK, ItemBlockTooltip>register(name, block, (b, properties) -> new ItemBlockTooltip(b, true,
                properties.component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)));
    }

    static {
        ADSORPTION_SEPARATOR = registerMachine("adsorption_separator", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.ADSORPTION_SEPARATOR, properties -> properties.strength(3.5F, 16F).requiresCorrectToolForDrops().mapColor(BlockResourceInfo.STEEL.getMapColor())))
                .forItemHolder(holder -> holder
                        .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder().addBasic(10_000).build())
                        .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder().addBasic(10_000L).build())
                        .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addInput(1).addBasic(1).addEnergy().build()));
        AIR_COMPRESSOR = registerMachine("air_compressor", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.AIR_COMPRESSOR, properties -> properties.strength(3.5F, 16F).requiresCorrectToolForDrops().mapColor(BlockResourceInfo.STEEL.getMapColor())))
                .forItemHolder(holder -> holder
                        .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder().addBasic(10_000L).build())
                        .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addBasic(2).addEnergy().build()));
        CHEMICAL_DEMOLITION_MACHINE = registerMachine("chemical_demolition_machine", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.CHEMICAL_DEMOLITION_MACHINE, properties -> properties.strength(3.5F, 16F).requiresCorrectToolForDrops().mapColor(BlockResourceInfo.STEEL.getMapColor())))
                .forItemHolder(holder -> holder
                        .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder().addBasic(10_000L).build())
                        .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addBasic(1).addInput(1).addOutput(2).addEnergy().build()));
        RADIATION_IRRADIATOR = registerMachine("radiation_irradiator", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.RADIATION_IRRADIATOR, properties -> properties.strength(3.5F, 16F).requiresCorrectToolForDrops().mapColor(BlockResourceInfo.STEEL.getMapColor())))
                .forItemHolder(holder -> holder
                        .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder().addBasic(10_000L).addBasic(10_000L).build())
                        .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addBasic(1).addInput(1).addBasic(1).addEnergy().build()));
        SEAWATER_PUMP = registerMachine("seawater_pump", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.SEAWATER_PUMP, properties -> properties.strength(3.5F, 16F).requiresCorrectToolForDrops().mapColor(BlockResourceInfo.STEEL.getMapColor())))
                .forItemHolder(holder -> holder
                        .addAttachmentOnlyContainers(ContainerType.FLUID, () -> FluidTanksBuilder.builder().addBasic(10_000).build())
                        .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addBasic(1).addOutput().addEnergy().build()));
        INFINITY_ORE_REPROCESSING = registerMachine("infinity_ore_reprocessing", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.INFINITY_ORE_REPROCESSING, properties -> properties.strength(3.5F, 16F).requiresCorrectToolForDrops().mapColor(BlockResourceInfo.STEEL.getMapColor())))
                .forItemHolder(holder -> holder
                        .addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> ChemicalTanksBuilder.builder().addBasic(10_000L).build())
                        .addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addInput(1).addOutput().addBasic(1).addEnergy().build()));

        HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        AQUA_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("aqua_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BLACK_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("black_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BLUE_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("blue_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        GREEN_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("green_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        CYAN_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("cyan_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        DARK_RED_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("dark_red_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        PURPLE_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("purple_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        ORANGE_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("orange_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIGHT_GRAY_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("light_gray_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        GRAY_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("gray_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIGHT_BLUE_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("light_blue_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIME_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("lime_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.LIME).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        RED_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("red_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        MAGENTA_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("magenta_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        YELLOW_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("yellow_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        WHITE_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("white_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BROWN_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("brown_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        PINK_HIGH_QUALITY_CONCRETE = BUILDING_BLOCKS.register("pink_high_quality_concrete", () -> new Block(BlockBehaviour.Properties.of().mapColor(DyeColor.PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));

        HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("high_quality_concrete_stairs", () -> new StairBlock(HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        AQUA_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("aqua_high_quality_concrete_stairs", () -> new StairBlock(AQUA_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BLACK_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("black_high_quality_concrete_stairs", () -> new StairBlock(BLACK_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BLUE_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("blue_high_quality_concrete_stairs", () -> new StairBlock(BLUE_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        GREEN_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("green_high_quality_concrete_stairs", () -> new StairBlock(GREEN_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        CYAN_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("cyan_high_quality_concrete_stairs", () -> new StairBlock(CYAN_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        DARK_RED_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("dark_red_high_quality_concrete_stairs", () -> new StairBlock(DARK_RED_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        PURPLE_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("purple_high_quality_concrete_stairs", () -> new StairBlock(PURPLE_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        ORANGE_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("orange_high_quality_concrete_stairs", () -> new StairBlock(ORANGE_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIGHT_GRAY_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("light_gray_high_quality_concrete_stairs", () -> new StairBlock(LIGHT_GRAY_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        GRAY_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("gray_high_quality_concrete_stairs", () -> new StairBlock(GRAY_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIGHT_BLUE_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("light_blue_high_quality_concrete_stairs", () -> new StairBlock(LIGHT_BLUE_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIME_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("lime_high_quality_concrete_stairs", () -> new StairBlock(LIME_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.LIME).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        RED_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("red_high_quality_concrete_stairs", () -> new StairBlock(RED_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        MAGENTA_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("magenta_high_quality_concrete_stairs", () -> new StairBlock(MAGENTA_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        YELLOW_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("yellow_high_quality_concrete_stairs", () -> new StairBlock(YELLOW_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        WHITE_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("white_high_quality_concrete_stairs", () -> new StairBlock(WHITE_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BROWN_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("brown_high_quality_concrete_stairs", () -> new StairBlock(BROWN_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        PINK_HIGH_QUALITY_CONCRETE_STAIRS = BUILDING_BLOCKS.register("pink_high_quality_concrete_stairs", () -> new StairBlock(PINK_HIGH_QUALITY_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(DyeColor.PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));

        HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        AQUA_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("aqua_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BLACK_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("black_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BLUE_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("blue_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        GREEN_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("green_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        CYAN_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("cyan_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        DARK_RED_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("dark_red_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        PURPLE_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("purple_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        ORANGE_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("orange_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIGHT_GRAY_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("light_gray_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        GRAY_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("gray_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIGHT_BLUE_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("light_blue_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        LIME_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("lime_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.LIME).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        RED_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("red_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        MAGENTA_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("magenta_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        YELLOW_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("yellow_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        WHITE_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("white_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        BROWN_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("brown_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
        PINK_HIGH_QUALITY_CONCRETE_SLABS = BUILDING_BLOCKS.register("pink_high_quality_concrete_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(DyeColor.PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
    }

    //public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityAdsorptionTypeSeawaterMetalExtractor,MSMachine<TileEntityAdsorptionTypeSeawaterMetalExtractor>>,ItemBlockMachine> ADSORPTION_TYPE_SEAWATER_METAL_EXTRACTOR = BLOCKS.register("adsorption_type_seawater_metal_extractor",() -> new BlockTile.BlockTileModel<>(MSBlockTypes.ADSORPTION_TYPE_SEAWATER_METAL_EXTRACTOR, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor())),ItemBlockMachine::new);
    //public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityOrganicLiquidExtractor, MSMachine<TileEntityOrganicLiquidExtractor>>, ItemBlockMachine> ORGANIC_LIQUID_EXTRACTOR = BLOCKS.register("organic_liquid_extractor", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.ORGANIC_LIQUID_EXTRACTOR, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor())), ItemBlockMachine::new);
    //public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntitySeawaterPump, MSMachine<TileEntitySeawaterPump>>, ItemBlockMachine> SEAWATER_PUMP = BLOCKS.register("seawater_pump", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.SEAWATER_PUMP, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor())), ItemBlockMachine::new);

    private MSBlocks(){
    }

    private static <BLOCK extends Block & IHasDescription> BlockRegistryObject<BLOCK, ItemBlockTooltip<BLOCK>> registerBlock(String name,
                                                                                                                             Supplier<? extends BLOCK> blockSupplier) {
        return BLOCKS.register(name, blockSupplier, ItemBlockTooltip::new);
    }

    private static <BLOCK extends Block & IHasDescription> BlockRegistryObject<BLOCK, ItemBlockTooltip<BLOCK>> registerBlock(String name,
                                                                                                                             Supplier<? extends BLOCK> blockSupplier, Rarity rarity) {
        return BLOCKS.register(name, blockSupplier, (block, props) -> new ItemBlockTooltip<>(block, props.rarity(rarity)));
    }
}