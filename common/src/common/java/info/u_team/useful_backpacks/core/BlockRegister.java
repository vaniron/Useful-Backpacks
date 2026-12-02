package info.u_team.useful_backpacks.core;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/**
 * Registers blocks together with a default {@link BlockItem}. Minimal replacement for the U-Team-Core block register.
 */
public class BlockRegister {

	private final CommonRegister<Block> blocks;
	private final CommonRegister<Item> items;
	private final List<RegistryEntry<BlockItem>> blockItems = new ArrayList<>();

	private BlockRegister(String modid) {
		blocks = CommonRegister.create(Registries.BLOCK, modid);
		items = CommonRegister.create(Registries.ITEM, modid);
	}

	public static BlockRegister create(String modid) {
		return new BlockRegister(modid);
	}

	public <B extends Block> BlockRegistryEntry<B> register(String name, Supplier<? extends B> supplier) {
		final RegistryEntry<B> block = blocks.register(name, supplier);
		final RegistryEntry<BlockItem> item = items.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
		blockItems.add(item);
		return new BlockRegistryEntry<>(block, item);
	}

	public void register() {
		blocks.register();
		items.register();
	}

	public Iterable<Item> itemIterable() {
		return items.entryIterable();
	}

	public record BlockRegistryEntry<B extends Block>(RegistryEntry<B> block, RegistryEntry<BlockItem> item) {

		public B get() {
			return block.get();
		}

		public BlockItem getItem() {
			return item.get();
		}
	}
}
