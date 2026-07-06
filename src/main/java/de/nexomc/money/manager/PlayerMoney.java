package de.nexomc.money.manager;

import java.util.UUID;

public class PlayerMoney {

    private UUID uuid;
    private double coins;      // Hauptwährung
    private double premium;    // Premium-Währung

    public PlayerMoney(UUID uuid, double coins, double premium) {
        this.uuid = uuid;
        this.coins = coins;
        this.premium = premium;
    }

    // ===== GETTER =====

    public UUID getUuid() {
        return uuid;
    }

    public double getCoins() {
        return Math.round(coins * 100.0) / 100.0;
    }

    public double getPremium() {
        return Math.round(premium * 100.0) / 100.0;
    }

    // ===== COINS OPERATIONEN =====

    public void addCoins(double amount) {
        this.coins += Math.abs(amount);
    }

    public void removeCoins(double amount) {
        if (this.coins >= amount) {
            this.coins -= amount;
        }
    }

    public void setCoins(double amount) {
        this.coins = Math.max(0, amount);
    }

    // ===== PREMIUM OPERATIONEN =====

    public void addPremium(double amount) {
        this.premium += Math.abs(amount);
    }

    public void removePremium(double amount) {
        if (this.premium >= amount) {
            this.premium -= amount;
        }
    }

    public void setPremium(double amount) {
        this.premium = Math.max(0, amount);
    }
}