package com.sponclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class SponScreen extends Screen {
    private int selectedTab = 1;
    private long openedAt = System.currentTimeMillis();

    public SponScreen() {
        super(Component.literal("SPONCLIENT"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        this.renderBackground(g, mouseX, mouseY, delta);
        int w = 430, h = 260;
        int left = this.width / 2 - w / 2;
        int top = this.height / 2 - h / 2;
        float pulse = (float) (0.5 + 0.5 * Math.sin((System.currentTimeMillis() - openedAt) / 650.0));

        // Original ocean-void glass panels and animated cyan edge lighting.
        g.fill(left - 4, top - 4, left + w + 4, top + h + 4, 0x1835D9E8);
        g.fill(left - 2, top - 2, left + w + 2, top + h + 2, 0x3035D9E8);
        g.fill(left, top, left + w, top + h, 0xF2081420);
        g.fill(left, top, left + w, top + 2, 0xFF35D9E8);
        g.fill(left, top + 2, left + 112, top + h, 0xE5102938);
        g.fill(left + 112, top + 2, left + 113, top + h, 0x6635D9E8);
        drawVoidParticles(g, left, top, w, h, pulse);

        g.drawString(this.font, "SPONCLIENT", left + 15, top + 15, 0xFF8AF5FF);
        g.drawString(this.font, "OCEAN VOID  /  1.21.11", left + 15, top + 31, 0xFF91B8C2);
        g.fill(left + 14, top + 48, left + 96, top + 49, 0x5535D9E8);

        drawTab(g, left + 13, top + 66, "HOME", selectedTab == 0, mouseX, mouseY);
        drawTab(g, left + 13, top + 94, "VISUAL", selectedTab == 1, mouseX, mouseY);
        drawTab(g, left + 13, top + 122, "HUD", selectedTab == 2, mouseX, mouseY);
        drawTab(g, left + 13, top + 150, "STYLE", selectedTab == 3, mouseX, mouseY);

        if (selectedTab == 0) {
            heading(g, left, top, "WELCOME BACK", "A calm interface for your Minecraft world.");
            g.drawString(this.font, "Right Shift  /  Toggle this menu", left + 137, top + 100, 0xFF91B8C2);
            g.drawString(this.font, "Visual engine: Ocean Void", left + 137, top + 122, 0xFF8AF5FF);
            g.drawString(this.font, "Animated particles and glass panels are enabled.", left + 137, top + 144, 0xFF91B8C2);
        } else if (selectedTab == 1) {
            heading(g, left, top, "VISUAL ENGINE", "Original effects built for SponClient.");
            toggle(g, left, top, 0, "Ambient particles", VisualSettings.particles, mouseX, mouseY);
            toggle(g, left, top, 1, "Glow accents", VisualSettings.glow, mouseX, mouseY);
            toggle(g, left, top, 2, "Custom crosshair", VisualSettings.customCrosshair, mouseX, mouseY);
            g.drawString(this.font, "Glass-style panels  •  Ocean Void palette", left + 137, top + 183, 0xFF91B8C2);
        } else if (selectedTab == 2) {
            heading(g, left, top, "HUD ELEMENTS", "Choose the information shown in-game.");
            toggle(g, left, top, 0, "FPS Counter", VisualSettings.fps, mouseX, mouseY);
            toggle(g, left, top, 1, "Ping Counter", VisualSettings.ping, mouseX, mouseY);
            toggle(g, left, top, 2, "Coordinates", VisualSettings.coordinates, mouseX, mouseY);
            toggle(g, left, top, 3, "Keystrokes", VisualSettings.keystrokes, mouseX, mouseY);
            toggle(g, left, top, 4, "Potion HUD slot", VisualSettings.potionHud, mouseX, mouseY);
        } else {
            heading(g, left, top, "STYLE PRESET", "SponClient's original color identity.");
            g.fill(left + 137, top + 78, left + 380, top + 116, 0xFF0B1D2A);
            g.fill(left + 137, top + 78, left + 380, top + 81, 0xFF35D9E8);
            g.drawString(this.font, "OCEAN BLUE  +  VOID", left + 150, top + 94, 0xFF8AF5FF);
            g.drawString(this.font, "Soft cyan highlights / deep navy surfaces", left + 137, top + 137, 0xFF91B8C2);
        }

        g.drawString(this.font, "SPONCLIENT  •  RIGHT SHIFT TO CLOSE", left + 14, top + h - 18, 0xFF7199A5);
        super.render(g, mouseX, mouseY, delta);
    }

    private void heading(GuiGraphics g, int left, int top, String title, String subtitle) {
        g.drawString(this.font, title, left + 137, top + 17, 0xFFE8FAFC);
        g.drawString(this.font, subtitle, left + 137, top + 34, 0xFF91B8C2);
    }

    private void drawVoidParticles(GuiGraphics g, int left, int top, int w, int h, float pulse) {
        if (!VisualSettings.particles) return;
        long t = System.currentTimeMillis() / 90L;
        for (int i = 0; i < 26; i++) {
            int x = left + 120 + (int) ((i * 67L + t * (i % 3 + 1)) % (w - 132));
            int y = top + 8 + (int) ((i * 37L + t * (i % 2 + 1)) % (h - 22));
            int alpha = 65 + (int) (pulse * 90);
            g.fill(x, y, x + 2, y + 2, (alpha << 24) | 0x0035D9E8);
        }
    }

    private void drawTab(GuiGraphics g, int x, int y, String label, boolean selected, int mx, int my) {
        boolean hover = mx >= x && mx <= x + 88 && my >= y - 5 && my <= y + 17;
        if (selected || hover) {
            g.fill(x, y - 5, x + 88, y + 17, selected ? 0xFF14566A : 0xAA14566A);
            g.fill(x, y - 5, x + 2, y + 17, 0xFF35D9E8);
        }
        g.drawString(this.font, label, x + 9, y + 2, selected ? 0xFFE8FAFC : 0xFF91B8C2);
    }

    private void toggle(GuiGraphics g, int left, int top, int row, String label, boolean enabled, int mx, int my) {
        int x = left + 137, y = top + 65 + row * 27;
        boolean hover = mx >= x && mx <= x + 245 && my >= y - 5 && my <= y + 17;
        if (hover) g.fill(x - 5, y - 5, x + 245, y + 17, 0x4435D9E8);
        g.drawString(this.font, label, x, y, 0xFFE8FAFC);
        int color = enabled ? 0xFF168DA0 : 0xFF34515C;
        g.fill(x + 203, y - 3, x + 244, y + 11, color);
        g.fill(x + 203, y - 3, x + 244, y - 1, enabled ? 0xFF63F1F7 : 0xFF52717A);
        g.drawCenteredString(this.font, enabled ? "ON" : "OFF", x + 223, y, 0xFFE8FAFC);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) return super.mouseClicked(event, doubleClick);
        int left = this.width / 2 - 215;
        int top = this.height / 2 - 130;
        int mx = (int) event.x(), my = (int) event.y();

        if (mx >= left + 13 && mx <= left + 101) {
            for (int i = 0; i < 4; i++) {
                int y = top + 66 + i * 28;
                if (my >= y - 5 && my <= y + 17) {
                    selectedTab = i;
                    return true;
                }
            }
        }

        if (selectedTab == 1 || selectedTab == 2) {
            for (int i = 0; i < (selectedTab == 1 ? 3 : 5); i++) {
                int y = top + 65 + i * 27;
                if (mx >= left + 137 && mx <= left + 381 && my >= y - 5 && my <= y + 17) {
                    if (selectedTab == 1) {
                        switch (i) {
                            case 0 -> VisualSettings.particles = !VisualSettings.particles;
                            case 1 -> VisualSettings.glow = !VisualSettings.glow;
                            case 2 -> VisualSettings.customCrosshair = !VisualSettings.customCrosshair;
                        }
                    } else {
                        switch (i) {
                            case 0 -> VisualSettings.fps = !VisualSettings.fps;
                            case 1 -> VisualSettings.ping = !VisualSettings.ping;
                            case 2 -> VisualSettings.coordinates = !VisualSettings.coordinates;
                            case 3 -> VisualSettings.keystrokes = !VisualSettings.keystrokes;
                            case 4 -> VisualSettings.potionHud = !VisualSettings.potionHud;
                        }
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
