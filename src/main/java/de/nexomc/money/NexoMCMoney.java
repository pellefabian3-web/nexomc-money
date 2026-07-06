package de.nexomc.money;

import org.bukkit.plugin.java.JavaPlugin;
import de.nexomc.money.manager.MoneyManager;
import de.nexomc.money.commands.MoneyCommand;
import de.nexomc.money.commands.PayCommand;
import de.nexomc.money.commands.AdminCommand;
import de.nexomc.money.commands.JokeCommand;
import de.nexomc.money.listener.JoinListener;

public class NexoMCMoney extends JavaPlugin {

    private MoneyManager moneyManager;

    @Override
    public void onEnable() {
        getLogger().info("══════════════════════════════════════════════════════════════");
        getLogger().info("   NexoMC Money Plugin wird aktiviert...");
        getLogger().info("══════════════════════════════════════════════════════════════");

        // Initialisiere den Money Manager
        moneyManager = new MoneyManager(this);

        // Registriere Commands
        getCommand("money").setExecutor(new MoneyCommand(moneyManager));
        getCommand("pay").setExecutor(new PayCommand(moneyManager));
        getCommand("admin").setExecutor(new AdminCommand(moneyManager));
        getCommand("joke").setExecutor(new JokeCommand());

        // Registriere Listener
        getServer().getPluginManager().registerEvents(new JoinListener(moneyManager), this);

        getLogger().info("✓ NexoMC Money Plugin erfolgreich aktiviert!");
        getLogger().info("✓ Joke Generator integriert!");
        getLogger().info("══════════════════════════════════════════════════════════════");
    }

    @Override
    public void onDisable() {
        getLogger().info("══════════════════════════════════════════════════════════════");
        getLogger().info("   NexoMC Money Plugin wird deaktiviert...");
        if (moneyManager != null) {
            moneyManager.saveAllData();
            getLogger().info("✓ Alle Daten gespeichert!");
        }
        getLogger().info("══════════════════════════════════════════════════════════════");
    }

    public MoneyManager getMoneyManager() {
        return moneyManager;
    }
}