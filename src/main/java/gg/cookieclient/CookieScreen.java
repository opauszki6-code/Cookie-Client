package gg.cookieclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class CookieScreen extends Screen {
    public CookieScreen() {
        super(Text.literal("COOKIE CLIENT"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int top = this.height / 2 - 60;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD: " + (CookieClient.hudEnabled ? "ON" : "OFF")),
                button -> {
                    CookieClient.hudEnabled = !CookieClient.hudEnabled;
                    button.setMessage(Text.literal("HUD: " + (CookieClient.hudEnabled ? "ON" : "OFF")));
                }).dimensions(cx - 100, top, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Coordinates: " + (CookieClient.coordinates ? "ON" : "OFF")),
                button -> {
                    CookieClient.coordinates = !CookieClient.coordinates;
                    button.setMessage(Text.literal("Coordinates: " + (CookieClient.coordinates ? "ON" : "OFF")));
                }).dimensions(cx - 100, top + 25, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Fullbright: " + (CookieClient.fullbright ? "ON" : "OFF")),
                button -> {
                    CookieClient.fullbright = !CookieClient.fullbright;
                    button.setMessage(Text.literal("Fullbright: " + (CookieClient.fullbright ? "ON" : "OFF")));
                }).dimensions(cx - 100, top + 50, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(cx - 100, top + 80, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 85, 0xFFFFB347);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
