package info.u_team.useful_backpacks.core;

import java.util.Comparator;
import java.util.Map;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/**
 * Small helpers that replace the used parts of U-Team-Core's TooltipCreator, TagUtil, ColorUtil and
 * ResourceLocationUtil (Apache-2.0, Team UTeam).
 */
public final class CoreUtil {

	private static final Map<Block, DyeColor> WOOL_DYE_COLORS = Map.ofEntries( //
			Map.entry(Blocks.WHITE_WOOL, DyeColor.WHITE), //
			Map.entry(Blocks.ORANGE_WOOL, DyeColor.ORANGE), //
			Map.entry(Blocks.MAGENTA_WOOL, DyeColor.MAGENTA), //
			Map.entry(Blocks.LIGHT_BLUE_WOOL, DyeColor.LIGHT_BLUE), //
			Map.entry(Blocks.YELLOW_WOOL, DyeColor.YELLOW), //
			Map.entry(Blocks.LIME_WOOL, DyeColor.LIME), //
			Map.entry(Blocks.PINK_WOOL, DyeColor.PINK), //
			Map.entry(Blocks.GRAY_WOOL, DyeColor.GRAY), //
			Map.entry(Blocks.LIGHT_GRAY_WOOL, DyeColor.LIGHT_GRAY), //
			Map.entry(Blocks.CYAN_WOOL, DyeColor.CYAN), //
			Map.entry(Blocks.PURPLE_WOOL, DyeColor.PURPLE), //
			Map.entry(Blocks.BLUE_WOOL, DyeColor.BLUE), //
			Map.entry(Blocks.BROWN_WOOL, DyeColor.BROWN), //
			Map.entry(Blocks.GREEN_WOOL, DyeColor.GREEN), //
			Map.entry(Blocks.RED_WOOL, DyeColor.RED), //
			Map.entry(Blocks.BLACK_WOOL, DyeColor.BLACK));

	private CoreUtil() {
	}

	// Tooltips

	public static MutableComponent tooltip(Item item, String category, int line, Object... args) {
		return Component.translatable(item.getDescriptionId() + ".tooltip." + withDot(category) + line, args);
	}

	public static MutableComponent tooltip(String modid, String key, String category, int line, Object... args) {
		return Component.translatable("general." + modid + "." + key + ".tooltip." + withDot(category) + line, args);
	}

	private static String withDot(String category) {
		return category.isEmpty() ? category : category + ".";
	}

	// Tags

	public static TagKey<Item> createItemTag(String modid, String name) {
		return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(modid, name));
	}

	// Colors

	public static DyeColor getColorFromWool(Item item) {
		return WOOL_DYE_COLORS.get(Block.byItem(item));
	}

	// Resource locations

	public static Comparator<ResourceLocation> nameSpacedComparator() {
		return Comparator.comparing(ResourceLocation::getNamespace).thenComparing(ResourceLocation::getPath);
	}
}
