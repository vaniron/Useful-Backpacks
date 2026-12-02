package info.u_team.useful_backpacks.integration.trinkets;

import dev.emi.trinkets.api.client.TrinketRendererRegistry;
import info.u_team.useful_backpacks.init.UsefulBackpacksItems;
import info.u_team.useful_backpacks.integration.slot_mod.init.SlotModIntegrationClientEvents;
import info.u_team.useful_backpacks.integration.slot_mod.init.SlotModIntegrationKeyMappings;
import info.u_team.useful_backpacks.integration.trinkets.render.TrinketsBackpackRenderer;

/**
 * Only loaded when Trinkets is installed.
 */
public class TrinketsIntegrationClient {
	
	public static void construct() {
		SlotModIntegrationKeyMappings.register();
		SlotModIntegrationClientEvents.register();
		
		TrinketRendererRegistry.registerRenderer(UsefulBackpacksItems.SMALL_BACKPACK.get(), new TrinketsBackpackRenderer());
		TrinketRendererRegistry.registerRenderer(UsefulBackpacksItems.MEDIUM_BACKPACK.get(), new TrinketsBackpackRenderer());
		TrinketRendererRegistry.registerRenderer(UsefulBackpacksItems.LARGE_BACKPACK.get(), new TrinketsBackpackRenderer());
		TrinketRendererRegistry.registerRenderer(UsefulBackpacksItems.ENDERCHEST_BACKPACK.get(), new TrinketsBackpackRenderer());
	}
	
}
