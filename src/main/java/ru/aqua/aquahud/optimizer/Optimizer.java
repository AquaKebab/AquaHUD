package ru.aqua.aquahud.optimizer;

import net.minecraft.client.Minecraft;
import ru.aqua.aquahud.config.AquaConfig;

public final class Optimizer {
    private Optimizer() {}

    public static void applySafePreset() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options == null) return;
        if (AquaConfig.data.maxFpsBeforeOptimize < 0) {
            AquaConfig.data.maxFpsBeforeOptimize = mc.options.framerateLimit().get();
            AquaConfig.data.renderDistanceBeforeOptimize = mc.options.renderDistance().get();
        }
        mc.options.renderDistance().set(Math.min(mc.options.renderDistance().get(), 8));
        mc.options.simulationDistance().set(Math.min(mc.options.simulationDistance().get(), 5));
        mc.options.entityDistanceScaling().set(Math.min(mc.options.entityDistanceScaling().get(), 0.75));
        mc.options.framerateLimit().set(60);
        AquaConfig.data.lowGraphics = true;
        AquaConfig.save();
        mc.options.save();
    }

    public static void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options == null) return;
        if (AquaConfig.data.maxFpsBeforeOptimize >= 0) {
            mc.options.framerateLimit().set(AquaConfig.data.maxFpsBeforeOptimize);
            AquaConfig.data.maxFpsBeforeOptimize = -1;
        }
        if (AquaConfig.data.renderDistanceBeforeOptimize >= 0) {
            mc.options.renderDistance().set(AquaConfig.data.renderDistanceBeforeOptimize);
            AquaConfig.data.renderDistanceBeforeOptimize = -1;
        }
        mc.options.save();
        AquaConfig.data.lowGraphics = false;
        AquaConfig.save();
    }
}
