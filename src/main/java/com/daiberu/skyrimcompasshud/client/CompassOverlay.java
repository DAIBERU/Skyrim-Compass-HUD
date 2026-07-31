package com.daiberu.skyrimcompasshud.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public final class CompassOverlay implements IGuiOverlay {
    public static final CompassOverlay INSTANCE = new CompassOverlay();

    private static final String[] LABELS = {"N", "NE", "E", "SE", "S", "SO", "O", "NO"};
    private static final float[] ANGLES = {0f, 45f, 90f, 135f, 180f, 225f, 270f, 315f};

    private CompassOverlay() {}

    @Override
    public void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int screenWidth, int screenHeight) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!ClientEvents.compassVisible || minecraft.options.hideGui || minecraft.player == null) return;

        Font font = minecraft.font;
        float yaw = Mth.lerp(partialTick, minecraft.player.yRotO, minecraft.player.getYRot());
        float bearing = Mth.positiveModulo(yaw + 180.0f, 360.0f);

        int barWidth = Math.min(300, screenWidth - 24);
        int left = (screenWidth - barWidth) / 2;
        int right = left + barWidth;
        int centerX = screenWidth / 2;
        int top = 8;
        int bottom = 34;

        graphics.fill(left, top, right, bottom, 0x78000000);
        graphics.fill(left, bottom - 1, right, bottom, 0x66FFFFFF);

        float visibleDegrees = 110.0f;
        float pixelsPerDegree = barWidth / visibleDegrees;

        // Minor marks every 15 degrees.
        for (int angle = 0; angle < 360; angle += 15) {
            float delta = Mth.wrapDegrees(angle - bearing);
            int x = Math.round(centerX + delta * pixelsPerDegree);
            if (x < left + 4 || x > right - 4) continue;

            boolean major = angle % 45 == 0;
            int markTop = major ? top + 5 : top + 9;
            int markBottom = major ? top + 12 : top + 13;
            int color = major ? 0xFFE7E1D2 : 0x99C8C2B5;
            graphics.fill(x, markTop, x + 1, markBottom, color);
        }

        // Cardinal/intercardinal labels.
        for (int i = 0; i < ANGLES.length; i++) {
            float delta = Mth.wrapDegrees(ANGLES[i] - bearing);
            int x = Math.round(centerX + delta * pixelsPerDegree);
            if (x < left + 12 || x > right - 12) continue;

            String label = LABELS[i];
            int color = Math.abs(delta) < 4.0f ? 0xFFFFF1C7 : 0xFFE7E1D2;
            graphics.drawString(font, label, x - font.width(label) / 2, top + 16, color, true);
        }

        // Fixed center pointer, Skyrim-inspired without copying its assets.
        graphics.fill(centerX, top + 2, centerX + 1, bottom - 3, 0xFFFFD980);
        graphics.fill(centerX - 3, top + 2, centerX + 4, top + 3, 0xFFFFD980);
        graphics.fill(centerX - 2, top + 3, centerX + 3, top + 4, 0xFFFFD980);

        String degrees = Integer.toString(Math.round(bearing) % 360) + "°";
        graphics.drawString(font, degrees, centerX - font.width(degrees) / 2, bottom + 2, 0xCCFFFFFF, true);
    }
}
