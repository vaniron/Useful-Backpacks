package info.u_team.useful_backpacks.core;

import java.util.function.Consumer;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;

/**
 * Opens menus whose type was created with {@link UMenuType} and sends the extra data to the client.
 */
public final class MenuUtil {

	private MenuUtil() {
	}

	/**
	 * @param sendClosePacket If false and another menu is open, it is closed on the server only (like U-Team-Core does),
	 *        so the client switches directly to the new screen.
	 */
	public static void openMenu(ServerPlayer player, MenuProvider menuProvider, Consumer<FriendlyByteBuf> data, boolean sendClosePacket) {
		final FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer());
		final byte[] extraData;
		try {
			data.accept(buffer);
			extraData = new byte[buffer.readableBytes()];
			buffer.readBytes(extraData);
		} finally {
			buffer.release();
		}

		if (!sendClosePacket && player.containerMenu != player.inventoryMenu) {
			player.doCloseContainer();
		}

		player.openMenu(new ExtendedScreenHandlerFactory<byte[]>() {

			@Override
			public byte[] getScreenOpeningData(ServerPlayer serverPlayer) {
				return extraData;
			}

			@Override
			public Component getDisplayName() {
				return menuProvider.getDisplayName();
			}

			@Override
			public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player menuPlayer) {
				return menuProvider.createMenu(containerId, playerInventory, menuPlayer);
			}
		});
	}
}
