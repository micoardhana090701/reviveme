package ro.coderdojo;

import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.entity.EntityDamageEvent;

public class KnockListener implements Listener {

    private final DownedManager manager;

    public KnockListener(DownedManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player p)) return;

        if (manager.isDowned(p)) {
            e.setCancelled(true);
            return;
        }

        if (p.getHealth() - e.getFinalDamage() <= 0) {
            e.setCancelled(true);
            manager.down(p);
        }
    }
}
