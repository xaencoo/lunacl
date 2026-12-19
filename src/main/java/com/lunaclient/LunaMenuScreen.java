package com.lunaclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class LunaMenuScreen extends Screen {

 private static final int PANEL_W = 260;
 private static final int PANEL_H = 200;

 public LunaMenuScreen() {
 super(Text.literal("Luna Client"));
  }

 @Override
  protected void init() {
  int cx = this.width / 2;
  int cy = this.height / 2;
 int left = cx - PANEL_W / 2;
 int top = cy - PANEL_H / 2;

  this.addDrawableChild(ButtonWidget.builder(
 toggleText("ESP Mobs", LunaConfig.espMobs),
 b -> {
 LunaConfig.espMobs = !LunaConfig.espMobs;
  LunaConfig.save();
 b.setMessage(toggleText("ESP Mobs", LunaConfig.espMobs));
 }
 ).dimensions(left + 20, top + 60, 220, 20).build());

 this.addDrawableChild(ButtonWidget.builder(
 toggleText("ESP Players", LunaConfig.espPlayers),
 b -> {
 LunaConfig.espPlayers = !LunaConfig.espPlayers;
  LunaConfig.save();
 b.setMessage(toggleText("ESP Players", LunaConfig.espPlayers));
 }
  ).dimensions(left + 20, top + 90, 220, 20).build());

 this.addDrawableChild(ButtonWidget.builder(
 Text.literal("Закрыть"),
 b -> this.close()
 ).dimensions(left + 20, top + PANEL_H - 40, 220, 20).build());
 }

 private static Text toggleText(String name, boolean on) {
 return Text.literal(name + ": " + (on ? "ON" : "OFF"));
 }

 @Override
 public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
 // размытие фона — эффект "жидкого стекла"
 this.renderBackground(ctx, mouseX, mouseY, delta);

 int cx = this.width / 2;
  int cy = this.height / 2;
 int left = cx - PANEL_W / 2;
 int top = cy - PANEL_H / 2;

  // внешняя подсветка (мягкий градиент)
 ctx.fillGradient(left - 2, top - 2, left + PANEL_W + 2, top + PANEL_H + 2,
 0x33FFFFFF, 0x11FFFFFF);
 // стеклянная панель
 ctx.fillGradient(left, top, left + PANEL_W, top + PANEL_H,
 0xAA1A1F2B, 0xAA0E1118);
 // верхний блик
  ctx.fillGradient(left, top, left + PANEL_W, top + 24,
 0x55FFFFFF, 0x00FFFFFF);
 // тонкая рамка
 ctx.drawBorder(left, top, PANEL_W, PANEL_H, 0x66FFFFFF);

 ctx.drawCenteredTextWithShadow(this.textRenderer,
 Text.literal("Luna Client"), cx, top + 12, 0xFFFFFF);

 super.render(ctx, mouseX, mouseY, delta);
  }

 @Override
  public boolean shouldPause() {
 return false;
 }
}
