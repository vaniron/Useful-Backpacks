package info.u_team.useful_backpacks.screen;

import com.mojang.blaze3d.vertex.PoseStack;

import info.u_team.useful_backpacks.core.client.FontUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class TagFilterTagListEntry extends ObjectSelectionList.Entry<TagFilterTagListEntry> {
	
	private final TagFilterTagList list;
	private final ResourceLocation tag;
	
	public TagFilterTagListEntry(TagFilterTagList list, ResourceLocation tag) {
		this.list = list;
		this.tag = tag;
	}
	
	@Override
	public void render(GuiGraphics guiGrapics, int slotIndex, int entryY, int entryX, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float partialTick) {
		final PoseStack poseStack = guiGrapics.pose();
		poseStack.pushPose();
		poseStack.scale(0.75F, 0.75F, 0.75F);
		FontUtil.drawString(guiGrapics, Minecraft.getInstance().font, tag.toString(), entryX * 1 / 0.75f, entryY * 1 / 0.75f, 0xFF0083FF, true);
		poseStack.popPose();
	}
	
	@Override
	public boolean mouseClicked(double mouseX, double mouseY, int button) {
		list.setSelected(this);
		return true;
	}
	
	public ResourceLocation getTag() {
		return tag;
	}
	
	@Override
	public Component getNarration() {
		return CommonComponents.EMPTY;
	}
}
