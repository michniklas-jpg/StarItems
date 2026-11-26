package de.venice.staritems;

import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class StarItemsPlugin extends JavaPlugin {

    private NamespacedKey starKey;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.starKey = new NamespacedKey(this, "star_item");

        getServer().getPluginManager().registerEvents(new StarListener(this), this);

        PluginCommand command = getCommand("staritems");
        if (command != null) {
            StarItemsCommand executor = new StarItemsCommand(this);
            command.setExecutor(executor);
            command.setTabCompleter(executor);
        }

        getLogger().info("StarItems aktiviert.");
    }

    public NamespacedKey getStarKey() {
        return starKey;
    }
}
