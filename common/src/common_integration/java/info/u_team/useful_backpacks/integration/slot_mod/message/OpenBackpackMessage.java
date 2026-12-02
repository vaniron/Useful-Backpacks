package info.u_team.useful_backpacks.integration.slot_mod.message;

import java.util.Optional;

import info.u_team.useful_backpacks.UsefulBackpacksReference;
import info.u_team.useful_backpacks.api.Backpack;
import info.u_team.useful_backpacks.integration.slot_mod.util.BackpackSlotModUtil;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class OpenBackpackMessage implements CustomPacketPayload {
	
	public static final OpenBackpackMessage INSTANCE = new OpenBackpackMessage();
	public static final Type<OpenBackpackMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(UsefulBackpacksReference.MODID, "slot_mod_open_backpack"));
	public static final StreamCodec<ByteBuf, OpenBackpackMessage> STREAM_CODEC = StreamCodec.unit(INSTANCE);
	
	private OpenBackpackMessage() {
	}
	
	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
	
	// Called on the server thread
	public static void handle(ServerPlayer player) {
		if (!player.isAlive() || player.hasContainerOpen()) {
			return;
		}
		final Optional<ItemStack> curioBackpack = BackpackSlotModUtil.findBackpack(player);
		if (curioBackpack.isPresent()) {
			final ItemStack stack = curioBackpack.get();
			if (stack.getItem() instanceof final Backpack backpack) {
				backpack.open(player, stack, -2);
			}
		}
	}
	
}
