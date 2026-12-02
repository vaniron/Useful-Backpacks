package info.u_team.useful_backpacks.core;

import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

/**
 * Creates menu types that receive extra opening data from the server as a {@link FriendlyByteBuf}, like U-Team-Core's
 * UMenuType. Uses Fabric API's extended screen handler types underneath.
 */
public final class UMenuType {

	private UMenuType() {
	}

	public static <T extends AbstractContainerMenu> MenuType<T> create(DataMenuSupplier<T> supplier) {
		return new ExtendedScreenHandlerType<T, byte[]>((containerId, playerInventory, data) -> {
			return supplier.create(containerId, playerInventory, new FriendlyByteBuf(Unpooled.wrappedBuffer(data)));
		}, ByteBufCodecs.BYTE_ARRAY);
	}

	public static <T extends AbstractContainerMenu> MenuType<T> create(MenuSupplier<T> supplier) {
		return create((DataMenuSupplier<T>) (containerId, playerInventory, buffer) -> supplier.create(containerId, playerInventory));
	}

	@FunctionalInterface
	public interface DataMenuSupplier<T extends AbstractContainerMenu> {

		T create(int containerId, Inventory playerInventory, FriendlyByteBuf buffer);
	}

	@FunctionalInterface
	public interface MenuSupplier<T extends AbstractContainerMenu> {

		T create(int containerId, Inventory playerInventory);
	}
}
