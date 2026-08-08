package net.hgtlpbbi.techreborn.registry;

import net.hgtlpbbi.techreborn.TechReborn;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, TechReborn.MOD_ID);
    public static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(Registries.ITEM, TechReborn.MOD_ID);

    // ====== 基础注册辅助方法 ======
    private static <T extends Block> Supplier<T> register(String name, Supplier<T> block) {
        var obj = BLOCKS.register(name, block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(obj.get(), new Item.Properties()));
        return obj;
    }

    private static <T extends Block> Supplier<T> blockOnly(String name, Supplier<T> block) {
        return BLOCKS.register(name, block);
    }

    // ====== 自定义方块类 ======

    /** 橡胶原木：需要 axis + facing + hassap 三个属性 */
    public static class RubberLogBlock extends RotatedPillarBlock {
        public static final DirectionProperty FACING = BlockStateProperties.FACING;
        public static final BooleanProperty HAS_SAP = BooleanProperty.create("hassap");

        public RubberLogBlock(Properties properties) {
            super(properties);
            this.registerDefaultState(this.stateDefinition.any()
                    .setValue(AXIS, Direction.Axis.Y)
                    .setValue(FACING, Direction.NORTH)
                    .setValue(HAS_SAP, false));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(FACING, HAS_SAP);
        }
    }

    /** 水平朝向方块（装饰用，如 computer_cube） */
    public static class HorizontalBlock extends Block {
        public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

        public HorizontalBlock(Properties properties) {
            super(properties);
            registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(FACING);
        }
    }

    /** 警报/灯具：facing（六向）+ active */
    public static class ActiveBlock extends Block {
        public static final DirectionProperty FACING = BlockStateProperties.FACING;
        public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

        public ActiveBlock(Properties properties) {
            super(properties);
            registerDefaultState(defaultBlockState()
                    .setValue(FACING, Direction.NORTH)
                    .setValue(ACTIVE, false));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(FACING, ACTIVE);
        }
    }

    // =================================================================
    // 一、矿石 (27)
    // =================================================================

    public static final Supplier<Block> BAUXITE_ORE          = ore("bauxite_ore");
    public static final Supplier<Block> CINNABAR_ORE         = ore("cinnabar_ore");
    public static final Supplier<Block> GALENA_ORE           = ore("galena_ore");
    public static final Supplier<Block> IRIDIUM_ORE          = ore("iridium_ore");
    public static final Supplier<Block> LEAD_ORE             = ore("lead_ore");
    public static final Supplier<Block> PERIDOT_ORE          = ore("peridot_ore");
    public static final Supplier<Block> PYRITE_ORE           = ore("pyrite_ore");
    public static final Supplier<Block> RUBY_ORE             = ore("ruby_ore");
    public static final Supplier<Block> SAPPHIRE_ORE         = ore("sapphire_ore");
    public static final Supplier<Block> SHELDONITE_ORE       = ore("sheldonite_ore");
    public static final Supplier<Block> SILVER_ORE           = ore("silver_ore");
    public static final Supplier<Block> SODALITE_ORE         = ore("sodalite_ore");
    public static final Supplier<Block> SPHALERITE_ORE       = ore("sphalerite_ore");
    public static final Supplier<Block> TIN_ORE              = ore("tin_ore");
    public static final Supplier<Block> TUNGSTEN_ORE         = ore("tungsten_ore");

    public static final Supplier<Block> DEEPSLATE_BAUXITE_ORE    = deepslateOre("deepslate_bauxite_ore");
    public static final Supplier<Block> DEEPSLATE_GALENA_ORE     = deepslateOre("deepslate_galena_ore");
    public static final Supplier<Block> DEEPSLATE_IRIDIUM_ORE    = deepslateOre("deepslate_iridium_ore");
    public static final Supplier<Block> DEEPSLATE_LEAD_ORE       = deepslateOre("deepslate_lead_ore");
    public static final Supplier<Block> DEEPSLATE_PERIDOT_ORE    = deepslateOre("deepslate_peridot_ore");
    public static final Supplier<Block> DEEPSLATE_RUBY_ORE       = deepslateOre("deepslate_ruby_ore");
    public static final Supplier<Block> DEEPSLATE_SAPPHIRE_ORE   = deepslateOre("deepslate_sapphire_ore");
    public static final Supplier<Block> DEEPSLATE_SHELDONITE_ORE = deepslateOre("deepslate_sheldonite_ore");
    public static final Supplier<Block> DEEPSLATE_SILVER_ORE     = deepslateOre("deepslate_silver_ore");
    public static final Supplier<Block> DEEPSLATE_SODALITE_ORE   = deepslateOre("deepslate_sodalite_ore");
    public static final Supplier<Block> DEEPSLATE_TIN_ORE        = deepslateOre("deepslate_tin_ore");
    public static final Supplier<Block> DEEPSLATE_TUNGSTEN_ORE   = deepslateOre("deepslate_tungsten_ore");

    // =================================================================
    // 二、存储方块（按材料分组：块 → 台阶 → 楼梯 → 墙）
    // =================================================================

    // -- 先进合金 --
    public static final Supplier<Block> ADVANCED_ALLOY_STORAGE_BLOCK          = metalBlock("advanced_alloy_storage_block", 5, 6);
    public static final Supplier<Block> ADVANCED_ALLOY_STORAGE_BLOCK_SLAB     = metalSlab("advanced_alloy_storage_block_slab", ADVANCED_ALLOY_STORAGE_BLOCK);
    public static final Supplier<Block> ADVANCED_ALLOY_STORAGE_BLOCK_STAIRS   = metalStairs("advanced_alloy_storage_block_stairs", ADVANCED_ALLOY_STORAGE_BLOCK);
    public static final Supplier<Block> ADVANCED_ALLOY_STORAGE_BLOCK_WALL     = metalWall("advanced_alloy_storage_block_wall", ADVANCED_ALLOY_STORAGE_BLOCK);

    // -- 铝 --
    public static final Supplier<Block> ALUMINUM_STORAGE_BLOCK                = metalBlock("aluminum_storage_block", 5, 6);
    public static final Supplier<Block> ALUMINUM_STORAGE_BLOCK_SLAB           = metalSlab("aluminum_storage_block_slab", ALUMINUM_STORAGE_BLOCK);
    public static final Supplier<Block> ALUMINUM_STORAGE_BLOCK_STAIRS         = metalStairs("aluminum_storage_block_stairs", ALUMINUM_STORAGE_BLOCK);
    public static final Supplier<Block> ALUMINUM_STORAGE_BLOCK_WALL           = metalWall("aluminum_storage_block_wall", ALUMINUM_STORAGE_BLOCK);

    // -- 黄铜 --
    public static final Supplier<Block> BRASS_STORAGE_BLOCK                   = metalBlock("brass_storage_block", 5, 6);
    public static final Supplier<Block> BRASS_STORAGE_BLOCK_SLAB              = metalSlab("brass_storage_block_slab", BRASS_STORAGE_BLOCK);
    public static final Supplier<Block> BRASS_STORAGE_BLOCK_STAIRS            = metalStairs("brass_storage_block_stairs", BRASS_STORAGE_BLOCK);
    public static final Supplier<Block> BRASS_STORAGE_BLOCK_WALL              = metalWall("brass_storage_block_wall", BRASS_STORAGE_BLOCK);

    // -- 青铜 --
    public static final Supplier<Block> BRONZE_STORAGE_BLOCK                  = metalBlock("bronze_storage_block", 5, 6);
    public static final Supplier<Block> BRONZE_STORAGE_BLOCK_SLAB             = metalSlab("bronze_storage_block_slab", BRONZE_STORAGE_BLOCK);
    public static final Supplier<Block> BRONZE_STORAGE_BLOCK_STAIRS           = metalStairs("bronze_storage_block_stairs", BRONZE_STORAGE_BLOCK);
    public static final Supplier<Block> BRONZE_STORAGE_BLOCK_WALL             = metalWall("bronze_storage_block_wall", BRONZE_STORAGE_BLOCK);

    // -- 铬 --
    public static final Supplier<Block> CHROME_STORAGE_BLOCK                  = metalBlock("chrome_storage_block", 5, 6);
    public static final Supplier<Block> CHROME_STORAGE_BLOCK_SLAB             = metalSlab("chrome_storage_block_slab", CHROME_STORAGE_BLOCK);
    public static final Supplier<Block> CHROME_STORAGE_BLOCK_STAIRS           = metalStairs("chrome_storage_block_stairs", CHROME_STORAGE_BLOCK);
    public static final Supplier<Block> CHROME_STORAGE_BLOCK_WALL             = metalWall("chrome_storage_block_wall", CHROME_STORAGE_BLOCK);

    // -- 琥珀金 --
    public static final Supplier<Block> ELECTRUM_STORAGE_BLOCK                = metalBlock("electrum_storage_block", 5, 6);
    public static final Supplier<Block> ELECTRUM_STORAGE_BLOCK_SLAB           = metalSlab("electrum_storage_block_slab", ELECTRUM_STORAGE_BLOCK);
    public static final Supplier<Block> ELECTRUM_STORAGE_BLOCK_STAIRS         = metalStairs("electrum_storage_block_stairs", ELECTRUM_STORAGE_BLOCK);
    public static final Supplier<Block> ELECTRUM_STORAGE_BLOCK_WALL           = metalWall("electrum_storage_block_wall", ELECTRUM_STORAGE_BLOCK);

    // -- 热钨钢（发光） --
    public static final Supplier<Block> HOT_TUNGSTENSTEEL_STORAGE_BLOCK       = hotBlock("hot_tungstensteel_storage_block", 5, 6);
    public static final Supplier<Block> HOT_TUNGSTENSTEEL_STORAGE_BLOCK_SLAB  = metalSlab("hot_tungstensteel_storage_block_slab", HOT_TUNGSTENSTEEL_STORAGE_BLOCK);
    public static final Supplier<Block> HOT_TUNGSTENSTEEL_STORAGE_BLOCK_STAIRS = metalStairs("hot_tungstensteel_storage_block_stairs", HOT_TUNGSTENSTEEL_STORAGE_BLOCK);
    public static final Supplier<Block> HOT_TUNGSTENSTEEL_STORAGE_BLOCK_WALL  = metalWall("hot_tungstensteel_storage_block_wall", HOT_TUNGSTENSTEEL_STORAGE_BLOCK);

    // -- 因瓦 --
    public static final Supplier<Block> INVAR_STORAGE_BLOCK                   = metalBlock("invar_storage_block", 5, 6);
    public static final Supplier<Block> INVAR_STORAGE_BLOCK_SLAB              = metalSlab("invar_storage_block_slab", INVAR_STORAGE_BLOCK);
    public static final Supplier<Block> INVAR_STORAGE_BLOCK_STAIRS            = metalStairs("invar_storage_block_stairs", INVAR_STORAGE_BLOCK);
    public static final Supplier<Block> INVAR_STORAGE_BLOCK_WALL              = metalWall("invar_storage_block_wall", INVAR_STORAGE_BLOCK);

    // -- 铱 --
    public static final Supplier<Block> IRIDIUM_STORAGE_BLOCK                 = metalBlock("iridium_storage_block", 5, 6);
    public static final Supplier<Block> IRIDIUM_STORAGE_BLOCK_SLAB            = metalSlab("iridium_storage_block_slab", IRIDIUM_STORAGE_BLOCK);
    public static final Supplier<Block> IRIDIUM_STORAGE_BLOCK_STAIRS          = metalStairs("iridium_storage_block_stairs", IRIDIUM_STORAGE_BLOCK);
    public static final Supplier<Block> IRIDIUM_STORAGE_BLOCK_WALL            = metalWall("iridium_storage_block_wall", IRIDIUM_STORAGE_BLOCK);

    // -- 铱加强石 --
    public static final Supplier<Block> IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK      = metalBlock("iridium_reinforced_stone_storage_block", 30, 800);
    public static final Supplier<Block> IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK_SLAB = metalSlab("iridium_reinforced_stone_storage_block_slab", IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK);
    public static final Supplier<Block> IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK_STAIRS = metalStairs("iridium_reinforced_stone_storage_block_stairs", IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK);
    public static final Supplier<Block> IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK_WALL = metalWall("iridium_reinforced_stone_storage_block_wall", IRIDIUM_REINFORCED_STONE_STORAGE_BLOCK);

    // -- 铱加强钨钢 --
    public static final Supplier<Block> IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK      = metalBlock("iridium_reinforced_tungstensteel_storage_block", 50, 1200);
    public static final Supplier<Block> IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK_SLAB = metalSlab("iridium_reinforced_tungstensteel_storage_block_slab", IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK);
    public static final Supplier<Block> IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK_STAIRS = metalStairs("iridium_reinforced_tungstensteel_storage_block_stairs", IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK);
    public static final Supplier<Block> IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK_WALL = metalWall("iridium_reinforced_tungstensteel_storage_block_wall", IRIDIUM_REINFORCED_TUNGSTENSTEEL_STORAGE_BLOCK);

    // -- 铅 --
    public static final Supplier<Block> LEAD_STORAGE_BLOCK                    = metalBlock("lead_storage_block", 5, 6);
    public static final Supplier<Block> LEAD_STORAGE_BLOCK_SLAB               = metalSlab("lead_storage_block_slab", LEAD_STORAGE_BLOCK);
    public static final Supplier<Block> LEAD_STORAGE_BLOCK_STAIRS             = metalStairs("lead_storage_block_stairs", LEAD_STORAGE_BLOCK);
    public static final Supplier<Block> LEAD_STORAGE_BLOCK_WALL               = metalWall("lead_storage_block_wall", LEAD_STORAGE_BLOCK);

    // -- 镍 --
    public static final Supplier<Block> NICKEL_STORAGE_BLOCK                  = metalBlock("nickel_storage_block", 5, 6);
    public static final Supplier<Block> NICKEL_STORAGE_BLOCK_SLAB             = metalSlab("nickel_storage_block_slab", NICKEL_STORAGE_BLOCK);
    public static final Supplier<Block> NICKEL_STORAGE_BLOCK_STAIRS           = metalStairs("nickel_storage_block_stairs", NICKEL_STORAGE_BLOCK);
    public static final Supplier<Block> NICKEL_STORAGE_BLOCK_WALL             = metalWall("nickel_storage_block_wall", NICKEL_STORAGE_BLOCK);

    // -- 橄榄石 --
    public static final Supplier<Block> PERIDOT_STORAGE_BLOCK                 = metalBlock("peridot_storage_block", 5, 6);
    public static final Supplier<Block> PERIDOT_STORAGE_BLOCK_SLAB            = metalSlab("peridot_storage_block_slab", PERIDOT_STORAGE_BLOCK);
    public static final Supplier<Block> PERIDOT_STORAGE_BLOCK_STAIRS          = metalStairs("peridot_storage_block_stairs", PERIDOT_STORAGE_BLOCK);
    public static final Supplier<Block> PERIDOT_STORAGE_BLOCK_WALL            = metalWall("peridot_storage_block_wall", PERIDOT_STORAGE_BLOCK);

    // -- 铂 --
    public static final Supplier<Block> PLATINUM_STORAGE_BLOCK                = metalBlock("platinum_storage_block", 5, 6);
    public static final Supplier<Block> PLATINUM_STORAGE_BLOCK_SLAB           = metalSlab("platinum_storage_block_slab", PLATINUM_STORAGE_BLOCK);
    public static final Supplier<Block> PLATINUM_STORAGE_BLOCK_STAIRS         = metalStairs("platinum_storage_block_stairs", PLATINUM_STORAGE_BLOCK);
    public static final Supplier<Block> PLATINUM_STORAGE_BLOCK_WALL           = metalWall("platinum_storage_block_wall", PLATINUM_STORAGE_BLOCK);

    // -- 粗铱（石质） --
    public static final Supplier<Block> RAW_IRIDIUM_STORAGE_BLOCK             = rawStorageBlock("raw_iridium_storage_block");
    public static final Supplier<Block> RAW_IRIDIUM_STORAGE_BLOCK_SLAB        = stoneSlab("raw_iridium_storage_block_slab", RAW_IRIDIUM_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_IRIDIUM_STORAGE_BLOCK_STAIRS      = stoneStairs("raw_iridium_storage_block_stairs", RAW_IRIDIUM_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_IRIDIUM_STORAGE_BLOCK_WALL        = stoneWall("raw_iridium_storage_block_wall", RAW_IRIDIUM_STORAGE_BLOCK);

    // -- 粗铅（石质） --
    public static final Supplier<Block> RAW_LEAD_STORAGE_BLOCK                = rawStorageBlock("raw_lead_storage_block");
    public static final Supplier<Block> RAW_LEAD_STORAGE_BLOCK_SLAB           = stoneSlab("raw_lead_storage_block_slab", RAW_LEAD_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_LEAD_STORAGE_BLOCK_STAIRS         = stoneStairs("raw_lead_storage_block_stairs", RAW_LEAD_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_LEAD_STORAGE_BLOCK_WALL           = stoneWall("raw_lead_storage_block_wall", RAW_LEAD_STORAGE_BLOCK);

    // -- 粗银（石质） --
    public static final Supplier<Block> RAW_SILVER_STORAGE_BLOCK              = rawStorageBlock("raw_silver_storage_block");
    public static final Supplier<Block> RAW_SILVER_STORAGE_BLOCK_SLAB         = stoneSlab("raw_silver_storage_block_slab", RAW_SILVER_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_SILVER_STORAGE_BLOCK_STAIRS       = stoneStairs("raw_silver_storage_block_stairs", RAW_SILVER_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_SILVER_STORAGE_BLOCK_WALL         = stoneWall("raw_silver_storage_block_wall", RAW_SILVER_STORAGE_BLOCK);

    // -- 粗锡（石质） --
    public static final Supplier<Block> RAW_TIN_STORAGE_BLOCK                 = rawStorageBlock("raw_tin_storage_block");
    public static final Supplier<Block> RAW_TIN_STORAGE_BLOCK_SLAB            = stoneSlab("raw_tin_storage_block_slab", RAW_TIN_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_TIN_STORAGE_BLOCK_STAIRS          = stoneStairs("raw_tin_storage_block_stairs", RAW_TIN_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_TIN_STORAGE_BLOCK_WALL            = stoneWall("raw_tin_storage_block_wall", RAW_TIN_STORAGE_BLOCK);

    // -- 粗钨（石质） --
    public static final Supplier<Block> RAW_TUNGSTEN_STORAGE_BLOCK            = rawStorageBlock("raw_tungsten_storage_block");
    public static final Supplier<Block> RAW_TUNGSTEN_STORAGE_BLOCK_SLAB       = stoneSlab("raw_tungsten_storage_block_slab", RAW_TUNGSTEN_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_TUNGSTEN_STORAGE_BLOCK_STAIRS     = stoneStairs("raw_tungsten_storage_block_stairs", RAW_TUNGSTEN_STORAGE_BLOCK);
    public static final Supplier<Block> RAW_TUNGSTEN_STORAGE_BLOCK_WALL       = stoneWall("raw_tungsten_storage_block_wall", RAW_TUNGSTEN_STORAGE_BLOCK);

    // -- 红石榴石 --
    public static final Supplier<Block> RED_GARNET_STORAGE_BLOCK              = metalBlock("red_garnet_storage_block", 5, 6);
    public static final Supplier<Block> RED_GARNET_STORAGE_BLOCK_SLAB         = metalSlab("red_garnet_storage_block_slab", RED_GARNET_STORAGE_BLOCK);
    public static final Supplier<Block> RED_GARNET_STORAGE_BLOCK_STAIRS       = metalStairs("red_garnet_storage_block_stairs", RED_GARNET_STORAGE_BLOCK);
    public static final Supplier<Block> RED_GARNET_STORAGE_BLOCK_WALL         = metalWall("red_garnet_storage_block_wall", RED_GARNET_STORAGE_BLOCK);

    // -- 精炼铁 --
    public static final Supplier<Block> REFINED_IRON_STORAGE_BLOCK            = metalBlock("refined_iron_storage_block", 5, 6);
    public static final Supplier<Block> REFINED_IRON_STORAGE_BLOCK_SLAB       = metalSlab("refined_iron_storage_block_slab", REFINED_IRON_STORAGE_BLOCK);
    public static final Supplier<Block> REFINED_IRON_STORAGE_BLOCK_STAIRS     = metalStairs("refined_iron_storage_block_stairs", REFINED_IRON_STORAGE_BLOCK);
    public static final Supplier<Block> REFINED_IRON_STORAGE_BLOCK_WALL       = metalWall("refined_iron_storage_block_wall", REFINED_IRON_STORAGE_BLOCK);

    // -- 红宝石 --
    public static final Supplier<Block> RUBY_STORAGE_BLOCK                    = metalBlock("ruby_storage_block", 5, 6);
    public static final Supplier<Block> RUBY_STORAGE_BLOCK_SLAB               = metalSlab("ruby_storage_block_slab", RUBY_STORAGE_BLOCK);
    public static final Supplier<Block> RUBY_STORAGE_BLOCK_STAIRS             = metalStairs("ruby_storage_block_stairs", RUBY_STORAGE_BLOCK);
    public static final Supplier<Block> RUBY_STORAGE_BLOCK_WALL               = metalWall("ruby_storage_block_wall", RUBY_STORAGE_BLOCK);

    // -- 蓝宝石 --
    public static final Supplier<Block> SAPPHIRE_STORAGE_BLOCK                = metalBlock("sapphire_storage_block", 5, 6);
    public static final Supplier<Block> SAPPHIRE_STORAGE_BLOCK_SLAB           = metalSlab("sapphire_storage_block_slab", SAPPHIRE_STORAGE_BLOCK);
    public static final Supplier<Block> SAPPHIRE_STORAGE_BLOCK_STAIRS         = metalStairs("sapphire_storage_block_stairs", SAPPHIRE_STORAGE_BLOCK);
    public static final Supplier<Block> SAPPHIRE_STORAGE_BLOCK_WALL           = metalWall("sapphire_storage_block_wall", SAPPHIRE_STORAGE_BLOCK);

    // -- 银 --
    public static final Supplier<Block> SILVER_STORAGE_BLOCK                  = metalBlock("silver_storage_block", 5, 6);
    public static final Supplier<Block> SILVER_STORAGE_BLOCK_SLAB             = metalSlab("silver_storage_block_slab", SILVER_STORAGE_BLOCK);
    public static final Supplier<Block> SILVER_STORAGE_BLOCK_STAIRS           = metalStairs("silver_storage_block_stairs", SILVER_STORAGE_BLOCK);
    public static final Supplier<Block> SILVER_STORAGE_BLOCK_WALL             = metalWall("silver_storage_block_wall", SILVER_STORAGE_BLOCK);

    // -- 钢 --
    public static final Supplier<Block> STEEL_STORAGE_BLOCK                   = metalBlock("steel_storage_block", 5, 6);
    public static final Supplier<Block> STEEL_STORAGE_BLOCK_SLAB              = metalSlab("steel_storage_block_slab", STEEL_STORAGE_BLOCK);
    public static final Supplier<Block> STEEL_STORAGE_BLOCK_STAIRS            = metalStairs("steel_storage_block_stairs", STEEL_STORAGE_BLOCK);
    public static final Supplier<Block> STEEL_STORAGE_BLOCK_WALL              = metalWall("steel_storage_block_wall", STEEL_STORAGE_BLOCK);

    // -- 锡 --
    public static final Supplier<Block> TIN_STORAGE_BLOCK                     = metalBlock("tin_storage_block", 5, 6);
    public static final Supplier<Block> TIN_STORAGE_BLOCK_SLAB                = metalSlab("tin_storage_block_slab", TIN_STORAGE_BLOCK);
    public static final Supplier<Block> TIN_STORAGE_BLOCK_STAIRS              = metalStairs("tin_storage_block_stairs", TIN_STORAGE_BLOCK);
    public static final Supplier<Block> TIN_STORAGE_BLOCK_WALL                = metalWall("tin_storage_block_wall", TIN_STORAGE_BLOCK);

    // -- 钛 --
    public static final Supplier<Block> TITANIUM_STORAGE_BLOCK                = metalBlock("titanium_storage_block", 5, 6);
    public static final Supplier<Block> TITANIUM_STORAGE_BLOCK_SLAB           = metalSlab("titanium_storage_block_slab", TITANIUM_STORAGE_BLOCK);
    public static final Supplier<Block> TITANIUM_STORAGE_BLOCK_STAIRS         = metalStairs("titanium_storage_block_stairs", TITANIUM_STORAGE_BLOCK);
    public static final Supplier<Block> TITANIUM_STORAGE_BLOCK_WALL           = metalWall("titanium_storage_block_wall", TITANIUM_STORAGE_BLOCK);

    // -- 钨 --
    public static final Supplier<Block> TUNGSTEN_STORAGE_BLOCK                = metalBlock("tungsten_storage_block", 5, 6);
    public static final Supplier<Block> TUNGSTEN_STORAGE_BLOCK_SLAB           = metalSlab("tungsten_storage_block_slab", TUNGSTEN_STORAGE_BLOCK);
    public static final Supplier<Block> TUNGSTEN_STORAGE_BLOCK_STAIRS         = metalStairs("tungsten_storage_block_stairs", TUNGSTEN_STORAGE_BLOCK);
    public static final Supplier<Block> TUNGSTEN_STORAGE_BLOCK_WALL           = metalWall("tungsten_storage_block_wall", TUNGSTEN_STORAGE_BLOCK);

    // -- 钨钢 --
    public static final Supplier<Block> TUNGSTENSTEEL_STORAGE_BLOCK           = metalBlock("tungstensteel_storage_block", 30, 800);
    public static final Supplier<Block> TUNGSTENSTEEL_STORAGE_BLOCK_SLAB      = metalSlab("tungstensteel_storage_block_slab", TUNGSTENSTEEL_STORAGE_BLOCK);
    public static final Supplier<Block> TUNGSTENSTEEL_STORAGE_BLOCK_STAIRS    = metalStairs("tungstensteel_storage_block_stairs", TUNGSTENSTEEL_STORAGE_BLOCK);
    public static final Supplier<Block> TUNGSTENSTEEL_STORAGE_BLOCK_WALL      = metalWall("tungstensteel_storage_block_wall", TUNGSTENSTEEL_STORAGE_BLOCK);

    // -- 黄石榴石 --
    public static final Supplier<Block> YELLOW_GARNET_STORAGE_BLOCK           = metalBlock("yellow_garnet_storage_block", 5, 6);
    public static final Supplier<Block> YELLOW_GARNET_STORAGE_BLOCK_SLAB      = metalSlab("yellow_garnet_storage_block_slab", YELLOW_GARNET_STORAGE_BLOCK);
    public static final Supplier<Block> YELLOW_GARNET_STORAGE_BLOCK_STAIRS    = metalStairs("yellow_garnet_storage_block_stairs", YELLOW_GARNET_STORAGE_BLOCK);
    public static final Supplier<Block> YELLOW_GARNET_STORAGE_BLOCK_WALL      = metalWall("yellow_garnet_storage_block_wall", YELLOW_GARNET_STORAGE_BLOCK);

    // -- 锌 --
    public static final Supplier<Block> ZINC_STORAGE_BLOCK                    = metalBlock("zinc_storage_block", 5, 6);
    public static final Supplier<Block> ZINC_STORAGE_BLOCK_SLAB               = metalSlab("zinc_storage_block_slab", ZINC_STORAGE_BLOCK);
    public static final Supplier<Block> ZINC_STORAGE_BLOCK_STAIRS             = metalStairs("zinc_storage_block_stairs", ZINC_STORAGE_BLOCK);
    public static final Supplier<Block> ZINC_STORAGE_BLOCK_WALL               = metalWall("zinc_storage_block_wall", ZINC_STORAGE_BLOCK);

    // =================================================================
    // 三、机器外壳/框架
    // =================================================================

    public static final Supplier<Block> BASIC_MACHINE_FRAME        = machineFrame("basic_machine_frame");
    public static final Supplier<Block> BASIC_MACHINE_CASING       = machineCasing("basic_machine_casing");
    public static final Supplier<Block> ADVANCED_MACHINE_FRAME     = machineFrame("advanced_machine_frame");
    public static final Supplier<Block> ADVANCED_MACHINE_CASING    = machineCasing("advanced_machine_casing");
    public static final Supplier<Block> INDUSTRIAL_MACHINE_FRAME   = machineFrame("industrial_machine_frame");
    public static final Supplier<Block> INDUSTRIAL_MACHINE_CASING  = machineCasing("industrial_machine_casing");

    // =================================================================
    // 四、橡胶木系列
    // =================================================================

    // 原木
    public static final Supplier<Block> RUBBER_LOG              = register("rubber_log",
            () -> new RubberLogBlock(Block.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final Supplier<Block> RUBBER_LOG_STRIPPED     = register("rubber_log_stripped",
            () -> new RotatedPillarBlock(Block.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final Supplier<Block> RUBBER_WOOD             = register("rubber_wood",
            () -> new RotatedPillarBlock(Block.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final Supplier<Block> STRIPPED_RUBBER_WOOD    = register("stripped_rubber_wood",
            () -> new RotatedPillarBlock(Block.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));

    // 木板
    public static final Supplier<Block> RUBBER_PLANKS           = register("rubber_planks",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final Supplier<Block> RUBBER_STAIR            = register("rubber_stair",
            () -> new StairBlock(RUBBER_PLANKS.get().defaultBlockState(),
                    Block.Properties.ofFullCopy(RUBBER_PLANKS.get())));
    public static final Supplier<Block> RUBBER_SLAB             = register("rubber_slab",
            () -> new SlabBlock(Block.Properties.ofFullCopy(RUBBER_PLANKS.get())));

    // 木门/活板门/按钮/压力板
    public static final Supplier<Block> RUBBER_DOOR             = register("rubber_door",
            () -> new DoorBlock(BlockSetType.OAK, Block.Properties.ofFullCopy(Blocks.OAK_DOOR)));
    public static final Supplier<Block> RUBBER_TRAPDOOR         = register("rubber_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.OAK, Block.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)));
    public static final Supplier<Block> RUBBER_BUTTON           = register("rubber_button",
            () -> new ButtonBlock(BlockSetType.OAK, 30, Block.Properties.ofFullCopy(Blocks.OAK_BUTTON)));
    public static final Supplier<Block> RUBBER_PRESSURE_PLATE   = register("rubber_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.OAK, Block.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE)));

    // 栅栏/栅栏门
    public static final Supplier<Block> RUBBER_FENCE            = register("rubber_fence",
            () -> new FenceBlock(Block.Properties.ofFullCopy(Blocks.OAK_FENCE)));
    public static final Supplier<Block> RUBBER_FENCE_GATE       = register("rubber_fence_gate",
            () -> new FenceGateBlock(WoodType.OAK, Block.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)));

    // 树叶/树苗
    public static final Supplier<Block> RUBBER_LEAVES           = register("rubber_leaves",
            () -> new LeavesBlock(Block.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final Supplier<Block> RUBBER_SAPLING          = register("rubber_sapling",
            () -> new SaplingBlock(TreeGrower.OAK, Block.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    // 盆栽（无物品形态，仅方块）
    public static final Supplier<Block> POTTED_RUBBER_SAPLING   = blockOnly("potted_rubber_sapling",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.FLOWER_POT)));

    // =================================================================
    // 五、杂项装饰
    // =================================================================

    public static final Supplier<Block> COMPUTER_CUBE       = register("computer_cube",
            () -> new HorizontalBlock(Block.Properties.ofFullCopy(Blocks.STONE).strength(2.0f, 2.0f)));
    public static final Supplier<Block> NUKE                = register("nuke",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.TNT)));
    public static final Supplier<Block> REINFORCED_GLASS    = register("reinforced_glass",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.GLASS).strength(50.0f, 1200.0f)));
    public static final Supplier<Block> REFINED_IRON_FENCE  = register("refined_iron_fence",
            () -> new FenceBlock(Block.Properties.ofFullCopy(Blocks.IRON_BARS)));
    public static final Supplier<Block> COPPER_WALL         = register("copper_wall",
            () -> new WallBlock(Block.Properties.ofFullCopy(Blocks.STONE).strength(3.0f, 3.0f)));

    // =================================================================
    // 六、灯具/警报（非机器，但有 facing + active 属性）
    // =================================================================

    public static final Supplier<Block> ALARM               = register("alarm",
            () -> new ActiveBlock(Block.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final Supplier<Block> LAMP_INCANDESCENT   = register("lamp_incandescent",
            () -> new ActiveBlock(Block.Properties.ofFullCopy(Blocks.REDSTONE_LAMP).lightLevel(s -> s.getValue(ActiveBlock.ACTIVE) ? 15 : 0)));
    public static final Supplier<Block> LAMP_LED            = register("lamp_led",
            () -> new ActiveBlock(Block.Properties.ofFullCopy(Blocks.REDSTONE_LAMP).lightLevel(s -> s.getValue(ActiveBlock.ACTIVE) ? 15 : 0)));

    // =================================================================
    // 注册辅助方法
    // =================================================================

    // -- 矿石 --
    private static Supplier<Block> ore(String name) {
        return register(name, () -> new DropExperienceBlock(UniformInt.of(2, 4),
                Block.Properties.ofFullCopy(Blocks.IRON_ORE).strength(3.0f, 3.0f)));
    }

    private static Supplier<Block> deepslateOre(String name) {
        return register(name, () -> new DropExperienceBlock(UniformInt.of(2, 4),
                Block.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE).strength(4.5f, 3.0f)));
    }

    // -- 存储方块 --
    private static Supplier<Block> metalBlock(String name, float hardness, float resistance) {
        return register(name, () -> new Block(
                Block.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(hardness, resistance)));
    }

    private static Supplier<Block> hotBlock(String name, float hardness, float resistance) {
        return register(name, () -> new Block(
                Block.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(hardness, resistance).lightLevel(s -> 7)));
    }

    private static Supplier<Block> rawStorageBlock(String name) {
        return register(name, () -> new Block(
                Block.Properties.ofFullCopy(Blocks.STONE).strength(2.0f, 2.0f)));
    }

    // -- 楼梯/台阶/墙 --
    private static Supplier<Block> metalStairs(String name, Supplier<? extends Block> base) {
        return register(name, () -> new StairBlock(base.get().defaultBlockState(),
                Block.Properties.ofFullCopy(base.get())));
    }

    private static Supplier<Block> metalSlab(String name, Supplier<? extends Block> base) {
        return register(name, () -> new SlabBlock(Block.Properties.ofFullCopy(base.get())));
    }

    private static Supplier<Block> metalWall(String name, Supplier<? extends Block> base) {
        return register(name, () -> new WallBlock(Block.Properties.ofFullCopy(base.get())));
    }

    private static Supplier<Block> stoneStairs(String name, Supplier<? extends Block> base) {
        return register(name, () -> new StairBlock(base.get().defaultBlockState(),
                Block.Properties.ofFullCopy(base.get())));
    }

    private static Supplier<Block> stoneSlab(String name, Supplier<? extends Block> base) {
        return register(name, () -> new SlabBlock(Block.Properties.ofFullCopy(base.get())));
    }

    private static Supplier<Block> stoneWall(String name, Supplier<? extends Block> base) {
        return register(name, () -> new WallBlock(Block.Properties.ofFullCopy(base.get())));
    }

    // -- 机器框架/外壳 --
    private static Supplier<Block> machineFrame(String name) {
        return register(name, () -> new Block(
                Block.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(3.0f, 3.0f)));
    }

    private static Supplier<Block> machineCasing(String name) {
        return register(name, () -> new Block(
                Block.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(3.0f, 3.0f)));
    }
}
