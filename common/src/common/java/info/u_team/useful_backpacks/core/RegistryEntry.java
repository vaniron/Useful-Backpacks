package info.u_team.useful_backpacks.core;

import java.util.Objects;

import net.minecraft.resources.ResourceLocation;

/**
 * Lazy reference to a registered object. Minimal replacement for the U-Team-Core registry entry.
 */
public class RegistryEntry<T> {

	private final ResourceLocation id;
	private T value;

	RegistryEntry(ResourceLocation id) {
		this.id = id;
	}

	void set(T value) {
		this.value = value;
	}

	public T get() {
		return Objects.requireNonNull(value, () -> "Registry entry not present: " + id);
	}

	public ResourceLocation getId() {
		return id;
	}

	public boolean isPresent() {
		return value != null;
	}
}
