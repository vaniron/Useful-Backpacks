package info.u_team.useful_backpacks;

import info.u_team.useful_backpacks.config.CommonConfig;
import info.u_team.useful_backpacks.core.MenuMessagePayload;
import info.u_team.useful_backpacks.init.UsefulBackpacksCommonConstruct;
import info.u_team.useful_backpacks.integration.trinkets.TrinketsIntegration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class UsefulBackpacksMod implements ModInitializer {
	
	public static final String MODID = UsefulBackpacksReference.MODID;
	
	@Override
	public void onInitialize() {
		CommonConfig.getInstance();
		UsefulBackpacksCommonConstruct.construct();
		MenuMessagePayload.register();
		
		if (FabricLoader.getInstance().isModLoaded("trinkets")) {
			TrinketsIntegration.construct();
		}
	}
	
}
