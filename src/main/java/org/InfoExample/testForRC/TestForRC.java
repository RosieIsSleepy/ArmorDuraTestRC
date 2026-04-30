package org.InfoExample.testForRC;

import org.InfoExample.testForRC.Listener.ArmorDuraListener;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.ObjectInputFilter;
import java.lang.reflect.Modifier;

public final class TestForRC extends JavaPlugin {

    public static TestForRC plugin;

    @Override
    public void onEnable() {

        //register anything that needs registering

        getServer().getPluginManager().registerEvents(new ArmorDuraListener(this), this);
        this.getConfig().options().copyDefaults(true);
        this.saveConfig();

        plugin = this;


        Bukkit.getConsoleSender().sendMessage("Plugin Started");


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
