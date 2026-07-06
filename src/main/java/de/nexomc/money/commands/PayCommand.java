package de.nexomc.money.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import de.nexomc.money.manager.MoneyManager;

public class PayCommand implements CommandExecutor {

    private final MoneyManager moneyManager;

    public PayCommand(MoneyManager moneyManager) {
        this.moneyManager = moneyManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cDieser Befehl kann nur von Spielern ausgeführt werden!");
            return true;
        }

        Player player = (Player) sender;

        if (args.length < 2) {
            player.sendMessage("§cVerwendung: /pay <Spieler> <Betrag>");
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null || !target.isOnline()) {
            player.sendMessage("§c" + args[0] + " ist nicht online!");
            return true;
        }

        if (target.equals(player)) {
            player.sendMessage("§cDu kannst dir selbst kein Geld geben!");
            return true;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[1]);
        } catch (NumberFormatException e) {
            player.sendMessage("§c'" + args[1] + "' ist keine gültige Zahl!");
            return true;
        }

        if (amount <= 0) {
            player.sendMessage("§cDer Betrag muss größer als 0 sein!");
            return true;
        }

        if (!moneyManager.hasCoins(player.getUniqueId(), amount)) {
            player.sendMessage("§cDu hast nicht genug Coins! Du hast: " + moneyManager.getCoins(player.getUniqueId()));
            return true;
        }

        moneyManager.removeCoins(player.getUniqueId(), amount);
        moneyManager.addCoins(target.getUniqueId(), amount);

        player.sendMessage("§a✓ Du hast " + target.getName() + " §a" + amount + " Coins gegeben!");
        target.sendMessage("§a✓ Du hast " + amount + " Coins von " + player.getName() + " §aerhalten!");

        return true;
    }
}