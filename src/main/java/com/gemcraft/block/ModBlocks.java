package com.gemcraft.block;

import com.gemcraft.GemCraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.ArrayList;
import java.util.List;

public final class ModBlocks {
	public static final List<Item> ITEMS = new ArrayList<>();

	public static final Block RUBY_ORE = ore("ruby_ore", Blocks.DIAMOND_ORE);
	public static final Block DEEPSLATE_RUBY_ORE = ore("deepslate_ruby_ore", Blocks.DEEPSLATE_DIAMOND_ORE);
	public static final Block SAPPHIRE_ORE = ore("sapphire_ore", Blocks.DIAMOND_ORE);
	public static final Block DEEPSLATE_SAPPHIRE_ORE = ore("deepslate_sapphire_ore", Blocks.DEEPSLATE_DIAMOND_ORE);

	private static Block ore(String name, Block copyFrom) {
		Block block = Registry.register(BuiltInRegistries.BLOCK, GemCraft.id(name),
				new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(copyFrom)));
		ITEMS.add(Registry.register(BuiltInRegistries.ITEM, GemCraft.id(name),
				new BlockItem(block, new Item.Properties())));
		return block;
	}

	public static void init() {
		// Wywolanie wymusza zaladowanie klasy i rejestracje blokow.
	}
}
