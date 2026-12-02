package info.u_team.useful_backpacks.core.client;

import info.u_team.useful_backpacks.core.UContainerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

/**
 * Container screen with a single background texture. Adapted from U-Team-Core's UContainerMenuScreen (Apache-2.0,
 * Team UTeam).
 */
public class UContainerMenuScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {

	protected static final int DEFAULT_TEXT_COLOR = 0xFF404040;

	protected ResourceLocation background;
	protected int backgroundWidth = 256, backgroundHeight = 256;
	protected boolean drawTitleText = true;
	protected boolean drawInventoryText = true;
	protected int textColor = DEFAULT_TEXT_COLOR;

	public UContainerMenuScreen(T menu, Inventory playerInventory, Component title, ResourceLocation background, int imageWidth, int imageHeight) {
		this(menu, playerInventory, title, background);
		setImageDimensions(imageWidth, imageHeight);
	}

	public UContainerMenuScreen(T menu, Inventory playerInventory, Component title, ResourceLocation background) {
		super(menu, playerInventory, title);
		this.background = background;
	}

	protected void setBackgroundDimensions(int size) {
		setBackgroundDimensions(size, size);
	}

	protected void setBackgroundDimensions(int backgroundWidth, int backgroundHeight) {
		this.backgroundWidth = backgroundWidth;
		this.backgroundHeight = backgroundHeight;
	}

	protected void setImageDimensions(int imageWidth, int imageHeight) {
		this.imageWidth = imageWidth;
		this.imageHeight = imageHeight;
		setTextLocation(8, 6, 8, imageHeight - 94);
	}

	protected void setDrawText(boolean drawTitleText, boolean drawInventoryText) {
		this.drawTitleText = drawTitleText;
		this.drawInventoryText = drawInventoryText;
	}

	protected void setTextLocation(int titleLabelX, int titleLabelY, int inventoryLabelX, int inventoryLabelY) {
		this.titleLabelX = titleLabelX;
		this.titleLabelY = titleLabelY;
		this.inventoryLabelX = inventoryLabelX;
		this.inventoryLabelY = inventoryLabelY;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.render(guiGraphics, mouseX, mouseY, partialTick);
		renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		if (drawTitleText) {
			guiGraphics.drawString(font, title, titleLabelX, titleLabelY, textColor, false);
		}
		if (drawInventoryText) {
			guiGraphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, textColor, false);
		}
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
		guiGraphics.blit(background, leftPos, topPos, 0, 0, imageWidth, imageHeight, backgroundWidth, backgroundHeight);
	}

	@Override
	protected void containerTick() {
		super.containerTick();
		if (menu instanceof final UContainerMenu containerMenu) {
			containerMenu.broadcastChangesToServer();
		}
	}

	@Override
	public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
		final GuiEventListener focused = getFocused();
		if (focused != null && isDragging() && button == 0) {
			focused.mouseDragged(mouseX, mouseY, button, dragX, dragY);
		}
		return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
	}
}
