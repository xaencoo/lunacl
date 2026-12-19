package com.lunaclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LunaConfig {

 private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
 private static final Path FILE = FabricLoader.getInstance()
 .getConfigDir().resolve("lunaclient.json");

 public static boolean espMobs = true;
 public static boolean espPlayers = true;
 public static int espColor = 0xFF3FA9F5;

 public static void load() {
  try {
 if (Files.exists(FILE)) {
  LunaConfig loaded = GSON.fromJson(Files.readString(FILE), LunaConfig.class);
 if (loaded != null) {
 espMobs = loaded.espMobs;
  espPlayers = loaded.espPlayers;
 espColor = loaded.espColor;
  }
 }
 } catch (IOException ignored) {
  }
 }

 public static void save() {
 try {
 Files.writeString(FILE, GSON.toJson(new LunaConfig()));
 } catch (IOException ignored) {
  }
 }
}
