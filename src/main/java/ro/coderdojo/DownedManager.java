package ro.coderdojo;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

public class DownedManager {

    private final Set<UUID> downed = new HashSet<>();
    private final Map<UUID, BossBar> bars = new HashMap<>();

    public boolean isDowned(Player p) {
        return downed.contains(p.getUniqueId());
    }

    public void down(Player p) {
        downed.add(p.getUniqueId());

        p.setHealth(1);
        p.setFoodLevel(0);
        p.setSneaking(true);
        p.setWalkSpeed((float) ReviveMe.getInstance().getConfig().getDouble("revive.crawl-speed"));
        p.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 999999, 4, false, false));

        BossBar bar = Bukkit.createBossBar("§cMenunggu revive...",
                BarColor.RED, BarStyle.SOLID);
        bar.addPlayer(p);
        bars.put(p.getUniqueId(), bar);

        startDeathTimer(p);
    }

    private void startDeathTimer(Player p) {
        int max = ReviveMe.getInstance().getConfig().getInt("revive.down-time");

        new BukkitRunnable() {
            int time = max;

            @Override
            public void run() {
                if (!isDowned(p)) {
                    cancel();
                    return;
                }

                if (time <= 0) {
                    reset(p);
                    p.setHealth(0);
                    cancel();
                    return;
                }

                p.sendActionBar("§cSekarat: " + time + "s");
                time--;
            }
        }.runTaskTimer(ReviveMe.getInstance(), 0, 20);
    }

    public void revive(Player p) {
        downed.remove(p.getUniqueId());

        p.removePotionEffect(PotionEffectType.SLOWNESS);
        p.setSneaking(false);
        p.setWalkSpeed(0.2f);
        p.setHealth(ReviveMe.getInstance().getConfig().getInt("revive.revive-health"));
        p.setFoodLevel(20);

        BossBar bar = bars.remove(p.getUniqueId());
        if (bar != null) bar.removeAll();
    }

    public void reset(Player p) {
        downed.remove(p.getUniqueId());

        p.removePotionEffect(PotionEffectType.SLOWNESS);
        p.setSneaking(false);
        p.setWalkSpeed(0.2f);

        BossBar bar = bars.remove(p.getUniqueId());
        if (bar != null) bar.removeAll();
    }

    public BossBar getBar(Player p) {
        return bars.get(p.getUniqueId());
    }
}
