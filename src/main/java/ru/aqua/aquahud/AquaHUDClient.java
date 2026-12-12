package ru.aqua.aquahud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import ru.aqua.aquahud.config.AquaConfig;
import ru.aqua.aquahud.gui.AquaScreen;
import ru.aqua.aquahud.hud.HudEditorScreen;
import ru.aqua.aquahud.hud.HudRenderer;

public final class AquaHUDClient implements ClientModInitializer {
    public static final String MOD_ID = "aquahud";
    private static KeyMapping openMenuKey;
    private static KeyMapping hudEditorKey;

    @Override
    public void onInitializeClient() {
        AquaConfig.load();
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.aquahud.open_menu", GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC));
        hudEditorKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.aquahud.hud_editor", GLFW.GLFW_KEY_H,
                KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) client.setScreen(new AquaScreen());
            while (hudEditorKey.consumeClick()) client.setScreen(new HudEditorScreen());
        });

        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath(MOD_ID, "widgets"),
                (graphics, tickCounter) -> HudRenderer.render(graphics));
    }

    public static Minecraft client() {
        return Minecraft.getInstance();
    }
}
