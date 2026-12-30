package fixdol.mekanismelements.common.registries;

import mekanism.common.component.component.AttachedEjector;
import mekanism.common.registries.MekanismDataComponents;
import mekanism.common.component.containers.item.ItemSlotsBuilder;
import mekanism.common.component.containers.chemical.ChemicalTanksBuilder;
import mekanism.common.component.containers.fluid.FluidTanksBuilder;
import net.minecraft.world.item.Item;
import fixdol.mekanismelements.common.MekanismElements;
import fixdol.mekanismelements.common.content.blocktype.MSMachine;
import fixdol.mekanismelements.common.tile.machine.*;
import fixdol.mekanismelements.common.config.MSConfig;
import mekanism.common.block.prefab.BlockTile;
import mekanism.common.component.containers.energy.EnergyContainerBuilder;
import mekanism.common.component.containers.type.ContainerType;
import mekanism.common.config.MekanismConfig;
import mekanism.common.item.block.MekanismBlockItem;
import mekanism.common.tile.base.TileEntityMekanism;
import java.util.function.Function;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.resource.BlockResourceInfo;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;



public class MSBlocks {
    public static final BlockDeferredRegister BLOCKS = new BlockDeferredRegister(MekanismElements.MODID);
    public static final BlockDeferredRegister BUILDING_BLOCKS = new BlockDeferredRegister(MekanismElements.MODID);

    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityAdsorptionSeparator,MSMachine<TileEntityAdsorptionSeparator>>,MekanismBlockItem> ADSORPTION_SEPARATOR;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityAirCompressor,MSMachine<TileEntityAirCompressor>>,MekanismBlockItem> AIR_COMPRESSOR;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityChemicalDemolitionMachine,MSMachine<TileEntityChemicalDemolitionMachine>>,MekanismBlockItem> CHEMICAL_DEMOLITION_MACHINE;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityRadiationIrradiator,MSMachine<TileEntityRadiationIrradiator>>,MekanismBlockItem> RADIATION_IRRADIATOR;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntitySeawaterPump,MSMachine<TileEntitySeawaterPump>>,MekanismBlockItem> SEAWATER_PUMP;
    public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityInfinityOreReprocessing,MSMachine<TileEntityInfinityOreReprocessing>>,MekanismBlockItem> INFINITY_ORE_REPROCESSING;

    public static final BlockRegistryObject<Block, BlockItem> HIGH_QUALITY_CONCRETE ;
    public static final BlockRegistryObject<Block, BlockItem> AQUA_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> BLACK_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> BLUE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> GREEN_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> CYAN_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> DARK_RED_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> PURPLE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> ORANGE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> LIGHT_GRAY_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> GRAY_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> LIGHT_BLUE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> LIME_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> RED_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> MAGENTA_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> YELLOW_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> WHITE_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> BROWN_HIGH_QUALITY_CONCRETE;
    public static final BlockRegistryObject<Block, BlockItem> PINK_HIGH_QUALITY_CONCRETE;

    public static final BlockRegistryObject<Block, BlockItem> HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> AQUA_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> BLACK_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> BLUE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> GREEN_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> CYAN_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> DARK_RED_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> PURPLE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> ORANGE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> LIGHT_GRAY_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> GRAY_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> LIGHT_BLUE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> LIME_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> RED_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> MAGENTA_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> YELLOW_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> WHITE_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> BROWN_HIGH_QUALITY_CONCRETE_STAIRS;
    public static final BlockRegistryObject<Block, BlockItem> PINK_HIGH_QUALITY_CONCRETE_STAIRS;

    public static final BlockRegistryObject<Block, BlockItem> HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> AQUA_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> BLACK_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> BLUE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> GREEN_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> CYAN_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> DARK_RED_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> PURPLE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> ORANGE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> LIGHT_GRAY_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> GRAY_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> LIGHT_BLUE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> LIME_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> RED_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> MAGENTA_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> YELLOW_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> WHITE_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> BROWN_HIGH_QUALITY_CONCRETE_SLABS;
    public static final BlockRegistryObject<Block, BlockItem> PINK_HIGH_QUALITY_CONCRETE_SLABS;

