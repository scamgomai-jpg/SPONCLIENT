package com.sponclient;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;

public final class SponHud {
    private SponHud() {}

    public static void register() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("sponclient", "visual_hud"),
            SponHud::render
        );
    }

    private static void render(GuiGraphics g, net.minecraft.client.DeltaTracker tickCounter) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;

        int y = 10;
        if (VisualSettings.fps) {
            y = panel(g, mc, "FPS", Integer.toString(mc.getFps()), 10, y);
        }
        if (VisualSettings.ping && mc.getConnection() != null) {
            var info = mc.getConnection().getPlayerInfo(mc.player.getUUID());
            if (info != null) y = panel(g, mc, "PING", info.getLatency() + " ms", 10, y);
        }
        if (VisualSettings.coordinates) {
            String xyz = String.format(Locale.ROOT, "%.1f  /  %.1f  /  %.1f",
                mc.player.getX(), mc.player.getY(), mc.player.getZ());
            y = panel(g, mc, "XYZ", xyz, 10, y);
        }
        if (VisualSettings.potionHud) {
            y = panel(g, mc, "EFFECTS", Integer.toString(mc.player.getActiveEffects().size()), 10, y);
        }

        if (VisualSettings.keystrokes) {
            int x = 10;
            int bottom = mc.getWindow().getGuiScaledHeight() - 66;
            key(g, mc, "W", x + 24, bottom, mc.options.keyUp.isDown());
            key(g, mc, "A", x, bottom + 22, mc.options.keyLeft.isDown());
            key(g, mc, "S", x + 24, bottom + 22, mc.options.keyDown.isDown());
            key(g, mc, "D", x + 48, bottom + 22, mc.options.keyRight.isDown());
        }

        if (VisualSettings.customCrosshair && mc.options.getCameraType().isFirstPerson()) {
            int cx = mc.getWindow().getGuiScaledWidth() / 2;
            int cy = mc.getWindow().getGuiScaledHeight() / 2;
            g.fill(cx - 5, cy, cx - 2, cy + 1, 0xCC35D9E8);
            g.fill(cx + 2, cy, cx + 5, cy + 1, 0xCC35D9E8);
            g.fill(cx, cy - 5, cx + 1, cy - 2, 0xCC35D9E8);
            g.fill(cx, cy + 2, cx + 1, cy + 5, 0xCC35D9E8);
        }
    }

    private static int panel(GuiGraphics g, Minecraft mc, String label, String value, int x, int y) {
        int width = Math.max(82, mc.font.width(label + "  " + value) + 18);
        if (VisualSettings.glow) {
            g.fill(x - 2, y - 2, x + width + 2, y + 20, 0x2235D9E8);
        }
        g.fill(x, y, x + width, y + 16, 0xC9081420);
        g.fill(x, y, x + 2, y + 16, 0xFF35D9E8);
        g.drawString(mc.font, label, x + 7, y + 4, 0xFF8AF5FF);
        g.drawString(mc.font, value, x + 7 + mc.font.width(label) + 8, y + 4, 0xFFE8FAFC);
        return y + 21;
    }

    private static void key(GuiGraphics g, Minecraft mc, String label, int x, int y, boolean down) {
        int fill = down ? 0xFF168DA0 : 0xC9081420;
        g.fill(x, y, x + 20, y + 19, fill);
        g.fill(x, y, x + 20, y + 1, 0xFF35D9E8);
        g.drawCenteredString(mc.font, label, x + 10, y + 5, 0xFFE8FAFC);
    }
}
