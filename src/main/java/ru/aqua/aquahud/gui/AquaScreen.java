package ru.aqua.aquahud.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.aqua.aquahud.config.AquaConfig;
import ru.aqua.aquahud.hud.HudEditorScreen;
import ru.aqua.aquahud.optimizer.Optimizer;
import ru.aqua.aquahud.theme.ThemeEditorScreen;

public final class AquaScreen extends Screen {
    public AquaScreen() { super(Component.literal("AquaHUD")); }

    @Override
    protected void init() {
        int w = 190, x = (width - w) / 2, y = height / 2 - 68;
        addRenderableWidget(Button.builder(Component.literal("Редактор тем"), b -> minecraft.setScreen(new ThemeEditorScreen()))
                .bounds(x, y, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Редактор HUD"), b -> minecraft.setScreen(new HudEditorScreen()))
                .bounds(x, y + 25, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Оптимизировать"), b -> {
            Optimizer.applySafePreset();
            b.setMessage(Component.literal("Оптимизация применена"));
        }).bounds(x, y + 50, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Восстановить настройки"), b -> {
            Optimizer.restore();
            b.setMessage(Component.literal("Настройки восстановлены"));
        }).bounds(x, y + 75, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
                .bounds(x, y + 100, w, 20).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        int x = (width - 230) / 2, y = height / 2 - 95;
        g.fill(x, y, x + 230, y + 220, 0xC8151B28);
        g.fill(x, y, x + 230, y + 2, ru.aqua.aquahud.theme.ThemeManager.primary());
        g.drawCenteredString(font, "AquaHUD", width / 2, y + 12, 0xFFFFFFFF);
        g.drawCenteredString(font, "Liquid Glass • lightweight client HUD", width / 2, y + 29, 0xFFB9C8D8);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override public boolean isPauseScreen() { return false; }
}
