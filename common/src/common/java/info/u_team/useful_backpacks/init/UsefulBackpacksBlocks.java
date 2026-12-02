package info.u_team.useful_backpacks.init;

import info.u_team.useful_backpacks.UsefulBackpacksReference;
import info.u_team.useful_backpacks.block.FilterConfiguratorBlock;
import info.u_team.useful_backpacks.core.BlockRegister;
import info.u_team.useful_backpacks.core.BlockRegister.BlockRegistryEntry;

public class UsefulBackpacksBlocks {
	
	public static final BlockRegister BLOCKS = BlockRegister.create(UsefulBackpacksReference.MODID);
	
	public static final BlockRegistryEntry<FilterConfiguratorBlock> FILTER_CONFIGURATOR = BLOCKS.register("filter_configurator", FilterConfiguratorBlock::new);
	
	static void register() {
		BLOCKS.register();
	}
	
}
