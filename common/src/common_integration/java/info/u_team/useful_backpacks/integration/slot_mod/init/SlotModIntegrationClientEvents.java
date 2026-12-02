package info.u_team.useful_backpacks.integration.slot_mod.init;

import info.u_team.useful_backpacks.integration.slot_mod.message.OpenBackpackMessage;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

public class SlotModIntegrationClientEvents {
	
	private static void onEndClientTick(Minecraft minecraft) {
		while (SlotModIntegrationKeyMappings.OPEN_BACKPACK.consumeClick()) {
			if (minecraft.screen == null) {
				ClientPlayNetworking.send(OpenBackpackMessage.INSTANCE);
			}
		}
	}
	
	public static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(SlotModIntegrationClientEvents::onEndClientTick);
	}
	
}
