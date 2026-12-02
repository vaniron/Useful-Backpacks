package info.u_team.useful_backpacks.init;

import info.u_team.useful_backpacks.core.CoreUtil;
import info.u_team.useful_backpacks.UsefulBackpacksReference;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class UsefulBackpacksTags {
	
	public static class Items {
		
		public static final TagKey<Item> BACKPACK = CoreUtil.createItemTag(UsefulBackpacksReference.MODID, "backpack");
		
		public static final TagKey<Item> FILTER = CoreUtil.createItemTag(UsefulBackpacksReference.MODID, "filter");
	}
	
}
