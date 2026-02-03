package ro.coderdojo;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class ReviveListener implements Listener {

    private final DownedManager manager;

    public ReviveListener(DownedManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onRevive(PlayerInteractEntityEvent e) {
        if (!(e.getRightClicked() instanceof Player target)) return;

        Player reviver = e.getPlayer();
        if (!manager.isDowned(target)) return;

        int timeMax = ReviveMe.getInstance().getConfig().getInt("revive.revive-time");

        new BukkitRunnable() {
            int time = timeMax;

            @Override
            public void run() {
                if (!reviver.isOnline() || !target.isOnline()
                        || !manager.isDowned(target)
                        || reviver.getLocation().distance(target.getLocation()) > 3) {
                    cancel();
                    return;
                }

                double progress = (double) time / timeMax;
                manager.getBar(target).setProgress(progress);

                reviver.sendActionBar("§aReviving... " + time + "s");
                target.sendActionBar("§eDirevive... " + time + "s");

                if (time <= 0) {
                    manager.revive(target);
                    cancel();
                }
                time--;
            }
        }.runTaskTimer(ReviveMe.getInstance(), 0, 20);
    }
}
