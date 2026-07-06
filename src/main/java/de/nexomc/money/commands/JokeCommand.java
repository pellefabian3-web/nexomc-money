package de.nexomc.money.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import de.nexomc.money.api.JokeAPI;

public class JokeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cDieser Befehl kann nur von Spielern ausgeführt werden!");
            return true;
        }

        Player player = (Player) sender;
        player.sendMessage("");
        player.sendMessage("§e§l⏳ Witz wird geladen...");

        // Neuer Thread um den Server nicht zu blockieren
        new Thread(() -> {
            String joke = JokeAPI.getRandomJoke();
            player.sendMessage("");
            player.sendMessage("§6§m═══════════════════════════════════════════════════════════════");
            player.sendMessage("§f" + joke);
            player.sendMessage("§6§m═══════════════════════════════════════════════════════════════");
            player.sendMessage("");
        }).start();

        return true;
    }
}