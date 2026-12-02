package info.u_team.useful_backpacks.integration.slot_mod.init;

import info.u_team.useful_backpacks.integration.slot_mod.message.OpenBackpackMessage;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class SlotModIntegrationNetwork {
	
	public static void register() {
		PayloadTypeRegistry.playC2S().register(OpenBackpackMessage.TYPE, OpenBackpackMessage.STREAM_CODEC);
		ServerPlayNetworking.registerGlobalReceiver(OpenBackpackMessage.TYPE, (message, context) -> OpenBackpackMessage.handle(context.player()));
	}
	
}
