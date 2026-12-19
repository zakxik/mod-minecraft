package com.gemcraft.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

/** Parametry narzedzi: rubin ~ troche slabszy od diamentu, szafir ~ lepszy od diamentu. */
public enum GemTier implements Tier {
	RUBY(1100, 8.0f, 3.0f, 12, () -> ModItems.RUBY),
	SAPPHIRE(1900, 9.0f, 4.0f, 15, () -> ModItems.SAPPHIRE);

	private final int uses;
	private final float speed;
	private final float attackBonus;
	private final int enchantability;
	private final Supplier<Item> repairItem;

	GemTier(int uses, float speed, float attackBonus, int enchantability, Supplier<Item> repairItem) {
		this.uses = uses;
		this.speed = speed;
		this.attackBonus = attackBonus;
		this.enchantability = enchantability;
		this.repairItem = repairItem;
	}

	@Override public int getUses() { return uses; }
	@Override public float getSpeed() { return speed; }
	@Override public float getAttackDamageBonus() { return attackBonus; }
	@Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.INCORRECT_FOR_DIAMOND_TOOL; }
	@Override public int getEnchantmentValue() { return enchantability; }
	@Override public Ingredient getRepairIngredient() { return Ingredient.of(repairItem.get()); }
}
