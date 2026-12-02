package info.u_team.useful_backpacks.core;

import java.util.function.Consumer;
import java.util.function.Supplier;

public record ConfigValueHolder<T>(Supplier<T> getter, Consumer<T> setter) {

	public T get() {
		return getter.get();
	}

	public void set(T value) {
		setter.accept(value);
	}
}
