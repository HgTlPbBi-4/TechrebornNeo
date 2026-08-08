package net.hgtlpbbi.techreborn.registry;

import net.hgtlpbbi.techreborn.TechReborn;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MachineRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, TechReborn.MOD_ID);
    public static final DeferredRegister<Item> BLOCK_ITEMS = DeferredRegister.create(Registries.ITEM, TechReborn.MOD_ID);

    // ====== 自定义方块类 ======

    /** 机器方块：水平朝向 + active（标准加工机、发电机） */
    public static class MachineBlock extends Block {
        public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
        public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

        public MachineBlock(Properties properties) {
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

    // ====== 基础注册辅助 ======
    private static <T extends Block> Supplier<T> register(String name, Supplier<T> block) {
        var obj = BLOCKS.register(name, block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(obj.get(), new Item.Properties()));
        return obj;
    }

    // =================================================================
    // 一、燃料炉
    // =================================================================

    public static final Supplier<Block> IRON_FURNACE             = machine("iron_furnace");
    public static final Supplier<Block> IRON_ALLOY_FURNACE       = machine("iron_alloy_furnace");

    // =================================================================
    // 二、Tier 1 加工机
    // =================================================================

    public static final Supplier<Block> ALLOY_SMELTER            = machine("alloy_smelter");
    public static final Supplier<Block> ASSEMBLY_MACHINE         = machine("assembly_machine");
    public static final Supplier<Block> AUTO_CRAFTING_TABLE      = machine("auto_crafting_table");
    public static final Supplier<Block> CHEMICAL_REACTOR         = machine("chemical_reactor");
    public static final Supplier<Block> COMPRESSOR               = machine("compressor");
    public static final Supplier<Block> ELECTRIC_FURNACE         = machine("electric_furnace");
    public static final Supplier<Block> EXTRACTOR                = machine("extractor");
    public static final Supplier<Block> GRINDER                  = machine("grinder");
    public static final Supplier<Block> INDUSTRIAL_ELECTROLYZER  = machine("industrial_electrolyzer");
    public static final Supplier<Block> RECYCLER                 = machine("recycler");
    public static final Supplier<Block> ROLLING_MACHINE          = machine("rolling_machine");
    public static final Supplier<Block> SCRAPBOXINATOR           = machine("scrapboxinator");
    public static final Supplier<Block> SOLID_CANNING_MACHINE    = machine("solid_canning_machine");
    public static final Supplier<Block> WIRE_MILL                = machine("wire_mill");
    public static final Supplier<Block> BLOCK_BREAKER            = machine("block_breaker");
    public static final Supplier<Block> BLOCK_PLACER             = machine("block_placer");

    // =================================================================
    // 三、Tier 2
    // =================================================================

    public static final Supplier<Block> PUMP                     = machine("pump");
    public static final Supplier<Block> FISHING_STATION          = machine("fishing_station");
    public static final Supplier<Block> LAUNCHPAD                = machine("launchpad");

    // =================================================================
    // 四、Tier 3
    // =================================================================

    public static final Supplier<Block> INDUSTRIAL_CENTRIFUGE    = machine("industrial_centrifuge");
    public static final Supplier<Block> MATTER_FABRICATOR        = machine("matter_fabricator");
    public static final Supplier<Block> CHUNK_LOADER             = machine("chunk_loader");

    // =================================================================
    // 五、多方块机器
    // =================================================================

    public static final Supplier<Block> INDUSTRIAL_BLAST_FURNACE   = machine("industrial_blast_furnace");
    public static final Supplier<Block> IMPLOSION_COMPRESSOR       = machine("implosion_compressor");
    public static final Supplier<Block> DISTILLATION_TOWER         = machine("distillation_tower");
    public static final Supplier<Block> INDUSTRIAL_GRINDER         = machine("industrial_grinder");
    public static final Supplier<Block> INDUSTRIAL_SAWMILL         = machine("industrial_sawmill");
    public static final Supplier<Block> VACUUM_FREEZER             = machine("vacuum_freezer");
    public static final Supplier<Block> FLUID_REPLICATOR           = machine("fluid_replicator");
    public static final Supplier<Block> FUSION_CONTROL_COMPUTER    = machine("fusion_control_computer");
    public static final Supplier<Block> FUSION_COIL                = machine("fusion_coil");

    // =================================================================
    // 六、特殊机器
    // =================================================================

    public static final Supplier<Block> GREENHOUSE_CONTROLLER    = machine("greenhouse_controller");
    public static final Supplier<Block> RESIN_BASIN              = machine("resin_basin");
    public static final Supplier<Block> DRAIN                    = machine("drain");

    // =================================================================
    // 七、发电机
    // =================================================================

    public static final Supplier<Block> SOLID_FUEL_GENERATOR     = machine("solid_fuel_generator");
    public static final Supplier<Block> THERMAL_GENERATOR        = machine("thermal_generator");
    public static final Supplier<Block> DIESEL_GENERATOR         = machine("diesel_generator");
    public static final Supplier<Block> GAS_TURBINE              = machine("gas_turbine");
    public static final Supplier<Block> SEMI_FLUID_GENERATOR     = machine("semi_fluid_generator");
    public static final Supplier<Block> PLASMA_GENERATOR         = machine("plasma_generator");
    public static final Supplier<Block> DRAGON_EGG_SYPHON        = machine("dragon_egg_syphon");
    public static final Supplier<Block> LIGHTNING_ROD            = machine("lightning_rod");
    public static final Supplier<Block> WATER_MILL               = machine("water_mill");
    public static final Supplier<Block> WIND_MILL                = machine("wind_mill");

    // =================================================================
    // 八、能量存储
    // =================================================================

    public static final Supplier<Block> LOW_VOLTAGE_SU           = machine("low_voltage_su");
    public static final Supplier<Block> MEDIUM_VOLTAGE_SU        = machine("medium_voltage_su");
    public static final Supplier<Block> HIGH_VOLTAGE_SU          = machine("high_voltage_su");
    public static final Supplier<Block> ADJUSTABLE_SU            = machine("adjustable_su");
    public static final Supplier<Block> INTERDIMENSIONAL_SU      = machine("interdimensional_su");
    public static final Supplier<Block> LAPOTRONIC_SU            = machine("lapotronic_su");
    public static final Supplier<Block> LSU_STORAGE              = machine("lsu_storage");

    // =================================================================
    // 九、变压器
    // =================================================================

    public static final Supplier<Block> LV_TRANSFORMER           = machine("lv_transformer");
    public static final Supplier<Block> MV_TRANSFORMER           = machine("mv_transformer");
    public static final Supplier<Block> HV_TRANSFORMER           = machine("hv_transformer");
    public static final Supplier<Block> EV_TRANSFORMER           = machine("ev_transformer");

    // =================================================================
    // 十、杂项机器
    // =================================================================

    public static final Supplier<Block> PLAYER_DETECTOR          = machine("player_detector");
    public static final Supplier<Block> ELEVATOR                 = machine("elevator");
    public static final Supplier<Block> CHARGE_O_MAT             = machine("charge_o_mat");

    // =================================================================
    // 十一、太阳能板（6 个等级）
    // =================================================================

    public static final Supplier<Block> BASIC_SOLAR_PANEL        = machine("basic_solar_panel");
    public static final Supplier<Block> ADVANCED_SOLAR_PANEL     = machine("advanced_solar_panel");
    public static final Supplier<Block> INDUSTRIAL_SOLAR_PANEL   = machine("industrial_solar_panel");
    public static final Supplier<Block> ULTIMATE_SOLAR_PANEL     = machine("ultimate_solar_panel");
    public static final Supplier<Block> QUANTUM_SOLAR_PANEL      = machine("quantum_solar_panel");
    public static final Supplier<Block> CREATIVE_SOLAR_PANEL     = machine("creative_solar_panel");

    // =================================================================
    // 注册辅助方法
    // =================================================================

    private static Supplier<Block> machine(String name) {
        return register(name, () -> new MachineBlock(
                Block.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(2.0f, 2.0f)));
    }
}
