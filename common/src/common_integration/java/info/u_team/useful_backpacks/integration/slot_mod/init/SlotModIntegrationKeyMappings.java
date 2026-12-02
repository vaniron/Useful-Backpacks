package info.u_team.useful_backpacks.integration.slot_mod.init;

import org.lwjgl.glfw.GLFW;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;

public class SlotModIntegrationKeyMappings {
	
	public static KeyMapping OPEN_BACKPACK;
	
	public static void register() {
		OPEN_BACKPACK = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.usefulbackpacks.slotmodintegration.open_backpack.description", GLFW.GLFW_KEY_V, "key.usefulbackpacks.slotmodintegration.category"));
	}
	
}
