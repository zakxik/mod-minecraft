package com.gemcraft;

import com.gemcraft.block.ModBlocks;
import com.gemcraft.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class GemCraft implements ModInitializer {
	public static final String MOD_ID = "gemcraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.init();
		ModItems.init();

		CreativeModeTab tab = FabricItemGroup.builder()
				.title(Component.translatable("itemGroup.gemcraft"))
				.icon(() -> new ItemStack(ModItems.RUBY))
				.displayItems((params, output) -> {
					ModBlocks.ITEMS.forEach(i -> output.accept(i));
					ModItems.ALL.forEach(i -> output.accept(i));
				})
				.build();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("main"), tab);

		// Generowanie rud w Overworldzie. Definicje w data/gemcraft/worldgen/.
		for (String feature : List.of("ore_ruby", "ore_sapphire")) {
			BiomeModifications.addFeature(
					BiomeSelectors.foundInOverworld(),
					GenerationStep.Decoration.UNDERGROUND_ORES,
					ResourceKey.create(Registries.PLACED_FEATURE, id(feature)));
		}
		LOGGER.info("GemCraft zaladowany!");
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
