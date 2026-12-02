package info.u_team.useful_backpacks.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.mojang.authlib.GameProfile;

import info.u_team.useful_backpacks.core.DropRestrictedItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Prevents dropping an opened backpack or filter with the drop key. Adapted from U-Team-Core's ServerPlayerMixin
 * (Apache-2.0, Team UTeam).
 */
@Mixin(ServerPlayer.class)
abstract class ServerPlayerMixin extends Player {
	
	private ServerPlayerMixin(Level level, BlockPos pos, float yaw, GameProfile profile) {
		super(level, pos, yaw, profile);
	}
	
	@Inject(method = "drop(Z)Z", at = @At(value = "HEAD"), cancellable = true)
	private void usefulbackpacks$drop(boolean dropStack, CallbackInfoReturnable<Boolean> info) {
		final ItemStack selected = getInventory().getSelected();
		if (selected.getItem() instanceof final DropRestrictedItem item && !item.canBeDropped(selected, this)) {
			info.setReturnValue(false);
		}
	}
	
}
