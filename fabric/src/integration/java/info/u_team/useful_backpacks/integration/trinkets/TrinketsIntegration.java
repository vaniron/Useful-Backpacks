package info.u_team.useful_backpacks.integration.trinkets;

import info.u_team.useful_backpacks.integration.slot_mod.init.SlotModIntegrationAddBackpackIntegration;
import info.u_team.useful_backpacks.integration.slot_mod.init.SlotModIntegrationNetwork;
import info.u_team.useful_backpacks.integration.slot_mod.util.BackpackSlotModUtil;
import info.u_team.useful_backpacks.integration.trinkets.impl.TrinketsBackpackSlotModUtil;

/**
 * Only loaded when Trinkets is installed.
 */
public class TrinketsIntegration {
	
	public static void construct() {
		BackpackSlotModUtil.setInstance(new TrinketsBackpackSlotModUtil());
		SlotModIntegrationNetwork.register();
		SlotModIntegrationAddBackpackIntegration.register();
	}
	
}
