package com.gemcraft.item;

import com.gemcraft.GemCraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class GemArmor {
	// obrona: helm, napiersnik, spodnie, buty
	public static final Holder<ArmorMaterial> RUBY = register("ruby", 3, 7, 5, 3, 12, 1.0f, () -> Ingredient.of(ModItems.RUBY));
	public static final Holder<ArmorMaterial> SAPPHIRE = register("sapphire", 3, 8, 6, 3, 15, 2.5f, () -> Ingredient.of(ModItems.SAPPHIRE));

	private static Holder<ArmorMaterial> register(String name, int helmet, int chest, int legs, int boots,
												   int enchantability, float toughness, Supplier<Ingredient> repair) {
		Map<ArmorItem.Type, Integer> defense = Map.of(
				ArmorItem.Type.HELMET, helmet,
				ArmorItem.Type.CHESTPLATE, chest,
				ArmorItem.Type.LEGGINGS, legs,
				ArmorItem.Type.BOOTS, boots);
		// Tekstury: assets/gemcraft/textures/models/armor/<name>_layer_1.png i _layer_2.png
		List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(GemCraft.id(name)));
		ArmorMaterial material = new ArmorMaterial(defense, enchantability, SoundEvents.ARMOR_EQUIP_DIAMOND,
				repair, layers, toughness, 0.0f);
		return Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, GemCraft.id(name), material);
	}
}
