package net.hgtlpbbi.techreborn.init;

import net.hgtlpbbi.techreborn.TechReborn;
import net.hgtlpbbi.techreborn.registry.ItemRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class TRArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, TechReborn.MOD_ID);

    public static final Holder<ArmorMaterial> BRONZE = register("bronze",
            new int[]{3, 6, 5, 2, 0}, 8, SoundEvents.ARMOR_EQUIP_IRON, 0, 0.1F,
            () -> Ingredient.of(ItemRegistry.BRONZE_INGOT.get()));

    public static final Holder<ArmorMaterial> SILVER = register("silver",
            new int[]{1, 3, 5, 2, 0}, 15, SoundEvents.ARMOR_EQUIP_GOLD, 0, 0,
            () -> Ingredient.of(ItemRegistry.SILVER_INGOT.get()));

    public static final Holder<ArmorMaterial> STEEL = register("steel",
            new int[]{3, 5, 6, 2, 0}, 5, SoundEvents.ARMOR_EQUIP_IRON, 1.75F, 0.1F,
            () -> Ingredient.of(ItemRegistry.STEEL_INGOT.get()));

    public static final Holder<ArmorMaterial> RUBY = register("ruby",
            new int[]{2, 5, 7, 2, 0}, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, 0, 0,
            () -> Ingredient.of(ItemRegistry.RUBY_GEM.get()));

    public static final Holder<ArmorMaterial> SAPPHIRE = register("sapphire",
            new int[]{4, 4, 4, 4, 0}, 8, SoundEvents.ARMOR_EQUIP_DIAMOND, 0, 0,
            () -> Ingredient.of(ItemRegistry.SAPPHIRE_GEM.get()));

    public static final Holder<ArmorMaterial> PERIDOT = register("peridot",
            new int[]{3, 3, 8, 2, 0}, 16, SoundEvents.ARMOR_EQUIP_DIAMOND, 0, 0,
            () -> Ingredient.of(ItemRegistry.PERIDOT_GEM.get()));

    private static Holder<ArmorMaterial> register(String name, int[] protection,
                                                   int enchantability, Holder<SoundEvent> sound,
                                                   float toughness, float knockbackResistance,
                                                   Supplier<Ingredient> repairIngredient) {
        return ARMOR_MATERIALS.register(name, () -> {
            EnumMap<ArmorItem.Type, Integer> map = new EnumMap<>(ArmorItem.Type.class);
            for (ArmorItem.Type type : ArmorItem.Type.values()) {
                map.put(type, protection[type.ordinal()]);
            }
            return new ArmorMaterial(map, enchantability, sound, repairIngredient,
                    List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(TechReborn.MOD_ID, name))),
                    toughness, knockbackResistance);
        });
    }
}
