package net.hgtlpbbi.techreborn.init;

import net.hgtlpbbi.techreborn.registry.ItemRegistry;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class TRToolTiers {
    public static final Tier BRONZE = new SimpleTier(
            BlockTags.INCORRECT_FOR_IRON_TOOL, 375, 7.0F, 6F, 6,
            () -> Ingredient.of(ItemRegistry.BRONZE_INGOT.get()));

    public static final Tier RUBY = new SimpleTier(
            BlockTags.INCORRECT_FOR_IRON_TOOL, 750, 6.0F, 5F, 10,
            () -> Ingredient.of(ItemRegistry.RUBY_GEM.get()));

    public static final Tier SAPPHIRE = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1000, 7.0F, 5F, 12,
            () -> Ingredient.of(ItemRegistry.SAPPHIRE_GEM.get()));

    public static final Tier PERIDOT = new SimpleTier(
            BlockTags.INCORRECT_FOR_IRON_TOOL, 750, 7.0F, 5F, 12,
            () -> Ingredient.of(ItemRegistry.PERIDOT_GEM.get()));

    private record SimpleTier(
            TagKey<Block> incorrectBlocksForDrops,
            int uses,
            float speed,
            float attackDamageBonus,
            int enchantmentValue,
            Supplier<Ingredient> repairIngredient
    ) implements Tier {
        @Override
        public int getUses() { return uses; }

        @Override
        public float getSpeed() { return speed; }

        @Override
        public float getAttackDamageBonus() { return attackDamageBonus; }

        @Override
        public TagKey<Block> getIncorrectBlocksForDrops() { return incorrectBlocksForDrops; }

        @Override
        public int getEnchantmentValue() { return enchantmentValue; }

        @Override
        public Ingredient getRepairIngredient() { return repairIngredient.get(); }
    }
}
