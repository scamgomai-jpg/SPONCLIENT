package com.sponclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class SponScreen extends Screen {
    private boolean visualTab = true;
    private boolean customCrosshair = true;
    private boolean fpsCounter = true;
    private boolean pingCounter = true;
    private boolean potionHud = true;
    private boolean keystrokes = false;

    public SponScreen() {
        super(Component.literal("SPONCLIENT"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        this.renderBackground(g, mouseX, mouseY, delta);
        int cx = this.width / 2;
        int cy = this.height / 2;
        int left = cx - 190;
        int top = cy - 112;

        g.fill(left, top, left + 380, top + 224, 0xF2081420);
        g.fill(left, top, left + 380, top + 3, 0xFF35D9E8);
        g.fill(left, top + 3, left + 104, top + 224, 0xE5163040);
        drawVoidSpecks(g, left, top);
        g.drawString(this.font, "SPONCLIENT", left + 14, top + 15, 0xFF8AF5FF);
        g.drawString(this.font, "1.21.11  |  OCEAN VOID", left + 14, top + 31, 0xFF91B8C2);

        drawTab(g, left + 12, top + 57, "HOME", false);
        drawTab(g, left + 12, top + 81, "VISUAL", visualTab);
        drawTab(g, left + 12, top + 105, "MODS", false);
        drawTab(g, left + 12, top + 129, "SETTINGS", false);

        g.drawString(this.font, "VISUAL SETTINGS", left + 122, top + 17, 0xFFE8FAFC);
        g.drawString(this.font, "Customize your in-game display", left + 122, top + 33, 0xFF91B8C2);

        drawToggle(g, left + 122, top + 61, "Custom Crosshair", customCrosshair);
        drawToggle(g, left + 122, top + 91, "FPS Counter", fpsCounter);
        drawToggle(g, left + 122, top + 121, "Ping Counter", pingCounter);
        drawToggle(g, left + 122, top + 151, "Potion HUD", potionHud);
        drawToggle(g, left + 122, top + 181, "Keystrokes", keystrokes);

        g.drawString(this.font, "RIGHT SHIFT  -  CLOSE", left + 12, top + 205, 0xFF91B8C2);
        super.render(g, mouseX, mouseY, delta);
    }

    private void drawVoidSpecks(GuiGraphics g, int left, int top) {
        int[][] points = {{112,8},{350,12},{365,42},{108,70},{358,86},{116,116},{346,139},{365,178},{110,198},{330,210},{292,8},{250,215},{180,10},{370,112}};
        for (int[] p : points) g.fill(left + p[0], top + p[1], left + p[0] + 2, top + p[1] + 2, 0x6635D9E8);
    }

    private void drawTab(GuiGraphics g, int x, int y, String label, boolean selected) {
        if (selected) { g.fill(x, y - 4, x + 80, y + 15, 0xFF14566A); g.fill(x, y - 4, x + 2, y + 15, 0xFF35D9E8); }
        g.drawString(this.font, label, x + 7, y, selected ? 0xFFE8FAFC : 0xFF91B8C2);
    }

    private void drawToggle(GuiGraphics g, int x, int y, String label, boolean enabled) {
        g.drawString(this.font, label, x, y, 0xFFE8FAFC);
        int color = enabled ? 0xFF168DA0 : 0xFF34515C;
        g.fill(x + 205, y - 3, x + 244, y + 10, color);
        g.drawCenteredString(this.font, enabled ? "ON" : "OFF", x + 224, y - 1, 0xFFE8FAFC);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        if (event.button() == 0) {
            int cx = this.width / 2;
            int cy = this.height / 2;
            int left = cx - 190;
            int top = cy - 112;
            if (mouseX >= left + 12 && mouseX <= left + 92 && mouseY >= top + 77 && mouseY <= top + 101) {
                visualTab = true;
                return true;
            }
            if (mouseX >= left + 327 && mouseX <= left + 366) {
                int row = (int) ((mouseY - (top + 58)) / 30);
                switch (row) {
                    case 0 -> customCrosshair = !customCrosshair;
                    case 1 -> fpsCounter = !fpsCounter;
                    case 2 -> pingCounter = !pingCounter;
                    case 3 -> potionHud = !potionHud;
                    case 4 -> keystrokes = !keystrokes;
                }
                if (row >= 0 && row <= 4) return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
