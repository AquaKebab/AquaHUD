package ru.aqua.aquahud.theme;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.aqua.aquahud.config.AquaConfig;

public final class ThemeEditorScreen extends Screen {
    public ThemeEditorScreen() { super(Component.literal("AquaHUD Theme Editor")); }
    @Override protected void init() {
        int x = (width - 210) / 2, y = height / 2 - 75;
        String[] names = {"Liquid Glass", "Black & Red", "Ocean", "Violet"};
        for (int i = 0; i < names.length; i++) {
            final String name = names[i];
            addRenderableWidget(Button.builder(Component.literal(name), b -> {
                ThemeManager.preset(name);
                clearWidgets();
                init();
            }).bounds(x, y + i * 24, 210, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Меньше прозрачности"), b -> {
            AquaConfig.data.opacity = Math.max(0.25f, AquaConfig.data.opacity - 0.08f); AquaConfig.save();
        }).bounds(x, y + 102, 210, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Больше прозрачности"), b -> {
            AquaConfig.data.opacity = Math.min(0.95f, AquaConfig.data.opacity + 0.08f); AquaConfig.save();
        }).bounds(x, y + 126, 210, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Градиент: " + (AquaConfig.data.gradient ? "ВКЛ" : "ВЫКЛ")), b -> {
            AquaConfig.data.gradient = !AquaConfig.data.gradient; AquaConfig.save(); b.setMessage(Component.literal("Градиент: " + (AquaConfig.data.gradient ? "ВКЛ" : "ВЫКЛ")));
        }).bounds(x, y + 150, 210, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Назад"), b -> minecraft.setScreen(new ru.aqua.aquahud.gui.AquaScreen()))
                .bounds(x, y + 174, 210, 20).build());
    }
    @Override public void render(GuiGraphics g, int mx, int my, float d) {
        renderBackground(g, mx, my, d);
        int x = (width - 240) / 2, y = height / 2 - 100;
        g.fill(x, y, x + 240, y + 285, 0xC8151B28);
        g.fill(x, y, x + 240, y + 2, ThemeManager.primary());
        g.drawCenteredString(font, "Редактор цветовых тем", width / 2, y + 10, -1);
        g.drawString(font, "Прозрачность: " + Math.round(AquaConfig.data.opacity * 100) + "%", x + 16, y + 252, 0xFFE0E8F0);
        super.render(g, mx, my, d);
    }
    @Override public boolean isPauseScreen() { return false; }
}
