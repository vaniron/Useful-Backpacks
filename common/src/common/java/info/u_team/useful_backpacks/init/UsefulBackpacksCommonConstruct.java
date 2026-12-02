package info.u_team.useful_backpacks.init;

public class UsefulBackpacksCommonConstruct {
	
	public static void construct() {
		// Data components first, the items reference them in their default properties
		UsefulBackpacksDataComponentTypes.register();
		UsefulBackpacksBlocks.register();
		UsefulBackpacksItems.register();
		UsefulBackpacksMenuTypes.register();
		UsefulBackpacksRecipeSerializers.register();
		UsefulBackpacksCreativeTabs.registerMod();
	}
	
}
