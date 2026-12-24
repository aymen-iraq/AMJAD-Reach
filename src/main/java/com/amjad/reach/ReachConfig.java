package com.amjad.reach;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ReachConfig {
    public static final float MIN = 1.0F;
    public static final float MAX = 1000.0F;
    private static float reach = 5.0F;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("amjad-reach.json");

    private ReachConfig() {}
    public static float getReach() { return reach; }
    public static void setReach(float value) {
        reach = Math.max(MIN, Math.min(MAX, value));
        save();
    }
    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            String json = new String(Files.readAllBytes(FILE), StandardCharsets.UTF_8);
            Matcher matcher = Pattern.compile("\\\"reach\\\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)").matcher(json);
            if (matcher.find()) reach = Math.max(MIN, Math.min(MAX, Float.parseFloat(matcher.group(1))));
        } catch (Exception ignored) { reach = 5.0F; }
    }
    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.write(FILE, ("{\n  \"reach\": " + reach + "\n}\n").getBytes(StandardCharsets.UTF_8));
        } catch (IOException exception) {
            System.err.println("[AMJAD Reach] Could not save config: " + exception.getMessage());
        }
    }
}
