package net.hgtlpbbi.techreborn.registry;

import net.hgtlpbbi.techreborn.TechReborn;
import net.hgtlpbbi.techreborn.init.TRArmorMaterials;
import net.hgtlpbbi.techreborn.init.TRToolTiers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class EquipmentRegistry {
    public static final DeferredRegister<Item> EQUIPMENT = DeferredRegister.create(BuiltInRegistries.ITEM, TechReborn.MOD_ID);

    //电池
    public static final Supplier<Item> RED_CELL_BATTERY = simple("red_cell_battery");
    public static final Supplier<Item> LITHIUM_ION_BATTERY = simple("lithium_ion_battery");
    public static final Supplier<Item> ENERGY_CRYSTAL = simple("energy_crystal");
    public static final Supplier<Item> LAPOTRON_CRYSTAL = simple("lapotron_crystal");
    public static final Supplier<Item> LAPOTRONIC_ORB = simple("lapotronic_orb");
    public static final Supplier<Item> LITHIUM_ION_BATPACK = simple("lithium_ion_batpack");
    public static final Supplier<Item> LAPOTRONIC_ORBPACK = simple("lapotronic_orbpack");

    //杂项工具
    public static final Supplier<Item> TREE_TAP = simple("treetap");
    public static final Supplier<Item> WRENCH = simple("wrench");
    public static final Supplier<Item> PAINTING_TOOL = simple("painting_tool");
    public static final Supplier<Item> DEBUG_TOOL = simple("debug_tool");

    //电动工具
    public static final Supplier<Item> BASIC_DRILL = simple("basic_drill");
    public static final Supplier<Item> BASIC_CHAINSAW = simple("basic_chainsaw");
    public static final Supplier<Item> BASIC_JACKHAMMER = simple("basic_jackhammer");
    public static final Supplier<Item> ELECTRIC_TREE_TAP = simple("electric_treetap");
    public static final Supplier<Item> ADVANCED_DRILL = simple("advanced_drill");
    public static final Supplier<Item> ADVANCED_CHAINSAW = simple("advanced_chainsaw");
    public static final Supplier<Item> ADVANCED_JACKHAMMER = simple("advanced_jackhammer");
    public static final Supplier<Item> ROCK_CUTTER = simple("rock_cutter");
    public static final Supplier<Item> INDUSTRIAL_DRILL = simple("industrial_drill");
    public static final Supplier<Item> INDUSTRIAL_CHAINSAW = simple("industrial_chainsaw");
    public static final Supplier<Item> INDUSTRIAL_JACKHAMMER = simple("industrial_jackhammer");
    public static final Supplier<Item> OMNI_TOOL = simple("omni_tool");

    // ====== 纳米套 ======
    public static final Supplier<Item> NANOSABER = simple("nanosaber");
    public static final Supplier<Item> NANO_HELMET = simple("nano_helmet");
    public static final Supplier<Item> NANO_CHESTPLATE = simple("nano_chestplate");
    public static final Supplier<Item> NANO_LEGGINGS = simple("nano_leggings");
    public static final Supplier<Item> NANO_BOOTS = simple("nano_boots");

    // ====== 量子套 ======
    public static final Supplier<Item> QUANTUM_HELMET = simple("quantum_helmet");
    public static final Supplier<Item> QUANTUM_CHESTPLATE = simple("quantum_chestplate");
    public static final Supplier<Item> QUANTUM_LEGGINGS = simple("quantum_leggings");
    public static final Supplier<Item> QUANTUM_BOOTS = simple("quantum_boots");

    // ====== 青铜 ======
    public static final Supplier<Item> BRONZE_SWORD = tool("bronze_sword",
            () -> new SwordItem(TRToolTiers.BRONZE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(TRToolTiers.BRONZE, 0, -2.0F))));
    public static final Supplier<Item> BRONZE_PICKAXE = tool("bronze_pickaxe",
            () -> new PickaxeItem(TRToolTiers.BRONZE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(TRToolTiers.BRONZE, -2, -2.8F))));
    public static final Supplier<Item> BRONZE_AXE = tool("bronze_axe",
            () -> new AxeItem(TRToolTiers.BRONZE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(TRToolTiers.BRONZE, 3.0F, -2.9F))));
    public static final Supplier<Item> BRONZE_SPADE = tool("bronze_spade",
            () -> new ShovelItem(TRToolTiers.BRONZE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(TRToolTiers.BRONZE, -2.0F, -3.0F))));
    public static final Supplier<Item> BRONZE_HOE = tool("bronze_hoe",
            () -> new HoeItem(TRToolTiers.BRONZE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(TRToolTiers.BRONZE, -4, 0.0F))));
    public static final Supplier<Item> BRONZE_HELMET = armor("bronze_helmet", TRArmorMaterials.BRONZE, ArmorItem.Type.HELMET);
    public static final Supplier<Item> BRONZE_CHESTPLATE = armor("bronze_chestplate", TRArmorMaterials.BRONZE, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> BRONZE_LEGGINGS = armor("bronze_leggings", TRArmorMaterials.BRONZE, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> BRONZE_BOOTS = armor("bronze_boots", TRArmorMaterials.BRONZE, ArmorItem.Type.BOOTS);

    //红宝石
    public static final Supplier<Item> RUBY_SWORD = tool("ruby_sword",
            () -> new SwordItem(TRToolTiers.RUBY, new Item.Properties()
                    .attributes(SwordItem.createAttributes(TRToolTiers.RUBY, 0, -2.0F))));
    public static final Supplier<Item> RUBY_PICKAXE = tool("ruby_pickaxe",
            () -> new PickaxeItem(TRToolTiers.RUBY, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(TRToolTiers.RUBY, -2, -2.8F))));
    public static final Supplier<Item> RUBY_AXE = tool("ruby_axe",
            () -> new AxeItem(TRToolTiers.RUBY, new Item.Properties()
                    .attributes(AxeItem.createAttributes(TRToolTiers.RUBY, 3.0F, -2.9F))));
    public static final Supplier<Item> RUBY_SPADE = tool("ruby_spade",
            () -> new ShovelItem(TRToolTiers.RUBY, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(TRToolTiers.RUBY, -2.0F, -3.0F))));
    public static final Supplier<Item> RUBY_HOE = tool("ruby_hoe",
            () -> new HoeItem(TRToolTiers.RUBY, new Item.Properties()
                    .attributes(HoeItem.createAttributes(TRToolTiers.RUBY, -4, 0.0F))));
    public static final Supplier<Item> RUBY_HELMET = armor("ruby_helmet", TRArmorMaterials.RUBY, ArmorItem.Type.HELMET);
    public static final Supplier<Item> RUBY_CHESTPLATE = armor("ruby_chestplate", TRArmorMaterials.RUBY, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> RUBY_LEGGINGS = armor("ruby_leggings", TRArmorMaterials.RUBY, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> RUBY_BOOTS = armor("ruby_boots", TRArmorMaterials.RUBY, ArmorItem.Type.BOOTS);

    // ====== 蓝宝石工具 & 盔甲 ======
    public static final Supplier<Item> SAPPHIRE_SWORD = tool("sapphire_sword",
            () -> new SwordItem(TRToolTiers.SAPPHIRE, new Item.Properties()
                    .attributes(SwordItem.createAttributes(TRToolTiers.SAPPHIRE, 0, -2.0F))));
    public static final Supplier<Item> SAPPHIRE_PICKAXE = tool("sapphire_pickaxe",
            () -> new PickaxeItem(TRToolTiers.SAPPHIRE, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(TRToolTiers.SAPPHIRE, -2, -2.8F))));
    public static final Supplier<Item> SAPPHIRE_AXE = tool("sapphire_axe",
            () -> new AxeItem(TRToolTiers.SAPPHIRE, new Item.Properties()
                    .attributes(AxeItem.createAttributes(TRToolTiers.SAPPHIRE, 3.0F, -2.9F))));
    public static final Supplier<Item> SAPPHIRE_SPADE = tool("sapphire_spade",
            () -> new ShovelItem(TRToolTiers.SAPPHIRE, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(TRToolTiers.SAPPHIRE, -2.0F, -3.0F))));
    public static final Supplier<Item> SAPPHIRE_HOE = tool("sapphire_hoe",
            () -> new HoeItem(TRToolTiers.SAPPHIRE, new Item.Properties()
                    .attributes(HoeItem.createAttributes(TRToolTiers.SAPPHIRE, -4, 0.0F))));
    public static final Supplier<Item> SAPPHIRE_HELMET = armor("sapphire_helmet", TRArmorMaterials.SAPPHIRE, ArmorItem.Type.HELMET);
    public static final Supplier<Item> SAPPHIRE_CHESTPLATE = armor("sapphire_chestplate", TRArmorMaterials.SAPPHIRE, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> SAPPHIRE_LEGGINGS = armor("sapphire_leggings", TRArmorMaterials.SAPPHIRE, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> SAPPHIRE_BOOTS = armor("sapphire_boots", TRArmorMaterials.SAPPHIRE, ArmorItem.Type.BOOTS);

    // ====== 橄榄石 ======
    public static final Supplier<Item> PERIDOT_SWORD = tool("peridot_sword",
            () -> new SwordItem(TRToolTiers.PERIDOT, new Item.Properties()
                    .attributes(SwordItem.createAttributes(TRToolTiers.PERIDOT, 0, -2.0F))));
    public static final Supplier<Item> PERIDOT_PICKAXE = tool("peridot_pickaxe",
            () -> new PickaxeItem(TRToolTiers.PERIDOT, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(TRToolTiers.PERIDOT, -2, -2.8F))));
    public static final Supplier<Item> PERIDOT_AXE = tool("peridot_axe",
            () -> new AxeItem(TRToolTiers.PERIDOT, new Item.Properties()
                    .attributes(AxeItem.createAttributes(TRToolTiers.PERIDOT, 3.0F, -2.9F))));
    public static final Supplier<Item> PERIDOT_SPADE = tool("peridot_spade",
            () -> new ShovelItem(TRToolTiers.PERIDOT, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(TRToolTiers.PERIDOT, -2.0F, -3.0F))));
    public static final Supplier<Item> PERIDOT_HOE = tool("peridot_hoe",
            () -> new HoeItem(TRToolTiers.PERIDOT, new Item.Properties()
                    .attributes(HoeItem.createAttributes(TRToolTiers.PERIDOT, -4, 0.0F))));
    public static final Supplier<Item> PERIDOT_HELMET = armor("peridot_helmet", TRArmorMaterials.PERIDOT, ArmorItem.Type.HELMET);
    public static final Supplier<Item> PERIDOT_CHESTPLATE = armor("peridot_chestplate", TRArmorMaterials.PERIDOT, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> PERIDOT_LEGGINGS = armor("peridot_leggings", TRArmorMaterials.PERIDOT, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> PERIDOT_BOOTS = armor("peridot_boots", TRArmorMaterials.PERIDOT, ArmorItem.Type.BOOTS);

    // ====== 银盔甲 ======
    public static final Supplier<Item> SILVER_HELMET = armor("silver_helmet", TRArmorMaterials.SILVER, ArmorItem.Type.HELMET);
    public static final Supplier<Item> SILVER_CHESTPLATE = armor("silver_chestplate", TRArmorMaterials.SILVER, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> SILVER_LEGGINGS = armor("silver_leggings", TRArmorMaterials.SILVER, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> SILVER_BOOTS = armor("silver_boots", TRArmorMaterials.SILVER, ArmorItem.Type.BOOTS);

    // ====== 钢盔甲 ======
    public static final Supplier<Item> STEEL_HELMET = armor("steel_helmet", TRArmorMaterials.STEEL, ArmorItem.Type.HELMET);
    public static final Supplier<Item> STEEL_CHESTPLATE = armor("steel_chestplate", TRArmorMaterials.STEEL, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> STEEL_LEGGINGS = armor("steel_leggings", TRArmorMaterials.STEEL, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> STEEL_BOOTS = armor("steel_boots", TRArmorMaterials.STEEL, ArmorItem.Type.BOOTS);

    // ====== 其他 ======
    public static final Supplier<Item> CLOAKING_DEVICE = simple("cloaking_device");
    public static final Supplier<Item> FREQUENCY_TRANSMITTER = simple("frequency_transmitter");
    public static final Supplier<Item> GPS = simple("gps");
    public static final Supplier<Item> CELL = simple("cell");

    // ====== HELPERS ======
    private static Supplier<Item> simple(String name) {
        return EQUIPMENT.register(name, () -> new Item(new Item.Properties()));
    }

    private static Supplier<Item> tool(String name, Supplier<Item> supplier) {
        return EQUIPMENT.register(name, supplier);
    }

    private static Supplier<Item> armor(String name, net.minecraft.core.Holder<ArmorMaterial> material, ArmorItem.Type type) {
        return EQUIPMENT.register(name, () -> new ArmorItem(material, type, new Item.Properties()));
    }
}
