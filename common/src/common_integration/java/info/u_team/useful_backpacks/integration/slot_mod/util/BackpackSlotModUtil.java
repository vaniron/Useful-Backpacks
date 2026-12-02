package info.u_team.useful_backpacks.integration.slot_mod.util;

import java.util.Optional;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public abstract class BackpackSlotModUtil {
	
	private static BackpackSlotModUtil instance;
	
	public static void setInstance(BackpackSlotModUtil util) {
		instance = util;
	}
	
	public static Optional<ItemStack> findBackpack(LivingEntity livingEntity) {
		return instance == null ? Optional.empty() : instance.find(livingEntity);
	}
	
	public abstract Optional<ItemStack> find(LivingEntity livingEntity);
	
}