    private static final int TANK_CAPACITY = 10_000;

    static {
        ADSORPTION_SEPARATOR = registerMachine("adsorption_separator", MSBlockTypes.ADSORPTION_SEPARATOR);
        AIR_COMPRESSOR = registerMachine("air_compressor", MSBlockTypes.AIR_COMPRESSOR);
        CHEMICAL_DEMOLITION_MACHINE = registerMachine("chemical_demolition_machine", MSBlockTypes.CHEMICAL_DEMOLITION_MACHINE);
        RADIATION_IRRADIATOR = registerMachine("radiation_irradiator", MSBlockTypes.RADIATION_IRRADIATOR);
        SEAWATER_PUMP = registerMachine("seawater_pump", MSBlockTypes.SEAWATER_PUMP);
        INFINITY_ORE_REPROCESSING = registerMachine("infinity_ore_reprocessing", MSBlockTypes.INFINITY_ORE_REPROCESSING);

        attachContents(ADSORPTION_SEPARATOR, 3, 1, 1);
        attachContents(AIR_COMPRESSOR, 3, 1, 0);
        attachContents(CHEMICAL_DEMOLITION_MACHINE, 5, 1, 0);
        attachContents(RADIATION_IRRADIATOR, 4, 2, 0);
        attachContents(SEAWATER_PUMP, 3, 0, 1);
        attachContents(INFINITY_ORE_REPROCESSING, 4, 1, 0);

        HIGH_QUALITY_CONCRETE = concrete("high_quality_concrete", DyeColor.LIGHT_GRAY, Block::new);
        AQUA_HIGH_QUALITY_CONCRETE = concrete("aqua_high_quality_concrete", DyeColor.LIGHT_BLUE, Block::new);
        BLACK_HIGH_QUALITY_CONCRETE = concrete("black_high_quality_concrete", DyeColor.BLACK, Block::new);
        BLUE_HIGH_QUALITY_CONCRETE = concrete("blue_high_quality_concrete", DyeColor.BLUE, Block::new);
        GREEN_HIGH_QUALITY_CONCRETE = concrete("green_high_quality_concrete", DyeColor.GREEN, Block::new);
        CYAN_HIGH_QUALITY_CONCRETE = concrete("cyan_high_quality_concrete", DyeColor.CYAN, Block::new);
        DARK_RED_HIGH_QUALITY_CONCRETE = concrete("dark_red_high_quality_concrete", DyeColor.RED, Block::new);
        PURPLE_HIGH_QUALITY_CONCRETE = concrete("purple_high_quality_concrete", DyeColor.PURPLE, Block::new);
        ORANGE_HIGH_QUALITY_CONCRETE = concrete("orange_high_quality_concrete", DyeColor.ORANGE, Block::new);
        LIGHT_GRAY_HIGH_QUALITY_CONCRETE = concrete("light_gray_high_quality_concrete", DyeColor.LIGHT_GRAY, Block::new);
        GRAY_HIGH_QUALITY_CONCRETE = concrete("gray_high_quality_concrete", DyeColor.GRAY, Block::new);
        LIGHT_BLUE_HIGH_QUALITY_CONCRETE = concrete("light_blue_high_quality_concrete", DyeColor.LIGHT_BLUE, Block::new);
        LIME_HIGH_QUALITY_CONCRETE = concrete("lime_high_quality_concrete", DyeColor.LIME, Block::new);
        RED_HIGH_QUALITY_CONCRETE = concrete("red_high_quality_concrete", DyeColor.RED, Block::new);
        MAGENTA_HIGH_QUALITY_CONCRETE = concrete("magenta_high_quality_concrete", DyeColor.MAGENTA, Block::new);
        YELLOW_HIGH_QUALITY_CONCRETE = concrete("yellow_high_quality_concrete", DyeColor.YELLOW, Block::new);
        WHITE_HIGH_QUALITY_CONCRETE = concrete("white_high_quality_concrete", DyeColor.WHITE, Block::new);
        BROWN_HIGH_QUALITY_CONCRETE = concrete("brown_high_quality_concrete", DyeColor.BROWN, Block::new);
        PINK_HIGH_QUALITY_CONCRETE = concrete("pink_high_quality_concrete", DyeColor.PINK, Block::new);

        HIGH_QUALITY_CONCRETE_STAIRS = concrete("high_quality_concrete_stairs", DyeColor.LIGHT_GRAY, properties -> new StairBlock(HIGH_QUALITY_CONCRETE.defaultState(), properties));
        AQUA_HIGH_QUALITY_CONCRETE_STAIRS = concrete("aqua_high_quality_concrete_stairs", DyeColor.LIGHT_BLUE, properties -> new StairBlock(AQUA_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        BLACK_HIGH_QUALITY_CONCRETE_STAIRS = concrete("black_high_quality_concrete_stairs", DyeColor.BLACK, properties -> new StairBlock(BLACK_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        BLUE_HIGH_QUALITY_CONCRETE_STAIRS = concrete("blue_high_quality_concrete_stairs", DyeColor.BLUE, properties -> new StairBlock(BLUE_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        GREEN_HIGH_QUALITY_CONCRETE_STAIRS = concrete("green_high_quality_concrete_stairs", DyeColor.GREEN, properties -> new StairBlock(GREEN_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        CYAN_HIGH_QUALITY_CONCRETE_STAIRS = concrete("cyan_high_quality_concrete_stairs", DyeColor.CYAN, properties -> new StairBlock(CYAN_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        DARK_RED_HIGH_QUALITY_CONCRETE_STAIRS = concrete("dark_red_high_quality_concrete_stairs", DyeColor.RED, properties -> new StairBlock(DARK_RED_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        PURPLE_HIGH_QUALITY_CONCRETE_STAIRS = concrete("purple_high_quality_concrete_stairs", DyeColor.PURPLE, properties -> new StairBlock(PURPLE_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        ORANGE_HIGH_QUALITY_CONCRETE_STAIRS = concrete("orange_high_quality_concrete_stairs", DyeColor.ORANGE, properties -> new StairBlock(ORANGE_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        LIGHT_GRAY_HIGH_QUALITY_CONCRETE_STAIRS = concrete("light_gray_high_quality_concrete_stairs", DyeColor.LIGHT_GRAY, properties -> new StairBlock(LIGHT_GRAY_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        GRAY_HIGH_QUALITY_CONCRETE_STAIRS = concrete("gray_high_quality_concrete_stairs", DyeColor.GRAY, properties -> new StairBlock(GRAY_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        LIGHT_BLUE_HIGH_QUALITY_CONCRETE_STAIRS = concrete("light_blue_high_quality_concrete_stairs", DyeColor.LIGHT_BLUE, properties -> new StairBlock(LIGHT_BLUE_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        LIME_HIGH_QUALITY_CONCRETE_STAIRS = concrete("lime_high_quality_concrete_stairs", DyeColor.LIME, properties -> new StairBlock(LIME_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        RED_HIGH_QUALITY_CONCRETE_STAIRS = concrete("red_high_quality_concrete_stairs", DyeColor.RED, properties -> new StairBlock(RED_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        MAGENTA_HIGH_QUALITY_CONCRETE_STAIRS = concrete("magenta_high_quality_concrete_stairs", DyeColor.MAGENTA, properties -> new StairBlock(MAGENTA_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        YELLOW_HIGH_QUALITY_CONCRETE_STAIRS = concrete("yellow_high_quality_concrete_stairs", DyeColor.YELLOW, properties -> new StairBlock(YELLOW_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        WHITE_HIGH_QUALITY_CONCRETE_STAIRS = concrete("white_high_quality_concrete_stairs", DyeColor.WHITE, properties -> new StairBlock(WHITE_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        BROWN_HIGH_QUALITY_CONCRETE_STAIRS = concrete("brown_high_quality_concrete_stairs", DyeColor.BROWN, properties -> new StairBlock(BROWN_HIGH_QUALITY_CONCRETE.defaultState(), properties));
        PINK_HIGH_QUALITY_CONCRETE_STAIRS = concrete("pink_high_quality_concrete_stairs", DyeColor.PINK, properties -> new StairBlock(PINK_HIGH_QUALITY_CONCRETE.defaultState(), properties));

        HIGH_QUALITY_CONCRETE_SLABS = concrete("high_quality_concrete_slab", DyeColor.LIGHT_GRAY, SlabBlock::new);
        AQUA_HIGH_QUALITY_CONCRETE_SLABS = concrete("aqua_high_quality_concrete_slab", DyeColor.LIGHT_BLUE, SlabBlock::new);
        BLACK_HIGH_QUALITY_CONCRETE_SLABS = concrete("black_high_quality_concrete_slab", DyeColor.BLACK, SlabBlock::new);
        BLUE_HIGH_QUALITY_CONCRETE_SLABS = concrete("blue_high_quality_concrete_slab", DyeColor.BLUE, SlabBlock::new);
        GREEN_HIGH_QUALITY_CONCRETE_SLABS = concrete("green_high_quality_concrete_slab", DyeColor.GREEN, SlabBlock::new);
        CYAN_HIGH_QUALITY_CONCRETE_SLABS = concrete("cyan_high_quality_concrete_slab", DyeColor.CYAN, SlabBlock::new);
        DARK_RED_HIGH_QUALITY_CONCRETE_SLABS = concrete("dark_red_high_quality_concrete_slab", DyeColor.RED, SlabBlock::new);
        PURPLE_HIGH_QUALITY_CONCRETE_SLABS = concrete("purple_high_quality_concrete_slab", DyeColor.PURPLE, SlabBlock::new);
        ORANGE_HIGH_QUALITY_CONCRETE_SLABS = concrete("orange_high_quality_concrete_slab", DyeColor.ORANGE, SlabBlock::new);
        LIGHT_GRAY_HIGH_QUALITY_CONCRETE_SLABS = concrete("light_gray_high_quality_concrete_slab", DyeColor.LIGHT_GRAY, SlabBlock::new);
        GRAY_HIGH_QUALITY_CONCRETE_SLABS = concrete("gray_high_quality_concrete_slab", DyeColor.GRAY, SlabBlock::new);
        LIGHT_BLUE_HIGH_QUALITY_CONCRETE_SLABS = concrete("light_blue_high_quality_concrete_slab", DyeColor.LIGHT_BLUE, SlabBlock::new);
        LIME_HIGH_QUALITY_CONCRETE_SLABS = concrete("lime_high_quality_concrete_slab", DyeColor.LIME, SlabBlock::new);
        RED_HIGH_QUALITY_CONCRETE_SLABS = concrete("red_high_quality_concrete_slab", DyeColor.RED, SlabBlock::new);
        MAGENTA_HIGH_QUALITY_CONCRETE_SLABS = concrete("magenta_high_quality_concrete_slab", DyeColor.MAGENTA, SlabBlock::new);
        YELLOW_HIGH_QUALITY_CONCRETE_SLABS = concrete("yellow_high_quality_concrete_slab", DyeColor.YELLOW, SlabBlock::new);
        WHITE_HIGH_QUALITY_CONCRETE_SLABS = concrete("white_high_quality_concrete_slab", DyeColor.WHITE, SlabBlock::new);
        BROWN_HIGH_QUALITY_CONCRETE_SLABS = concrete("brown_high_quality_concrete_slab", DyeColor.BROWN, SlabBlock::new);
        PINK_HIGH_QUALITY_CONCRETE_SLABS = concrete("pink_high_quality_concrete_slab", DyeColor.PINK, SlabBlock::new);
    }

    //public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityAdsorptionTypeSeawaterMetalExtractor,MSMachine<TileEntityAdsorptionTypeSeawaterMetalExtractor>>,ItemBlockMachine> ADSORPTION_TYPE_SEAWATER_METAL_EXTRACTOR = BLOCKS.register("adsorption_type_seawater_metal_extractor",() -> new BlockTile.BlockTileModel<>(MSBlockTypes.ADSORPTION_TYPE_SEAWATER_METAL_EXTRACTOR, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor())),ItemBlockMachine::new);
    //public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntityOrganicLiquidExtractor, MSMachine<TileEntityOrganicLiquidExtractor>>, ItemBlockMachine> ORGANIC_LIQUID_EXTRACTOR = BLOCKS.register("organic_liquid_extractor", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.ORGANIC_LIQUID_EXTRACTOR, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor())), ItemBlockMachine::new);
    //public static final BlockRegistryObject<BlockTile.BlockTileModel<TileEntitySeawaterPump, MSMachine<TileEntitySeawaterPump>>, ItemBlockMachine> SEAWATER_PUMP = BLOCKS.register("seawater_pump", () -> new BlockTile.BlockTileModel<>(MSBlockTypes.SEAWATER_PUMP, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor())), ItemBlockMachine::new);

    /**
     * Item side of the machine's inventory and tanks, in the same order and amount as the tile has them.
     */
    private static <ITEM extends Item> void attachContents(BlockRegistryObject<?, ITEM> machine, int slots, int chemicalTanks, int fluidTanks) {
        machine.forItemHolder(holder -> {
            holder.addAttachmentOnlyContainers(ContainerType.ITEM, () -> ItemSlotsBuilder.builder().addBasic(slots).build());
            if (chemicalTanks > 0) {
                holder.addAttachmentOnlyContainers(ContainerType.CHEMICAL, () -> {
                    ChemicalTanksBuilder builder = ChemicalTanksBuilder.builder();
                    for (int i = 0; i < chemicalTanks; i++) {
                        builder.addBasic(TANK_CAPACITY);
                    }
                    return builder.build();
                });
            }
            if (fluidTanks > 0) {
                holder.addAttachmentOnlyContainers(ContainerType.FLUID, () -> {
                    FluidTanksBuilder builder = FluidTanksBuilder.builder();
                    for (int i = 0; i < fluidTanks; i++) {
                        builder.addBasic(TANK_CAPACITY);
                    }
                    return builder.build();
                });
            }
        });
    }

    private MSBlocks(){
    }

    private static <TILE extends TileEntityMekanism> BlockRegistryObject<BlockTile.BlockTileModel<TILE, MSMachine<TILE>>, MekanismBlockItem> registerMachine(String name,
          MSMachine<TILE> type) {
        return BLOCKS.<BlockTile.BlockTileModel<TILE, MSMachine<TILE>>, MekanismBlockItem>register(name, properties -> new BlockTile.BlockTileModel<>(type,
                    BlockTile.defaultProperties(properties).mapColor(BlockResourceInfo.STEEL.getMapColor())),
                    (block, properties) -> new MekanismBlockItem(block, properties.component(MekanismDataComponents.EJECTOR, AttachedEjector.DEFAULT)))
              .forItemHolder(holder -> holder.addAttachedContainerCapabilities(ContainerType.ENERGY,
                    () -> EnergyContainerBuilder.upgradeableUsageStorageCreator(type, false), MSConfig.usageConfig, MekanismConfig.gear));
    }

    private static BlockRegistryObject<Block, BlockItem> concrete(String name, DyeColor color, Function<BlockBehaviour.Properties, Block> creator) {
        return BUILDING_BLOCKS.register(name, properties -> creator.apply(properties.mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color)).instrument(NoteBlockInstrument.BASEDRUM)
              .requiresCorrectToolForDrops().strength(5.0F, 1200.0F)));
    }
}
