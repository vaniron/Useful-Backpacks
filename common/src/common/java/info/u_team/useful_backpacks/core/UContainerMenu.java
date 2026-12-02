package info.u_team.useful_backpacks.core;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * Base menu with slot helpers and client to server messages. Adapted from U-Team-Core's UContainerMenu (Apache-2.0,
 * Team UTeam).
 */
public abstract class UContainerMenu extends AbstractContainerMenu {

	/**
	 * Sends messages to the server. Set by the client initializer, does nothing on a dedicated server.
	 */
	public static Consumer<MenuMessagePayload> clientSender = payload -> {
	};

	private final List<MessageHolder> dataHolderToServer = new ArrayList<>();

	protected UContainerMenu(MenuType<?> menuType, int containerId) {
		super(menuType, containerId);
	}

	@Override
	public boolean stillValid(Player player) {
		return true;
	}

	/**
	 * Stacks as they were at the last {@link #broadcastChanges()}. Must not be modified.
	 */
	protected List<ItemStack> getLastSlots() {
		return lastSlots;
	}

	protected void addPlayerInventory(Inventory playerInventory, int x, int y) {
		for (int height = 0; height < 4; height++) {
			for (int width = 0; width < 9; width++) {
				if (height == 3) {
					addSlot(new Slot(playerInventory, width, width * 18 + x, height * 18 + 4 + y));
					continue;
				}
				addSlot(new Slot(playerInventory, width + height * 9 + 9, width * 18 + x, height * 18 + y));
			}
		}
	}

	protected void addSlots(ItemSlotCreator slotCreator, int rows, int columns, int x, int y) {
		addSlots(slotCreator, 0, rows, columns, x, y);
	}

	protected void addSlots(ItemSlotCreator slotCreator, int startIndex, int rows, int columns, int x, int y) {
		for (int height = 0; height < rows; height++) {
			for (int width = 0; width < columns; width++) {
				addSlot(slotCreator.createSlot(startIndex + (width + height * columns), width * 18 + x, height * 18 + y));
			}
		}
	}

	protected <E extends MessageHolder> E addDataHolderToServer(E holder) {
		dataHolderToServer.add(holder);
		return holder;
	}

	/**
	 * Sends triggered messages to the server. Called every tick by {@link info.u_team.useful_backpacks.core.client.UContainerMenuScreen}.
	 */
	public void broadcastChangesToServer() {
		for (int index = 0; index < dataHolderToServer.size(); index++) {
			final MessageHolder holder = dataHolderToServer.get(index);
			if (holder.checkAndClearUpdateFlag()) {
				final FriendlyByteBuf buffer = holder.get();
				final byte[] data = new byte[buffer.readableBytes()];
				buffer.getBytes(buffer.readerIndex(), data);
				clientSender.accept(new MenuMessagePayload(containerId, index, data));
			}
		}
	}

	final void receiveFromClient(int index, FriendlyByteBuf buffer) {
		if (index >= 0 && index < dataHolderToServer.size()) {
			dataHolderToServer.get(index).set(buffer);
		}
	}

	@FunctionalInterface
	public interface ItemSlotCreator {

		Slot createSlot(int index, int x, int y);
	}
}
