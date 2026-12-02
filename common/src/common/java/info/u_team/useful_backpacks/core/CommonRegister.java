package info.u_team.useful_backpacks.core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

/**
 * Collects entries and registers them into a vanilla registry when {@link #register()} is called. Minimal replacement
 * for the U-Team-Core common register.
 */
public class CommonRegister<C> {

	private final ResourceKey<? extends Registry<C>> registryKey;
	private final String modid;
	private final Map<RegistryEntry<? extends C>, Supplier<? extends C>> entries = new LinkedHashMap<>();
	private boolean registered;

	private CommonRegister(ResourceKey<? extends Registry<C>> registryKey, String modid) {
		this.registryKey = registryKey;
		this.modid = modid;
	}

	public static <C> CommonRegister<C> create(ResourceKey<? extends Registry<C>> registryKey, String modid) {
		return new CommonRegister<>(registryKey, modid);
	}

	public <E extends C> RegistryEntry<E> register(String name, Supplier<? extends E> supplier) {
		if (registered) {
			throw new IllegalStateException("Register for " + registryKey.location() + " was already registered");
		}
		final RegistryEntry<E> entry = new RegistryEntry<>(ResourceLocation.fromNamespaceAndPath(modid, name));
		entries.put(entry, supplier);
		return entry;
	}

	@SuppressWarnings("unchecked")
	public void register() {
		if (registered) {
			return;
		}
		registered = true;
		final Registry<C> registry = (Registry<C>) BuiltInRegistries.REGISTRY.get(registryKey.location());
		entries.forEach((entry, supplier) -> {
			final C value = Registry.register(registry, entry.getId(), supplier.get());
			((RegistryEntry<C>) entry).set(value);
		});
	}

	public Iterable<C> entryIterable() {
		final List<C> values = new ArrayList<>();
		for (final RegistryEntry<? extends C> entry : entries.keySet()) {
			if (entry.isPresent()) {
				values.add(entry.get());
			}
		}
		return values;
	}

	public String getModid() {
		return modid;
	}
}
