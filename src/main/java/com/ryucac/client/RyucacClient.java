package com.ryucac.client;

import com.ryucac.client.config.ConfigManager;
import com.ryucac.client.gui.RyucacClickGuiScreen;
import com.ryucac.client.module.ClientModules;
import com.ryucac.client.module.Module;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Clean-room client starter with local HUD utilities. */
public final class RyucacClient implements ClientModInitializer {
    private static final int HUD_COLOR = 0xFFE8D6FF;
    private static final int ACCENT = 0xFFB56CFF;

    private static KeyBinding clickGuiKey;

    @Override
    public void onInitializeClient() {
        ConfigManager.load();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ryucacclient.click_gui", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new RyucacClickGuiScreen());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;
            renderLeftHud(drawContext, client);
            renderArrayList(drawContext, client);
        });
    }

    private static void renderLeftHud(DrawContext ctx, MinecraftClient client) {
        int y = 8;
        if (ClientModules.WATERMARK.isEnabled()) {
            ctx.drawTextWithShadow(client.textRenderer, Text.literal("Ryucac Client"), 8, y, ACCENT);
            y += 14;
        }
        if (ClientModules.COORDINATES.isEnabled()) {
            String xyz = String.format("XYZ: %.1f / %.1f / %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
            ctx.drawTextWithShadow(client.textRenderer, Text.literal(xyz), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.FPS.isEnabled()) {
            ctx.drawTextWithShadow(client.textRenderer, Text.literal("FPS: " + client.getCurrentFps()), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.PING.isEnabled()) {
            PlayerListEntry entry = client.getNetworkHandler() == null
                    ? null : client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            String ping = entry == null ? "Ping: --" : "Ping: " + entry.getLatency() + " ms";
            ctx.drawTextWithShadow(client.textRenderer, Text.literal(ping), 8, y, HUD_COLOR);
            y += 12;
        }
        if (ClientModules.DIRECTION.isEnabled()) {
            float yaw = client.player.getYaw() % 360.0F;
            if (yaw < 0) yaw += 360.0F;
            String[] directions = {"South", "South-West", "West", "North-West", "North", "North-East", "East", "South-East"};
            int index = Math.round(yaw / 45.0F) % 8;
            ctx.drawTextWithShadow(client.textRenderer, Text.literal("Facing: " + directions[index]), 8, y, HUD_COLOR);
        }
    }

    private static void renderArrayList(DrawContext ctx, MinecraftClient client) {
        if (!ClientModules.ARRAY_LIST.isEnabled()) return;

        List<Module> active = new ArrayList<>();
        for (Module module : ClientModules.ALL) {
            if (module.isEnabled()) active.add(module);
        }
        active.sort(Comparator.comparingInt((Module m) -> client.textRenderer.getWidth(m.name())).reversed());

        int screenW = client.getWindow().getScaledWidth();
        int y = 4;
        for (Module module : active) {
            int w = client.textRenderer.getWidth(module.name());
            int x = screenW - w - 8;
            ctx.fill(x - 3, y - 1, screenW - 2, y + 10, 0x90121020);
            ctx.fill(screenW - 4, y - 1, screenW - 2, y + 10, ACCENT);
            ctx.drawTextWithShadow(client.textRenderer, Text.literal(module.name()), x, y + 1, HUD_COLOR);
            y += 11;
        }
    }
}
