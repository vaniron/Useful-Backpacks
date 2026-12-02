package info.u_team.useful_backpacks.core;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Items implementing this can prevent being dropped with the drop key, see
 * {@link info.u_team.useful_backpacks.mixin.ServerPlayerMixin}. Replaces U-Team-Core's UItemExtension#canBeDropped.
 */
public interface DropRestrictedItem {

	boolean canBeDropped(ItemStack stack, Player player);
}
