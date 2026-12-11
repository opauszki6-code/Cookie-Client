package gg.cookieclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class CookieClient implements ClientModInitializer {
    public static boolean hudEnabled = true;
    public static boolean coordinates = true;
    public static boolean fullbright = false;
    private static KeyBinding menuKey;
    private static KeyBinding hudKey;
    private static KeyBinding fullbrightKey;
    private static double oldGamma = 1.0;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cookieclient.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC));
        hudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cookieclient.hud", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H,
                KeyBinding.Category.MISC));
        fullbrightKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.cookieclient.fullbright", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_B,
                KeyBinding.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new CookieScreen());
                else client.setScreen(null);
            }
            while (hudKey.wasPressed()) hudEnabled = !hudEnabled;
            while (fullbrightKey.wasPressed()) {
                fullbright = !fullbright;
                if (client.player != null) {
                    client.player.sendMessage(Text.literal("COOKIE CLIENT: Fullbright " + (fullbright ? "ON" : "OFF")), true);
                }
            }

            if (client.options != null) {
                if (fullbright) client.options.getGamma().setValue(16.0);
                else if (client.options.getGamma().getValue() == 16.0) client.options.getGamma().setValue(1.0);
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!hudEnabled || client.player == null) return;

            int y = 8;
            drawContext.drawText(client.textRenderer, Text.literal("COOKIE CLIENT")
                    .withColor(0xFFFFB347), 8, y, 0xFFFFFF, true);
            y += 12;
            drawContext.drawText(client.textRenderer, Text.literal("FPS: " + client.getCurrentFps()), 8, y, 0xFFFFFF, true);
            y += 12;
            if (coordinates) {
                String xyz = String.format("XYZ: %.1f / %.1f / %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ());
                drawContext.drawText(client.textRenderer, Text.literal(xyz), 8, y, 0xFFFFFF, true);
            }
        });
    }
}
