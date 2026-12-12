package ru.aqua.aquahud.theme;

import ru.aqua.aquahud.config.AquaConfig;

public final class ThemeManager {
    private ThemeManager() {}
    public static int primary() { return AquaConfig.data.accent; }
    public static int secondary() { return AquaConfig.data.secondary; }
    public static int panel() {
        int a = Math.max(0, Math.min(255, Math.round(AquaConfig.data.opacity * 255)));
        return (a << 24) | 0x00151B28;
    }
    public static void preset(String name) {
        AquaConfig.data.theme = name;
        switch (name) {
            case "Black & Red" -> { AquaConfig.data.accent = 0xFFFF4B5C; AquaConfig.data.secondary = 0xFF8A1424; }
            case "Ocean" -> { AquaConfig.data.accent = 0xFF42D9FF; AquaConfig.data.secondary = 0xFF466CFF; }
            case "Violet" -> { AquaConfig.data.accent = 0xFFB78CFF; AquaConfig.data.secondary = 0xFF6D4AFF; }
            default -> { AquaConfig.data.accent = 0xFF55C8FF; AquaConfig.data.secondary = 0xFF8C6BFF; }
        }
        AquaConfig.save();
    }
}
