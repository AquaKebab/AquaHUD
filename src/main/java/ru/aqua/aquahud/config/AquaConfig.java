package ru.aqua.aquahud.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public final class AquaConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aquahud.json");
    public static Data data = new Data();

    private AquaConfig() {}

    public static void load() {
        try {
            if (Files.exists(FILE)) data = GSON.fromJson(Files.readString(FILE), Data.class);
            if (data == null) data = new Data();
        } catch (Exception ignored) { data = new Data(); }
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(data));
        } catch (Exception ignored) {}
    }

    public static final class Data {
        public String theme = "Liquid Glass";
        public int accent = 0xFF55C8FF;
        public int secondary = 0xFF8C6BFF;
        public float opacity = 0.72f;
        public boolean gradient = true;
        public boolean showFps = true;
        public boolean showCps = true;
        public boolean showPing = true;
        public boolean lowGraphics = false;
        public int hudX = 8;
        public int hudY = 8;
        public int hudScale = 100;
        public int maxFpsBeforeOptimize = -1;
        public int renderDistanceBeforeOptimize = -1;
    }
}
