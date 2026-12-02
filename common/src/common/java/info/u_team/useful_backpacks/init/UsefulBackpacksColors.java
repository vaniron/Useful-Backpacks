package info.u_team.useful_backpacks.init;

import info.u_team.useful_backpacks.item.BackpackItem;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.component.DyedItemColor;

public class UsefulBackpacksColors {
	
	public static void register() {
		ColorProviderRegistry.ITEM.register((stack, index) -> {
			return DyedItemColor.getOrDefault(stack, FastColor.ARGB32.opaque(BackpackItem.DEFAULT_COLOR));
		}, UsefulBackpacksItems.SMALL_BACKPACK.get(), UsefulBackpacksItems.MEDIUM_BACKPACK.get(), UsefulBackpacksItems.LARGE_BACKPACK.get());
	}
	
}
