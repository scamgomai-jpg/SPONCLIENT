package com.sponclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SponScreen extends Screen {

    public SponScreen() {
        super(Component.literal("SPONCLIENT"));
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {
        this.renderBackground(graphics, mouseX, mouseY, delta);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        graphics.fill(
            centerX - 150, centerY - 105,
            centerX + 150, centerY + 105,
            0xE5101020
        );

        graphics.drawCenteredString(
            this.font,
            "SPONCLIENT",
            centerX,
            centerY - 85,
            0xFFB56CFF
        );

        graphics.drawCenteredString(
            this.font,
            "Welcome to SPONCLIENT",
            centerX,
            centerY - 45,
            0xFFFFFFFF
        );

        graphics.drawCenteredString(
            this.font,
            "Right Shift - Close Menu",
            centerX,
            centerY + 75,
            0xFFAAAAAA
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
