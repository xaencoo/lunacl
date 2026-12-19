package com.lunaclient;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class EspRenderer {

 public static void register() {
 WorldRenderEvents.AFTER_ENTITIES.register(context -> {
 MinecraftClient mc = MinecraftClient.getInstance();
  if (mc.world == null || mc.player == null) return;
 if (!LunaConfig.espMobs && !LunaConfig.espPlayers) return;

 MatrixStack matrices = context.matrixStack();
 if (matrices == null) return;
 Vec3d camPos = context.camera().getPos();
 VertexConsumerProvider consumers = context.consumers();
 if (consumers == null) return;

 for (Entity entity : mc.world.getEntities()) {
 if (!(entity instanceof LivingEntity living)) continue;
 if (entity == mc.player) continue;

 boolean isPlayer = entity instanceof PlayerEntity;
 boolean isMob = entity instanceof MobEntity;
 if (isPlayer && !LunaConfig.espPlayers) continue;
 if (isMob && !LunaConfig.espMobs) continue;
 if (!isPlayer && !isMob) continue;

 Box box = living.getBoundingBox().offset(-camPos.x, -camPos.y, -camPos.z);
 drawBox(matrices, consumers, box, LunaConfig.espColor);
  }
 });
 }

 private static void drawBox(MatrixStack matrices, VertexConsumerProvider consumers, Box box, int color) {
 matrices.push();
 Matrix4f mat = matrices.peek().getPositionMatrix();
 VertexConsumer vc = consumers.getBuffer(RenderLayer.getLines());

 float r = ((color >> 16) & 0xFF) / 255f;
 float g = ((color >> 8) & 0xFF) / 255f;
  float b = (color & 0xFF) / 255f;
 float a = 1f;

 float x1 = (float) box.minX, y1 = (float) box.minY, z1 = (float) box.minZ;
 float x2 = (float) box.maxX, y2 = (float) box.maxY, z2 = (float) box.maxZ;

 // нижняя грань
 line(vc, mat, x1, y1, z1, x2, y1, z1, r, g, b, a);
 line(vc, mat, x2, y1, z1, x2, y1, z2, r, g, b, a);
 line(vc, mat, x2, y1, z2, x1, y1, z2, r, g, b, a);
 line(vc, mat, x1, y1, z2, x1, y1, z1, r, g, b, a);
 // верхняя грань
  line(vc, mat, x1, y2, z1, x2, y2, z1, r, g, b, a);
 line(vc, mat, x2, y2, z1, x2, y2, z2, r, g, b, a);
  line(vc, mat, x2, y2, z2, x1, y2, z2, r, g, b, a);
 line(vc, mat, x1, y2, z2, x1, y2, z1, r, g, b, a);
  // вертикали
 line(vc, mat, x1, y1, z1, x1, y2, z1, r, g, b, a);
 line(vc, mat, x2, y1, z1, x2, y2, z1, r, g, b, a);
 line(vc, mat, x2, y1, z2, x2, y2, z2, r, g, b, a);
 line(vc, mat, x1, y1, z2, x1, y2, z2, r, g, b, a);

 matrices.pop();
 }

 private static void line(VertexConsumer vc, Matrix4f mat,
  float x1, float y1, float z1,
 float x2, float y2, float z2,
 float r, float g, float b, float a) {
 vc.vertex(mat, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
 vc.vertex(mat, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
 }
}
