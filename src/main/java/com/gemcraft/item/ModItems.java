package com.gemcraft.item;

import com.gemcraft.GemCraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.*;

import java.util.ArrayList;
import java.util.List;

public final class ModItems {
	public static final List<Item> ALL = new ArrayList<>();

	public static final Item RUBY = register("ruby", new Item(new Item.Properties()));
	public static final Item SAPPHIRE = register("sapphire", new Item(new Item.Properties()));

	static {
		toolSet("ruby", GemTier.RUBY, GemArmor.RUBY, 30);
		toolSet("sapphire", GemTier.SAPPHIRE, GemArmor.SAPPHIRE, 38);
	}

	private static void toolSet(String n, GemTier t, Holder<ArmorMaterial> armor, int durabilityMultiplier) {
		register(n + "_sword", new SwordItem(t, new Item.Properties().attributes(SwordItem.createAttributes(t, 3, -2.4f))));
		register(n + "_pickaxe", new PickaxeItem(t, new Item.Properties().attributes(PickaxeItem.createAttributes(t, 1.0f, -2.8f))));
		register(n + "_axe", new AxeItem(t, new Item.Properties().attributes(AxeItem.createAttributes(t, 5.0f, -3.0f))));
		register(n + "_shovel", new ShovelItem(t, new Item.Properties().attributes(ShovelItem.createAttributes(t, 1.5f, -3.0f))));
		register(n + "_hoe", new HoeItem(t, new Item.Properties().attributes(HoeItem.createAttributes(t, -1.0f, 0.0f))));

		piece(n + "_helmet", armor, ArmorItem.Type.HELMET, durabilityMultiplier);
		piece(n + "_chestplate", armor, ArmorItem.Type.CHESTPLATE, durabilityMultiplier);
		piece(n + "_leggings", armor, ArmorItem.Type.LEGGINGS, durabilityMultiplier);
		piece(n + "_boots", armor, ArmorItem.Type.BOOTS, durabilityMultiplier);
	}

	private static void piece(String name, Holder<ArmorMaterial> armor, ArmorItem.Type type, int mult) {
		register(name, new ArmorItem(armor, type, new Item.Properties().durability(type.getDurability(mult))));
	}

	private static Item register(String name, Item item) {
		Registry.register(BuiltInRegistries.ITEM, GemCraft.id(name), item);
		ALL.add(item);
		return item;
	}

	public static void init() {
		// Wywolanie wymusza zaladowanie klasy i rejestracje przedmiotow.
	}
}
