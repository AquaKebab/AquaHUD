package ru.aqua.aquahud.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import ru.aqua.aquahud.config.AquaConfig;
import ru.aqua.aquahud.theme.ThemeManager;

public final class HudRenderer {
    private static long lastClick;
    private static int cps;
    private static int ping = -1;
    private HudRenderer() {}

    public static void registerClick() {
        long now = System.currentTimeMillis();
        if (now - lastClick <= 1000) cps++;
        else cps = 1;
        lastClick = now;
    }

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui) return;
        int x = AquaConfig.data.hudX, y = AquaConfig.data.hudY;
        int line = 0;
        if (AquaConfig.data.showFps) {
            draw(g, x, y + line++ * 14, "FPS: " + mc.getFps());
        }
        if (AquaConfig.data.showCps) {
            if (System.currentTimeMillis() - lastClick > 1000) cps = 0;
            draw(g, x, y + line++ * 14, "CPS: " + cps);
        }
        if (AquaConfig.data.showPing) {
            if (mc.getConnection() != null && mc.player != null) {
                var info = mc.getConnection().getPlayerInfo(mc.player.getUUID());
                if (info != null) ping = info.getLatency();
            } else ping = -1;
            draw(g, x, y + line * 14, "Ping: " + (ping < 0 ? "—" : ping + " ms"));
        }
    }

    private static void draw(GuiGraphics g, int x, int y, String text) {
        int w = Minecraft.getInstance().font.width(text) + 12;
        g.fill(x, y, x + w, y + 12, ThemeManager.panel());
        g.fill(x, y, x + 2, y + 12, ThemeManager.primary());
        g.drawString(Minecraft.getInstance().font, text, x + 6, y + 2, 0xFFFFFFFF, false);
    }
}
