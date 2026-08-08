package net.hgtlpbbi.techreborn.registry;

import net.hgtlpbbi.techreborn.TechReborn;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, TechReborn.MOD_ID);

    // ====== 锭 ======
    public static final Map<String, Supplier<Item>> INGOTS = new HashMap<>();
    public static final Supplier<Item> ADVANCED_ALLOY_INGOT = ingot("advanced_alloy");
    public static final Supplier<Item> ALUMINUM_INGOT = ingot("aluminum");
    public static final Supplier<Item> BRASS_INGOT = ingot("brass");
    public static final Supplier<Item> BRONZE_INGOT = ingot("bronze");
    public static final Supplier<Item> CHROME_INGOT = ingot("chrome");
    public static final Supplier<Item> ELECTRUM_INGOT = ingot("electrum");
    public static final Supplier<Item> HOT_TUNGSTENSTEEL_INGOT = ingot("hot_tungstensteel");
    public static final Supplier<Item> INVAR_INGOT = ingot("invar");
    public static final Supplier<Item> IRIDIUM_ALLOY_INGOT = ingot("iridium_alloy");
    public static final Supplier<Item> IRIDIUM_INGOT = ingot("iridium");
    public static final Supplier<Item> LEAD_INGOT = ingot("lead");
    public static final Supplier<Item> MIXED_METAL_INGOT = ingot("mixed_metal");
    public static final Supplier<Item> NICKEL_INGOT = ingot("nickel");
    public static final Supplier<Item> PLATINUM_INGOT = ingot("platinum");
    public static final Supplier<Item> REFINED_IRON_INGOT = ingot("refined_iron");
    public static final Supplier<Item> SILVER_INGOT = ingot("silver");
    public static final Supplier<Item> STEEL_INGOT = ingot("steel");
    public static final Supplier<Item> TIN_INGOT = ingot("tin");
    public static final Supplier<Item> TITANIUM_INGOT = ingot("titanium");
    public static final Supplier<Item> TUNGSTEN_INGOT = ingot("tungsten");
    public static final Supplier<Item> TUNGSTENSTEEL_INGOT = ingot("tungstensteel");
    public static final Supplier<Item> ZINC_INGOT = ingot("zinc");

    // ====== 粒 ======
    public static final Supplier<Item> ALUMINUM_NUGGET = nugget("aluminum");
    public static final Supplier<Item> BRASS_NUGGET = nugget("brass");
    public static final Supplier<Item> BRONZE_NUGGET = nugget("bronze");
    public static final Supplier<Item> CHROME_NUGGET = nugget("chrome");
    public static final Supplier<Item> COPPER_NUGGET = nugget("copper");
    public static final Supplier<Item> DIAMOND_NUGGET = nugget("diamond");
    public static final Supplier<Item> ELECTRUM_NUGGET = nugget("electrum");
    public static final Supplier<Item> EMERALD_NUGGET = nugget("emerald");
    public static final Supplier<Item> HOT_TUNGSTENSTEEL_NUGGET = nugget("hot_tungstensteel");
    public static final Supplier<Item> INVAR_NUGGET = nugget("invar");
    public static final Supplier<Item> IRIDIUM_NUGGET = nugget("iridium");
    public static final Supplier<Item> LEAD_NUGGET = nugget("lead");
    public static final Supplier<Item> NETHERITE_NUGGET = nugget("netherite");
    public static final Supplier<Item> NICKEL_NUGGET = nugget("nickel");
    public static final Supplier<Item> PLATINUM_NUGGET = nugget("platinum");
    public static final Supplier<Item> REFINED_IRON_NUGGET = nugget("refined_iron");
    public static final Supplier<Item> SILVER_NUGGET = nugget("silver");
    public static final Supplier<Item> STEEL_NUGGET = nugget("steel");
    public static final Supplier<Item> TIN_NUGGET = nugget("tin");
    public static final Supplier<Item> TITANIUM_NUGGET = nugget("titanium");
    public static final Supplier<Item> TUNGSTEN_NUGGET = nugget("tungsten");
    public static final Supplier<Item> TUNGSTENSTEEL_NUGGET = nugget("tungstensteel");
    public static final Supplier<Item> ZINC_NUGGET = nugget("zinc");

    // ====== 宝石 ======
    public static final Supplier<Item> PERIDOT_GEM = gem("peridot");
    public static final Supplier<Item> RED_GARNET_GEM = gem("red_garnet");
    public static final Supplier<Item> RUBY_GEM = gem("ruby");
    public static final Supplier<Item> SAPPHIRE_GEM = gem("sapphire");
    public static final Supplier<Item> YELLOW_GARNET_GEM = gem("yellow_garnet");

    // ====== 粉 ======
    public static final Supplier<Item> ALMANDINE_DUST = dust("almandine");
    public static final Supplier<Item> ALUMINUM_DUST = dust("aluminum");
    public static final Supplier<Item> AMETHYST_DUST = dust("amethyst");
    public static final Supplier<Item> ANDESITE_DUST = dust("andesite");
    public static final Supplier<Item> ANDRADITE_DUST = dust("andradite");
    public static final Supplier<Item> ASHES_DUST = dust("ashes");
    public static final Supplier<Item> BASALT_DUST = dust("basalt");
    public static final Supplier<Item> BAUXITE_DUST = dust("bauxite");
    public static final Supplier<Item> BRASS_DUST = dust("brass");
    public static final Supplier<Item> BRONZE_DUST = dust("bronze");
    public static final Supplier<Item> CALCITE_DUST = dust("calcite");
    public static final Supplier<Item> CHARCOAL_DUST = dust("charcoal");
    public static final Supplier<Item> CHROME_DUST = dust("chrome");
    public static final Supplier<Item> CINNABAR_DUST = dust("cinnabar");
    public static final Supplier<Item> CLAY_DUST = dust("clay");
    public static final Supplier<Item> COAL_DUST = dust("coal");
    public static final Supplier<Item> DARK_ASHES_DUST = dust("dark_ashes");
    public static final Supplier<Item> DIAMOND_DUST = dust("diamond");
    public static final Supplier<Item> DIORITE_DUST = dust("diorite");
    public static final Supplier<Item> ELECTRUM_DUST = dust("electrum");
    public static final Supplier<Item> EMERALD_DUST = dust("emerald");
    public static final Supplier<Item> ENDER_EYE_DUST = dust("ender_eye");
    public static final Supplier<Item> ENDER_PEARL_DUST = dust("ender_pearl");
    public static final Supplier<Item> ENDSTONE_DUST = dust("endstone");
    public static final Supplier<Item> FLINT_DUST = dust("flint");
    public static final Supplier<Item> GALENA_DUST = dust("galena");
    public static final Supplier<Item> GRANITE_DUST = dust("granite");
    public static final Supplier<Item> GROSSULAR_DUST = dust("grossular");
    public static final Supplier<Item> INVAR_DUST = dust("invar");
    public static final Supplier<Item> LAZURITE_DUST = dust("lazurite");
    public static final Supplier<Item> MAGNESIUM_DUST = dust("magnesium");
    public static final Supplier<Item> MANGANESE_DUST = dust("manganese");
    public static final Supplier<Item> MARBLE_DUST = dust("marble");
    public static final Supplier<Item> NETHERRACK_DUST = dust("netherrack");
    public static final Supplier<Item> NICKEL_DUST = dust("nickel");
    public static final Supplier<Item> OBSIDIAN_DUST = dust("obsidian");
    public static final Supplier<Item> OLIVINE_DUST = dust("olivine");
    public static final Supplier<Item> PERIDOT_DUST = dust("peridot");
    public static final Supplier<Item> PHOSPHOROUS_DUST = dust("phosphorous");
    public static final Supplier<Item> PLATINUM_DUST = dust("platinum");
    public static final Supplier<Item> PYRITE_DUST = dust("pyrite");
    public static final Supplier<Item> PYROPE_DUST = dust("pyrope");
    public static final Supplier<Item> QUARTZ_DUST = dust("quartz");
    public static final Supplier<Item> RED_GARNET_DUST = dust("red_garnet");
    public static final Supplier<Item> RUBY_DUST = dust("ruby");
    public static final Supplier<Item> SALTPETER_DUST = dust("saltpeter");
    public static final Supplier<Item> SAPPHIRE_DUST = dust("sapphire");
    public static final Supplier<Item> SAW_DUST = dust("saw");
    public static final Supplier<Item> SODALITE_DUST = dust("sodalite");
    public static final Supplier<Item> SPESSARTINE_DUST = dust("spessartine");
    public static final Supplier<Item> SPHALERITE_DUST = dust("sphalerite");
    public static final Supplier<Item> STEEL_DUST = dust("steel");
    public static final Supplier<Item> SULFUR_DUST = dust("sulfur");
    public static final Supplier<Item> TITANIUM_DUST = dust("titanium");
    public static final Supplier<Item> UVAROVITE_DUST = dust("uvarovite");
    public static final Supplier<Item> YELLOW_GARNET_DUST = dust("yellow_garnet");
    public static final Supplier<Item> ZINC_DUST = dust("zinc");

    // ====== 粗矿 ======
    public static final Supplier<Item> RAW_IRIDIUM = raw("iridium");
    public static final Supplier<Item> RAW_LEAD = raw("lead");
    public static final Supplier<Item> RAW_SILVER = raw("silver");
    public static final Supplier<Item> RAW_TIN = raw("tin");
    public static final Supplier<Item> RAW_TUNGSTEN = raw("tungsten");

    // ====== 小粉 ======
    public static final Supplier<Item> ALMANDINE_SMALL_DUST = smallDust("almandine");
    public static final Supplier<Item> ANDESITE_SMALL_DUST = smallDust("andesite");
    public static final Supplier<Item> ANDRADITE_SMALL_DUST = smallDust("andradite");
    public static final Supplier<Item> ASHES_SMALL_DUST = smallDust("ashes");
    public static final Supplier<Item> BASALT_SMALL_DUST = smallDust("basalt");
    public static final Supplier<Item> BAUXITE_SMALL_DUST = smallDust("bauxite");
    public static final Supplier<Item> CALCITE_SMALL_DUST = smallDust("calcite");
    public static final Supplier<Item> CHARCOAL_SMALL_DUST = smallDust("charcoal");
    public static final Supplier<Item> CHROME_SMALL_DUST = smallDust("chrome");
    public static final Supplier<Item> CINNABAR_SMALL_DUST = smallDust("cinnabar");
    public static final Supplier<Item> CLAY_SMALL_DUST = smallDust("clay");
    public static final Supplier<Item> COAL_SMALL_DUST = smallDust("coal");
    public static final Supplier<Item> DARK_ASHES_SMALL_DUST = smallDust("dark_ashes");
    public static final Supplier<Item> DIAMOND_SMALL_DUST = smallDust("diamond");
    public static final Supplier<Item> DIORITE_SMALL_DUST = smallDust("diorite");
    public static final Supplier<Item> ELECTRUM_SMALL_DUST = smallDust("electrum");
    public static final Supplier<Item> EMERALD_SMALL_DUST = smallDust("emerald");
    public static final Supplier<Item> ENDER_EYE_SMALL_DUST = smallDust("ender_eye");
    public static final Supplier<Item> ENDER_PEARL_SMALL_DUST = smallDust("ender_pearl");
    public static final Supplier<Item> ENDSTONE_SMALL_DUST = smallDust("endstone");
    public static final Supplier<Item> FLINT_SMALL_DUST = smallDust("flint");
    public static final Supplier<Item> GALENA_SMALL_DUST = smallDust("galena");
    public static final Supplier<Item> GLOWSTONE_SMALL_DUST = smallDust("glowstone");
    public static final Supplier<Item> GRANITE_SMALL_DUST = smallDust("granite");
    public static final Supplier<Item> GROSSULAR_SMALL_DUST = smallDust("grossular");
    public static final Supplier<Item> INVAR_SMALL_DUST = smallDust("invar");
    public static final Supplier<Item> LAZURITE_SMALL_DUST = smallDust("lazurite");
    public static final Supplier<Item> MAGNESIUM_SMALL_DUST = smallDust("magnesium");
    public static final Supplier<Item> MANGANESE_SMALL_DUST = smallDust("manganese");
    public static final Supplier<Item> MARBLE_SMALL_DUST = smallDust("marble");
    public static final Supplier<Item> NETHERRACK_SMALL_DUST = smallDust("netherrack");
    public static final Supplier<Item> NICKEL_SMALL_DUST = smallDust("nickel");
    public static final Supplier<Item> OBSIDIAN_SMALL_DUST = smallDust("obsidian");
    public static final Supplier<Item> OLIVINE_SMALL_DUST = smallDust("olivine");
    public static final Supplier<Item> PERIDOT_SMALL_DUST = smallDust("peridot");
    public static final Supplier<Item> PHOSPHOROUS_SMALL_DUST = smallDust("phosphorous");
    public static final Supplier<Item> PLATINUM_SMALL_DUST = smallDust("platinum");
    public static final Supplier<Item> PYRITE_SMALL_DUST = smallDust("pyrite");
    public static final Supplier<Item> PYROPE_SMALL_DUST = smallDust("pyrope");
    public static final Supplier<Item> QUARTZ_SMALL_DUST = smallDust("quartz");
    public static final Supplier<Item> REDSTONE_SMALL_DUST = smallDust("redstone");
    public static final Supplier<Item> RED_GARNET_SMALL_DUST = smallDust("red_garnet");
    public static final Supplier<Item> RUBY_SMALL_DUST = smallDust("ruby");
    public static final Supplier<Item> SALTPETER_SMALL_DUST = smallDust("saltpeter");
    public static final Supplier<Item> SAPPHIRE_SMALL_DUST = smallDust("sapphire");
    public static final Supplier<Item> SAW_SMALL_DUST = smallDust("saw");
    public static final Supplier<Item> SODALITE_SMALL_DUST = smallDust("sodalite");
    public static final Supplier<Item> SPESSARTINE_SMALL_DUST = smallDust("spessartine");
    public static final Supplier<Item> SPHALERITE_SMALL_DUST = smallDust("sphalerite");
    public static final Supplier<Item> STEEL_SMALL_DUST = smallDust("steel");
    public static final Supplier<Item> SULFUR_SMALL_DUST = smallDust("sulfur");
    public static final Supplier<Item> TITANIUM_SMALL_DUST = smallDust("titanium");
    public static final Supplier<Item> TUNGSTEN_SMALL_DUST = smallDust("tungsten");
    public static final Supplier<Item> UVAROVITE_SMALL_DUST = smallDust("uvarovite");
    public static final Supplier<Item> YELLOW_GARNET_SMALL_DUST = smallDust("yellow_garnet");
    public static final Supplier<Item> ZINC_SMALL_DUST = smallDust("zinc");

    // ====== 板 ======
    public static final Supplier<Item> ADVANCED_ALLOY_PLATE = plate("advanced_alloy");
    public static final Supplier<Item> ALUMINUM_PLATE = plate("aluminum");
    public static final Supplier<Item> BRASS_PLATE = plate("brass");
    public static final Supplier<Item> BRONZE_PLATE = plate("bronze");
    public static final Supplier<Item> CARBON_PLATE = plate("carbon");
    public static final Supplier<Item> CHROME_PLATE = plate("chrome");
    public static final Supplier<Item> COAL_PLATE = plate("coal");
    public static final Supplier<Item> COPPER_PLATE = plate("copper");
    public static final Supplier<Item> DIAMOND_PLATE = plate("diamond");
    public static final Supplier<Item> ELECTRUM_PLATE = plate("electrum");
    public static final Supplier<Item> EMERALD_PLATE = plate("emerald");
    public static final Supplier<Item> GOLD_PLATE = plate("gold");
    public static final Supplier<Item> INVAR_PLATE = plate("invar");
    public static final Supplier<Item> IRIDIUM_ALLOY_PLATE = plate("iridium_alloy");
    public static final Supplier<Item> IRIDIUM_PLATE = plate("iridium");
    public static final Supplier<Item> IRON_PLATE = plate("iron");
    public static final Supplier<Item> LAPIS_PLATE = plate("lapis");
    public static final Supplier<Item> LAZURITE_PLATE = plate("lazurite");
    public static final Supplier<Item> LEAD_PLATE = plate("lead");
    public static final Supplier<Item> MAGNALIUM_PLATE = plate("magnalium");
    public static final Supplier<Item> NICKEL_PLATE = plate("nickel");
    public static final Supplier<Item> OBSIDIAN_PLATE = plate("obsidian");
    public static final Supplier<Item> PERIDOT_PLATE = plate("peridot");
    public static final Supplier<Item> PLATINUM_PLATE = plate("platinum");
    public static final Supplier<Item> QUARTZ_PLATE = plate("quartz");
    public static final Supplier<Item> RED_GARNET_PLATE = plate("red_garnet");
    public static final Supplier<Item> REDSTONE_PLATE = plate("redstone");
    public static final Supplier<Item> REFINED_IRON_PLATE = plate("refined_iron");
    public static final Supplier<Item> RUBY_PLATE = plate("ruby");
    public static final Supplier<Item> SAPPHIRE_PLATE = plate("sapphire");
    public static final Supplier<Item> SILICON_PLATE = plate("silicon");
    public static final Supplier<Item> SILVER_PLATE = plate("silver");
    public static final Supplier<Item> STEEL_PLATE = plate("steel");
    public static final Supplier<Item> TIN_PLATE = plate("tin");
    public static final Supplier<Item> TITANIUM_PLATE = plate("titanium");
    public static final Supplier<Item> TUNGSTEN_PLATE = plate("tungsten");
    public static final Supplier<Item> TUNGSTENSTEEL_PLATE = plate("tungstensteel");
    public static final Supplier<Item> WOOD_PLATE = plate("wood");
    public static final Supplier<Item> YELLOW_GARNET_PLATE = plate("yellow_garnet");
    public static final Supplier<Item> ZINC_PLATE = plate("zinc");

    // ====== 零件 ======
    public static final Supplier<Item> CARBON_FIBER = part("carbon_fiber");
    public static final Supplier<Item> CARBON_MESH = part("carbon_mesh");
    public static final Supplier<Item> ELECTRONIC_CIRCUIT = part("electronic_circuit");
    public static final Supplier<Item> ADVANCED_CIRCUIT = part("advanced_circuit");
    public static final Supplier<Item> INDUSTRIAL_CIRCUIT = part("industrial_circuit");
    public static final Supplier<Item> MACHINE_PARTS = part("machine_parts");
    public static final Supplier<Item> BASIC_DISPLAY = part("basic_display");
    public static final Supplier<Item> DIGITAL_DISPLAY = part("digital_display");
    public static final Supplier<Item> DATA_STORAGE_CORE = part("data_storage_core");
    public static final Supplier<Item> DATA_STORAGE_CHIP = part("data_storage_chip");
    public static final Supplier<Item> ENERGY_FLOW_CHIP = part("energy_flow_chip");
    public static final Supplier<Item> SUPERCONDUCTOR = part("superconductor");
    public static final Supplier<Item> DIAMOND_SAW_BLADE = part("diamond_saw_blade");
    public static final Supplier<Item> DIAMOND_GRINDING_HEAD = part("diamond_grinding_head");
    public static final Supplier<Item> TUNGSTEN_GRINDING_HEAD = part("tungsten_grinding_head");
    public static final Supplier<Item> CUPRONICKEL_HEATING_COIL = part("cupronickel_heating_coil");
    public static final Supplier<Item> KANTHAL_HEATING_COIL = part("kanthal_heating_coil");
    public static final Supplier<Item> NICHROME_HEATING_COIL = part("nichrome_heating_coil");
    public static final Supplier<Item> NEUTRON_REFLECTOR = part("neutron_reflector");
    public static final Supplier<Item> THICK_NEUTRON_REFLECTOR = part("thick_neutron_reflector");
    public static final Supplier<Item> IRIDIUM_NEUTRON_REFLECTOR = part("iridium_neutron_reflector");
    public static final Supplier<Item> WATER_COOLANT_CELL_10K = part("water_coolant_cell_10k");
    public static final Supplier<Item> WATER_COOLANT_CELL_30K = part("water_coolant_cell_30k");
    public static final Supplier<Item> WATER_COOLANT_CELL_60K = part("water_coolant_cell_60k");
    public static final Supplier<Item> HELIUM_COOLANT_CELL_60K = part("helium_coolant_cell_60k");
    public static final Supplier<Item> HELIUM_COOLANT_CELL_180K = part("helium_coolant_cell_180k");
    public static final Supplier<Item> HELIUM_COOLANT_CELL_360K = part("helium_coolant_cell_360k");
    public static final Supplier<Item> NAK_COOLANT_CELL_60K = part("nak_coolant_cell_60k");
    public static final Supplier<Item> NAK_COOLANT_CELL_180K = part("nak_coolant_cell_180k");
    public static final Supplier<Item> NAK_COOLANT_CELL_360K = part("nak_coolant_cell_360k");
    public static final Supplier<Item> RUBBER = part("rubber");
    public static final Supplier<Item> SAP = part("sap");
    public static final Supplier<Item> SCRAP = part("scrap");
    public static final Supplier<Item> UU_MATTER = part("uu_matter");
    public static final Supplier<Item> PLANTBALL = part("plantball");
    public static final Supplier<Item> COMPRESSED_PLANTBALL = part("compressed_plantball");
    public static final Supplier<Item> SPONGE_PIECE = part("sponge_piece");
    public static final Supplier<Item> TEMPLATE_TEMPLATE = part("template_template");
    public static final Supplier<Item> SYNTHETIC_REDSTONE_CRYSTAL = part("synthetic_redstone_crystal");

    // ====== 机器升级 ======
    public static final Supplier<Item> OVERCLOCKER_UPGRADE = upgrade("overclocker");
    public static final Supplier<Item> TRANSFORMER_UPGRADE = upgrade("transformer");
    public static final Supplier<Item> ENERGY_STORAGE_UPGRADE = upgrade("energy_storage");
    public static final Supplier<Item> SUPERCONDUCTOR_UPGRADE = upgrade("superconductor");
    public static final Supplier<Item> MUFFLER_UPGRADE = upgrade("muffler");

    // ====== 其他玩意儿 ======
    public static final Supplier<Item> SCRAP_BOX = other("scrap_box");
    public static final Supplier<Item> MANUAL = other("manual");

    // ====== 批发 ======
    private static Supplier<Item> ingot(String name) {
        Supplier<Item> item = ITEMS.register(name + "_ingot", () -> new Item(new Item.Properties()));
        INGOTS.put(name, item);
        return item;
    }

    private static Supplier<Item> nugget(String name) {
        return ITEMS.register(name + "_nugget", () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> gem(String name) {
        return ITEMS.register(name + "_gem", () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> dust(String name) {
        return ITEMS.register(name + "_dust", () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> raw(String name) {
        return ITEMS.register("raw_" + name, () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> smallDust(String name) {
        return ITEMS.register(name + "_small_dust", () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> plate(String name) {
        return ITEMS.register(name + "_plate", () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> part(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> upgrade(String name) {
        return ITEMS.register(name + "_upgrade", () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> other(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }
}
