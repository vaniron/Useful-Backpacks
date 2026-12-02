package info.u_team.useful_backpacks.init;

import java.util.List;

import info.u_team.useful_backpacks.UsefulBackpacksReference;
import info.u_team.useful_backpacks.core.CommonRegister;
import info.u_team.useful_backpacks.core.RegistryEntry;
import info.u_team.useful_backpacks.item.BackpackItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;

public class UsefulBackpacksCreativeTabs {
	
	public static final CommonRegister<CreativeModeTab> CREATIVE_MODE_TABS = CommonRegister.create(Registries.CREATIVE_MODE_TAB, UsefulBackpacksReference.MODID);
	
	public static final RegistryEntry<CreativeModeTab> TAB = CREATIVE_MODE_TABS.register("tab", () -> FabricItemGroup.builder() //
			.icon(() -> new ItemStack(UsefulBackpacksItems.SMALL_BACKPACK.get())) //
			.title(Component.translatable("creativetabs.usefulbackpacks.tab")) //
			.displayItems((parameters, output) -> {
				UsefulBackpacksBlocks.BLOCKS.itemIterable().forEach(item -> {
					output.accept(item);
				});
				UsefulBackpacksItems.ITEMS.entryIterable().forEach(item -> {
					output.accept(item);
					if (item instanceof BackpackItem) {
						for (final DyeColor color : DyeColor.values()) {
							output.accept(DyedItemColor.applyDyes(new ItemStack(item), List.of(DyeItem.byColor(color))));
						}
					}
				});
			}).build());
	
	static void registerMod() {
		CREATIVE_MODE_TABS.register();
	}
	
}
