package com.lunaclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class LunaClient implements ClientModInitializer {

  public static KeyBinding openMenuKey;

 @Override
 public void onInitializeClient() {
 LunaConfig.load();

 openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
  "key.lunaclient.menu",
 InputUtil.Type.KEYSYM,
 GLFW.GLFW_KEY_RIGHT_SHIFT,
 "category.lunaclient"
  ));

 ClientTickEvents.END_CLIENT_TICK.register(client -> {
 while (openMenuKey.wasPressed()) {
 if (client.currentScreen == null) {
  client.setScreen(new LunaMenuScreen());
 }
 }
 });

 EspRenderer.register();

 HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
 MinecraftClient mc = MinecraftClient.getInstance();
 if (mc.player == null || mc.options.hudHidden) return;

  int x = (int) mc.player.getX();
 int y = (int) mc.player.getY();
 int z = (int) mc.player.getZ();
 int fps = mc.getCurrentFps();

 String line1 = "Luna Client";
 String line2 = String.format("XYZ: %d %d %d", x, y, z);
 String line3 = "FPS: " + fps;

  int color = 0xFFFFFF;
 drawContext.drawText(mc.textRenderer, line1, 4, 4, color, true);
 drawContext.drawText(mc.textRenderer, line2, 4, 16, color, true);
 drawContext.drawText(mc.textRenderer, line3, 4, 28, color, true);
  });
 }
}
