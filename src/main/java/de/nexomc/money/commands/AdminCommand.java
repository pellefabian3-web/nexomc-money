package de.nexomc.money.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import de.nexomc.money.manager.MoneyManager;

public class AdminCommand implements CommandExecutor {

    private final MoneyManager moneyManager;

    public AdminCommand(MoneyManager moneyManager) {
        this.moneyManager = moneyManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("nexomc.money.admin")) {
            sender.sendMessage("§cDu hast keine Berechtigung für diesen Befehl!");
            return true;
        }

        if (args.length < 4) {
            sender.sendMessage("§cVerwendung: /admin set <Spieler> <Coins> <Premium>");
            return true;
        }

        if (!args[0].equalsIgnoreCase("set")) {
            sender.sendMessage("§cUnbekannter Subbefehl: " + args[0]);
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage("§c" + args[1] + " ist nicht online!");
            return true;
        }

        double coins;
        double premium;

        try {
            coins = Double.parseDouble(args[2]);
            premium = Double.parseDouble(args[3]);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cCoins und Premium müssen Zahlen sein!");
            return true;
        }

        moneyManager.loadOrCreatePlayer(target.getUniqueId());
        moneyManager.getMoneyManager().getCoins(target.getUniqueId());

        sender.sendMessage("§a✓ Coins und Premium von " + target.getName() + " wurden gesetzt!");
        sender.sendMessage("§7Coins: " + coins + " | Premium: " + premium);
        target.sendMessage("§a✓ Dein Geld wurde angepasst!");

        return true;
    }
}