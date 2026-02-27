package net.frog;
import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;




public class HeartHarvestConfig {

    public static boolean resetHealthOnDeath = true;
    public static boolean passiveMobsGiveHearts = true;

    private static final Gson GSON = new Gson();

    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("heart_harvest.json");

    public static void load(){
        try{
            if (Files.exists(CONFIG_PATH)) {
                String json = Files.readString(CONFIG_PATH);
                var obj = GSON.fromJson(json, com.google.gson.JsonObject.class);
                resetHealthOnDeath = obj.get("resetHealthOnDeath").getAsBoolean();
                passiveMobsGiveHearts = obj.get("passiveMobsGiveHearts").getAsBoolean();
            } else {
                save();
            }
        } catch (Exception e) {
            HeartHarvest.LOGGER.error("Failed to load Heart Harvest config", e);
        }
    }

    public static void save(){
        try {
            Data data = new Data();
            data.resetHealthOnDeath = HeartHarvestConfig.resetHealthOnDeath;
            data.passiveMobsGiveHearts = HeartHarvestConfig.passiveMobsGiveHearts;
            Files.writeString(CONFIG_PATH, GSON.toJson(data));
        } catch (Exception e) {
            HeartHarvest.LOGGER.error("Failed to save Heart Harvest config", e);
        }
    }

    private static class Data {
        boolean resetHealthOnDeath = true;
        boolean passiveMobsGiveHearts = true;
    }
}
