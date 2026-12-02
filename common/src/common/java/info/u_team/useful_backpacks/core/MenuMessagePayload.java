package info.u_team.useful_backpacks.core;

import info.u_team.useful_backpacks.UsefulBackpacksReference;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Carries a {@link MessageHolder} message from the client to the open {@link UContainerMenu} on the server.
 */
public record MenuMessagePayload(int containerId, int index, byte[] data) implements CustomPacketPayload {

	public static final Type<MenuMessagePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(UsefulBackpacksReference.MODID, "menu_message"));

	public static final StreamCodec<RegistryFriendlyByteBuf, MenuMessagePayload> STREAM_CODEC = StreamCodec.composite( //
			ByteBufCodecs.VAR_INT, MenuMessagePayload::containerId, //
			ByteBufCodecs.VAR_INT, MenuMessagePayload::index, //
			ByteBufCodecs.BYTE_ARRAY, MenuMessagePayload::data, //
			MenuMessagePayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void register() {
		PayloadTypeRegistry.playC2S().register(TYPE, STREAM_CODEC);
		// Fabric API runs play payload handlers on the server thread
		ServerPlayNetworking.registerGlobalReceiver(TYPE, (payload, context) -> {
			if (context.player().containerMenu instanceof final UContainerMenu menu && menu.containerId == payload.containerId()) {
				menu.receiveFromClient(payload.index(), new FriendlyByteBuf(Unpooled.wrappedBuffer(payload.data())));
			}
		});
	}
}
