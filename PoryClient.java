package dev.pory.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class PoryClient implements ClientModInitializer {
    public static final String MOD_ID = "pory";
    public static final ModuleState MODULES = new ModuleState();
    private boolean rightShiftWasDown;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            Identifier.of(MOD_ID, "pory_hud"),
            PoryHud::render
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            boolean down = GLFW.glfwGetKey(
                client.getWindow().getHandle(),
                GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == GLFW.GLFW_PRESS;

            if (down && !rightShiftWasDown && client.currentScreen == null) {
                client.setScreen(new PoryClickGui());
            }
            rightShiftWasDown = down;
        });
    }

    private PoryClient() {}
}
