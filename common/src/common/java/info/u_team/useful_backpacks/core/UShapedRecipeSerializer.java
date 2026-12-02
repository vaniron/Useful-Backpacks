package info.u_team.useful_backpacks.core;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;

/**
 * Serializer for shaped recipe subclasses, same format as vanilla shaped recipes. Adapted from U-Team-Core's
 * UShapedRecipeSerializer (Apache-2.0, Team UTeam). Field access is granted by the access widener.
 */
public abstract class UShapedRecipeSerializer<T extends ShapedRecipe> implements RecipeSerializer<T> {

	private final MapCodec<T> codec = RecordCodecBuilder.mapCodec(instance -> instance.group( //
			Codec.STRING.optionalFieldOf("group", "").forGetter(recipe -> recipe.group), //
			CraftingBookCategory.CODEC.fieldOf("category").orElse(CraftingBookCategory.MISC).forGetter(recipe -> recipe.category), //
			ShapedRecipePattern.MAP_CODEC.forGetter(recipe -> recipe.pattern), //
			ItemStack.STRICT_CODEC.fieldOf("result").forGetter(recipe -> recipe.result), //
			Codec.BOOL.optionalFieldOf("show_notification", true).forGetter(recipe -> recipe.showNotification)) //
			.apply(instance, this::createRecipe));

	private final StreamCodec<RegistryFriendlyByteBuf, T> streamCodec = StreamCodec.of(this::toNetwork, this::fromNetwork);

	@Override
	public MapCodec<T> codec() {
		return codec;
	}

	@Override
	public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
		return streamCodec;
	}

	private T fromNetwork(RegistryFriendlyByteBuf buffer) {
		final String group = buffer.readUtf();
		final CraftingBookCategory category = buffer.readEnum(CraftingBookCategory.class);
		final ShapedRecipePattern pattern = ShapedRecipePattern.STREAM_CODEC.decode(buffer);
		final ItemStack result = ItemStack.STREAM_CODEC.decode(buffer);
		final boolean showNotification = buffer.readBoolean();
		return createRecipe(group, category, pattern, result, showNotification);
	}

	private void toNetwork(RegistryFriendlyByteBuf buffer, T recipe) {
		buffer.writeUtf(recipe.group);
		buffer.writeEnum(recipe.category);
		ShapedRecipePattern.STREAM_CODEC.encode(buffer, recipe.pattern);
		ItemStack.STREAM_CODEC.encode(buffer, recipe.result);
		buffer.writeBoolean(recipe.showNotification);
	}

	protected abstract T createRecipe(String group, CraftingBookCategory category, ShapedRecipePattern pattern, ItemStack result, boolean showNotification);
}
