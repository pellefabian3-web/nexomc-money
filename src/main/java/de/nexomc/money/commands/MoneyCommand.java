package de.nexomc.money.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import de.nexomc.money.manager.MoneyManager;

public class MoneyCommand implements CommandExecutor {

    private final MoneyManager moneyManager;

    public MoneyCommand(MoneyManager moneyManager) {
        this.moneyManager = moneyManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cDieser Befehl kann nur von Spielern ausgeführt werden!");
            return true;
        }

        Player player = (Player) sender;
        double coins = moneyManager.getCoins(player.getUniqueId());
        double premium = moneyManager.getPremium(player.getUniqueId());

        player.sendMessage("");
        player.sendMessage("§6═══════════════════════════════════════");
        player.sendMessage("§6     💰 NexoMC Money System 💰");
        player.sendMessage("§6═══════════════════════════════════════");
        player.sendMessage("§7Spieler: §e" + player.getName());
        player.sendMessage("");
        player.sendMessage("§bCoins: §f" + coins + " 🪙");
        player.sendMessage("§dPremium: §f" + premium + " ✨");
        player.sendMessage("");
        player.sendMessage("§6═══════════════════════════════════════");
        player.sendMessage("");

        return true;
    }
}