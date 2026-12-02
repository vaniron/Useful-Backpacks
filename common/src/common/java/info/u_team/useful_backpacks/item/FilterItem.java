package info.u_team.useful_backpacks.item;

import net.minecraft.world.item.Item;
import info.u_team.useful_backpacks.api.Filter;
import net.minecraft.world.item.ItemStack;

public abstract class FilterItem extends Item implements Filter {
	
	public FilterItem() {
		super(new Properties().stacksTo(1));
	}
	
	@Override
	public boolean matchItem(ItemStack filterStack, ItemStack matchStack) {
		if (isUsable(filterStack)) {
			return matches(filterStack, matchStack);
		} else {
			return false;
		}
	}
	
	protected abstract boolean matches(ItemStack filterStack, ItemStack matchStack);
	
}
