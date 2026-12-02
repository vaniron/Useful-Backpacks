package info.u_team.useful_backpacks.core;

import java.util.function.Consumer;
import java.util.function.Supplier;

import net.minecraft.network.FriendlyByteBuf;

/**
 * One-shot message from the client screen to the server menu. Adapted from U-Team-Core's MessageHolder (Apache-2.0,
 * Team UTeam).
 */
public class MessageHolder {

	private final Consumer<FriendlyByteBuf> receive;
	private Supplier<FriendlyByteBuf> send;
	private boolean isTriggered;

	public MessageHolder(Consumer<FriendlyByteBuf> receive) {
		this.receive = receive;
	}

	public void triggerMessage(Supplier<FriendlyByteBuf> send) {
		this.send = send;
		isTriggered = true;
	}

	FriendlyByteBuf get() {
		return send.get();
	}

	void set(FriendlyByteBuf buffer) {
		receive.accept(buffer);
	}

	boolean checkAndClearUpdateFlag() {
		if (isTriggered) {
			isTriggered = false;
			return true;
		}
		return false;
	}
}
