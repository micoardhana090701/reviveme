package ro.coderdojo;

import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class CombatListener implements Listener {

    private final DownedManager manager;

    public CombatListener(DownedManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Player p && manager.isDowned(p)) {
            e.setCancelled(true);
        }
    }
}
