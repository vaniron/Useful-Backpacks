package info.u_team.useful_backpacks;

import info.u_team.useful_backpacks.core.UContainerMenu;
import info.u_team.useful_backpacks.init.UsefulBackpacksColors;
import info.u_team.useful_backpacks.init.UsefulBackpacksScreens;
import info.u_team.useful_backpacks.integration.trinkets.TrinketsIntegrationClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;

public class UsefulBackpacksClientMod implements ClientModInitializer {
	
	@Override
	public void onInitializeClient() {
		UContainerMenu.clientSender = ClientPlayNetworking::send;
		UsefulBackpacksColors.register();
		UsefulBackpacksScreens.register();
		
		if (FabricLoader.getInstance().isModLoaded("trinkets")) {
			TrinketsIntegrationClient.construct();
		}
	}
	
}
