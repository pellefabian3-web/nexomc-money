package de.nexomc.money.manager;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MoneyManager {

    private final JavaPlugin plugin;
    private final File dataFolder;
    private final Gson gson;
    private final Map<UUID, PlayerMoney> playerData = new HashMap<>();

    public MoneyManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.dataFolder = new File(plugin.getDataFolder(), "player-data");
        this.gson = new GsonBuilder().setPrettyPrinting().create();

        if (!this.dataFolder.exists()) {
            this.dataFolder.mkdirs();
        }
    }

    /**
     * Laden oder Erstellen von Spielerdaten
     */
    public void loadOrCreatePlayer(UUID uuid) {
        File playerFile = new File(dataFolder, uuid + ".json");

        if (playerFile.exists()) {
            try (FileReader reader = new FileReader(playerFile)) {
                PlayerMoney data = gson.fromJson(reader, PlayerMoney.class);
                playerData.put(uuid, data);
            } catch (IOException e) {
                plugin.getLogger().warning("Fehler beim Laden von " + uuid + ": " + e.getMessage());
            }
        } else {
            // Neue Spielerdaten erstellen
            PlayerMoney newData = new PlayerMoney(uuid, 1000.0, 50.0);
            playerData.put(uuid, newData);
            savePlayer(uuid);
        }
    }

    /**
     * Speichere einen einzelnen Spieler
     */
    public void savePlayer(UUID uuid) {
        if (!playerData.containsKey(uuid)) return;

        File playerFile = new File(dataFolder, uuid + ".json");
        try (FileWriter writer = new FileWriter(playerFile)) {
            gson.toJson(playerData.get(uuid), writer);
        } catch (IOException e) {
            plugin.getLogger().warning("Fehler beim Speichern von " + uuid + ": " + e.getMessage());
        }
    }

    /**
     * Speichere alle Spieler
     */
    public void saveAllData() {
        for (UUID uuid : playerData.keySet()) {
            savePlayer(uuid);
        }
    }

    // ===== COINS METHODEN =====

    public double getCoins(UUID uuid) {
        loadOrCreatePlayer(uuid);
        return playerData.get(uuid).getCoins();
    }

    public void addCoins(UUID uuid, double amount) {
        loadOrCreatePlayer(uuid);
        playerData.get(uuid).addCoins(amount);
        savePlayer(uuid);
    }

    public void removeCoins(UUID uuid, double amount) {
        loadOrCreatePlayer(uuid);
        PlayerMoney data = playerData.get(uuid);
        if (data.getCoins() >= amount) {
            data.removeCoins(amount);
            savePlayer(uuid);
        }
    }

    public boolean hasCoins(UUID uuid, double amount) {
        loadOrCreatePlayer(uuid);
        return playerData.get(uuid).getCoins() >= amount;
    }

    // ===== PREMIUM CURRENCY METHODEN =====

    public double getPremium(UUID uuid) {
        loadOrCreatePlayer(uuid);
        return playerData.get(uuid).getPremium();
    }

    public void addPremium(UUID uuid, double amount) {
        loadOrCreatePlayer(uuid);
        playerData.get(uuid).addPremium(amount);
        savePlayer(uuid);
    }

    public void removePremium(UUID uuid, double amount) {
        loadOrCreatePlayer(uuid);
        PlayerMoney data = playerData.get(uuid);
        if (data.getPremium() >= amount) {
            data.removePremium(amount);
            savePlayer(uuid);
        }
    }

    public boolean hasPremium(UUID uuid, double amount) {
        loadOrCreatePlayer(uuid);
        return playerData.get(uuid).getPremium() >= amount;
    }
}