package info.u_team.useful_backpacks.init;

import info.u_team.useful_backpacks.screen.BackpackScreen;
import info.u_team.useful_backpacks.screen.FilterConfiguratorScreen;
import info.u_team.useful_backpacks.screen.ItemFilterScreen;
import info.u_team.useful_backpacks.screen.TagFilterScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;

public class UsefulBackpacksScreens {
	
	public static void register() {
		MenuScreens.register(UsefulBackpacksMenuTypes.BACKPACK.get(), BackpackScreen::new);
		MenuScreens.register(UsefulBackpacksMenuTypes.ENDERCHEST_BACKPACK.get(), ContainerScreen::new);
		MenuScreens.register(UsefulBackpacksMenuTypes.FILTER_CONFIGURATOR.get(), FilterConfiguratorScreen::new);
		MenuScreens.register(UsefulBackpacksMenuTypes.ITEM_FILTER.get(), ItemFilterScreen::new);
		MenuScreens.register(UsefulBackpacksMenuTypes.TAG_FILTER.get(), TagFilterScreen::new);
	}
	
}
