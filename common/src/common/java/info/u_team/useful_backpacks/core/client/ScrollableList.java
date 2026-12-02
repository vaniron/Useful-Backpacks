package info.u_team.useful_backpacks.core.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.client.renderer.RenderType;

/**
 * Selection list that can be placed anywhere in a screen. Adapted from U-Team-Core's ScrollableList (Apache-2.0, Team
 * UTeam).
 */
public abstract class ScrollableList<T extends ObjectSelectionList.Entry<T>> extends ObjectSelectionList<T> {

	protected int sideDistance;
	protected boolean renderTransparentBorder;
	protected int transparentBorderSize = 4;

	public ScrollableList(int x, int y, int width, int height, int slotHeight, int sideDistance) {
		super(Minecraft.getInstance(), width, height, y, slotHeight);
		setX(x);
		this.sideDistance = sideDistance;
	}

	public void setRenderTransparentBorder(boolean renderTransparentBorder) {
		this.renderTransparentBorder = renderTransparentBorder;
	}

	@Override
	public int getRowWidth() {
		return width - sideDistance;
	}

	@Override
	protected int getScrollbarPosition() {
		return getX() + width - 5;
	}

	@Override
	protected void renderListItems(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		super.renderListItems(guiGraphics, mouseX, mouseY, partialTick);
		if (renderTransparentBorder) {
			guiGraphics.fillGradient(RenderType.guiOverlay(), getX(), getY(), getRight(), getY() + transparentBorderSize, 0xFF000000, 0, 0);
			guiGraphics.fillGradient(RenderType.guiOverlay(), getX(), getBottom() - transparentBorderSize, getRight(), getBottom(), 0, 0xFF000000, 0);
		}
	}
}
