package ro.coderdojo;

import org.bukkit.plugin.java.JavaPlugin;

public class ReviveMe extends JavaPlugin {

    private static ReviveMe instance;
    private DownedManager downedManager;

    public static ReviveMe getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        downedManager = new DownedManager();

        getServer().getPluginManager().registerEvents(new KnockListener(downedManager), this);
        getServer().getPluginManager().registerEvents(new DamageListener(downedManager), this);
        getServer().getPluginManager().registerEvents(new CombatListener(downedManager), this);
        getServer().getPluginManager().registerEvents(new ReviveListener(downedManager), this);
        getServer().getPluginManager().registerEvents(new RespawnListener(downedManager), this);

        getLogger().info("ReviveMe enabled");
    }
}
