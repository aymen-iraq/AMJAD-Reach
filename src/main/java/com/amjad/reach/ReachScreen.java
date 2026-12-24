package com.amjad.reach;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.LiteralText;
import net.minecraft.client.MinecraftClient;

public final class ReachScreen extends Screen {
    private final long openedAt = System.nanoTime();
    private int panelWidth;

    public ReachScreen() { super(new LiteralText("AMJAD Reach")); }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        renderBackground();
        int target = Math.min(260, this.width - 24);
        float elapsed = (System.nanoTime() - openedAt) / 1_000_000_000.0F;
        float progress = Math.min(1.0F, elapsed / 0.28F);
        panelWidth = (int)(target * (1.0F - (float)Math.pow(1.0F - progress, 3.0F)));
        int left = this.width - panelWidth;
        fill(left, 0, this.width, this.height, 0xEE100D18);
        fill(left, 0, left + 3, this.height, 0xFF9B4DFF);
        if (progress > 0.72F) {
            int x = this.width - target + 20;
            drawString(MinecraftClient.getInstance().textRenderer, "AMJAD REACH", x, 28, 0xFFC58CFF);
            drawString(MinecraftClient.getInstance().textRenderer, "Minecraft 1.14.4", x, 48, 0xFFB8AFC4);
            drawString(MinecraftClient.getInstance().textRenderer, "Singleplayer only", x, 70, 0xFF8BE0B0);
            drawString(MinecraftClient.getInstance().textRenderer, "Reach distance", x, 112, 0xFFFFFFFF);
            drawCenteredString(MinecraftClient.getInstance().textRenderer, String.format(java.util.Locale.ROOT, "%.0f blocks", ReachConfig.getReach()), this.width - target / 2, 139, 0xFFC58CFF);
            button(x, 172, "-10", mouseX, mouseY);
            button(x + 70, 172, "+10", mouseX, mouseY);
            button(x, 210, "-1", mouseX, mouseY);
            button(x + 70, 210, "+1", mouseX, mouseY);
            button(x, 248, "RESET 5", mouseX, mouseY);
            drawString(MinecraftClient.getInstance().textRenderer, "Press ESC to close", x, this.height - 28, 0xFFB8AFC4);
        }
        super.render(mouseX, mouseY, delta);
    }

    private void button(int x, int y, String label, int mouseX, int mouseY) {
        int color = mouseX >= x && mouseX <= x + 58 && mouseY >= y && mouseY <= y + 24 ? 0xFF7040B5 : 0xFF30233F;
        fill(x, y, x + 58, y + 24, color);
        drawCenteredString(MinecraftClient.getInstance().textRenderer, label, x + 29, y + 8, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && panelWidth > 0 && MinecraftClient.getInstance().isInSingleplayer()) {
            int x = this.width - Math.min(260, this.width - 24) + 20;
            if (mouseX >= x && mouseX <= x + 58) {
                if (mouseY >= 172 && mouseY <= 196) ReachConfig.setReach(ReachConfig.getReach() - 10);
                else if (mouseY >= 210 && mouseY <= 234) ReachConfig.setReach(ReachConfig.getReach() - 1);
                else if (mouseY >= 248 && mouseY <= 272) ReachConfig.setReach(5);
                else return super.mouseClicked(mouseX, mouseY, button);
                return true;
            }
            if (mouseX >= x + 70 && mouseX <= x + 128) {
                if (mouseY >= 172 && mouseY <= 196) ReachConfig.setReach(ReachConfig.getReach() + 10);
                else if (mouseY >= 210 && mouseY <= 234) ReachConfig.setReach(ReachConfig.getReach() + 1);
                else return super.mouseClicked(mouseX, mouseY, button);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
