package fr.aarize.tombmaster;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(new PlayerDeathListener(), this);
        Bukkit.getPluginManager().registerEvents(new BlockBreakListener(), this);
        getLogger().info("TombMaster activé !");
    }

    @Override
    public void onDisable() {
        getLogger().info("TombPlugin désactivé !");
    }
}
