package de.nexomc.money.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import de.nexomc.money.manager.MoneyManager;

public class JoinListener implements Listener {

    private final MoneyManager moneyManager;

    public JoinListener(MoneyManager moneyManager) {
        this.moneyManager = moneyManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Lade oder erstelle Spielerdaten beim Join
        moneyManager.loadOrCreatePlayer(event.getPlayer().getUniqueId());
    }
}