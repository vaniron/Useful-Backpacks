package info.u_team.useful_backpacks.core.client;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Draws text at float coordinates (needed for scaled text). Adapted from U-Team-Core's FontUtil (Apache-2.0, Team
 * UTeam).
 */
public final class FontUtil {

	private FontUtil() {
	}

	public static int drawString(GuiGraphics guiGraphics, Font font, String text, float x, float y, int color, boolean shadow) {
		final int length = font.drawInBatch(text, x, y, color, shadow, guiGraphics.pose().last().pose(), guiGraphics.bufferSource(), Font.DisplayMode.NORMAL, 0, 0xF000F0, font.isBidirectional());
		guiGraphics.flush();
		return length;
	}
}
