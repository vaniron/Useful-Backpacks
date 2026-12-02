package info.u_team.useful_backpacks.core.client;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * Checkbox with an optional label on either side. Simplified replacement for U-Team-Core's CheckboxButton.
 */
public class CheckboxButton extends AbstractButton {

	private static final ResourceLocation CHECKBOX_SELECTED_HIGHLIGHTED_SPRITE = ResourceLocation.withDefaultNamespace("widget/checkbox_selected_highlighted");
	private static final ResourceLocation CHECKBOX_SELECTED_SPRITE = ResourceLocation.withDefaultNamespace("widget/checkbox_selected");
	private static final ResourceLocation CHECKBOX_HIGHLIGHTED_SPRITE = ResourceLocation.withDefaultNamespace("widget/checkbox_highlighted");
	private static final ResourceLocation CHECKBOX_SPRITE = ResourceLocation.withDefaultNamespace("widget/checkbox");

	private boolean checked;
	private final boolean drawText;
	private boolean leftSideText;
	private int textColor = 0xFFFFFFFF;
	private Runnable pressable = () -> {
	};

	public CheckboxButton(int x, int y, int width, int height, Component text, boolean checked, boolean drawText) {
		super(x, y, width, height, text);
		this.checked = checked;
		this.drawText = drawText;
	}

	public boolean isChecked() {
		return checked;
	}

	public void setTextColor(int textColor) {
		this.textColor = textColor;
	}

	public void setLeftSideText(boolean leftSideText) {
		this.leftSideText = leftSideText;
	}

	public void setPressable(Runnable pressable) {
		this.pressable = pressable;
	}

	@Override
	public void onPress() {
		checked = !checked;
		pressable.run();
	}

	@Override
	protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		final ResourceLocation sprite;
		if (checked) {
			sprite = isHoveredOrFocused() ? CHECKBOX_SELECTED_HIGHLIGHTED_SPRITE : CHECKBOX_SELECTED_SPRITE;
		} else {
			sprite = isHoveredOrFocused() ? CHECKBOX_HIGHLIGHTED_SPRITE : CHECKBOX_SPRITE;
		}
		RenderSystem.enableBlend();
		RenderSystem.enableDepthTest();
		guiGraphics.setColor(1, 1, 1, alpha);
		guiGraphics.blitSprite(sprite, getX(), getY(), getWidth(), getHeight());
		guiGraphics.setColor(1, 1, 1, 1);

		if (drawText) {
			final Font font = Minecraft.getInstance().font;
			final Component message = getMessage();
			final int textY = getY() + (getHeight() - 8) / 2;
			final int textX = leftSideText ? getX() - (font.width(message) + 4) : getX() + getWidth() + 4;
			guiGraphics.drawString(font, message, textX, textY, textColor, false);
		}
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output) {
		output.add(NarratedElementType.TITLE, createNarrationMessage());
		if (active) {
			if (isFocused()) {
				output.add(NarratedElementType.USAGE, Component.translatable("narration.checkbox.usage.focused"));
			} else {
				output.add(NarratedElementType.USAGE, Component.translatable("narration.checkbox.usage.hovered"));
			}
		}
	}
}
