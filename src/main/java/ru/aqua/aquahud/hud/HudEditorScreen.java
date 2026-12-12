package ru.aqua.aquahud.hud;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.aqua.aquahud.config.AquaConfig;
import ru.aqua.aquahud.theme.ThemeManager;

public final class HudEditorScreen extends Screen {
    private boolean dragging;
    private int dragOffsetX, dragOffsetY;
    public HudEditorScreen() { super(Component.literal("AquaHUD HUD Editor")); }
    @Override protected void init() {
        int x = (width - 210) / 2, y = height - 90;
        addRenderableWidget(Button.builder(Component.literal("FPS: " + on(AquaConfig.data.showFps)), b -> {
            AquaConfig.data.showFps = !AquaConfig.data.showFps; AquaConfig.save(); b.setMessage(Component.literal("FPS: " + on(AquaConfig.data.showFps)));
        }).bounds(x, y, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("CPS: " + on(AquaConfig.data.showCps)), b -> {
            AquaConfig.data.showCps = !AquaConfig.data.showCps; AquaConfig.save(); b.setMessage(Component.literal("CPS: " + on(AquaConfig.data.showCps)));
        }).bounds(x + 105, y, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Ping: " + on(AquaConfig.data.showPing)), b -> {
            AquaConfig.data.showPing = !AquaConfig.data.showPing; AquaConfig.save(); b.setMessage(Component.literal("Ping: " + on(AquaConfig.data.showPing)));
        }).bounds(x, y + 24, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Размер +"), b -> {
            AquaConfig.data.hudScale = Math.min(150, AquaConfig.data.hudScale + 10); AquaConfig.save();
        }).bounds(x + 105, y + 24, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Размер −"), b -> {
            AquaConfig.data.hudScale = Math.max(70, AquaConfig.data.hudScale - 10); AquaConfig.save();
        }).bounds(x, y + 48, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Назад"), b -> minecraft.setScreen(new ru.aqua.aquahud.gui.AquaScreen()))
                .bounds(x + 105, y + 48, 100, 20).build());
    }
    private static String on(boolean value) { return value ? "ВКЛ" : "ВЫКЛ"; }
    @Override public void render(GuiGraphics g, int mx, int my, float d) {
        renderBackground(g, mx, my, d);
        g.fill(0, 0, width, height, 0x33000000);
        g.drawCenteredString(font, "Перетаскивай блок HUD мышью", width / 2, 18, -1);
        g.fill(AquaConfig.data.hudX - 4, AquaConfig.data.hudY - 4, AquaConfig.data.hudX + 140, AquaConfig.data.hudY + 48, 0xB8151B28);
        g.drawString(font, "AquaHUD preview", AquaConfig.data.hudX + 4, AquaConfig.data.hudY - 16, 0xFFB9C8D8);
        super.render(g, mx, my, d);
    }
    @Override public boolean mouseClicked(double mx, double my, int button) {
        if (button == 0 && mx >= AquaConfig.data.hudX - 4 && mx <= AquaConfig.data.hudX + 150 &&
                my >= AquaConfig.data.hudY - 4 && my <= AquaConfig.data.hudY + 52) {
            dragging = true; dragOffsetX = (int) mx - AquaConfig.data.hudX; dragOffsetY = (int) my - AquaConfig.data.hudY; return true;
        }
        return super.mouseClicked(mx, my, button);
    }
    @Override public boolean mouseDragged(double mx, double my, int button, double dx, double dy) {
        if (dragging && button == 0) {
            AquaConfig.data.hudX = Math.max(0, Math.min(width - 80, (int) mx - dragOffsetX));
            AquaConfig.data.hudY = Math.max(0, Math.min(height - 70, (int) my - dragOffsetY));
            return true;
        }
        return super.mouseDragged(mx, my, button, dx, dy);
    }
    @Override public boolean mouseReleased(double mx, double my, int button) {
        if (button == 0 && dragging) { dragging = false; AquaConfig.save(); return true; }
        return super.mouseReleased(mx, my, button);
    }
    @Override public boolean isPauseScreen() { return false; }
}
