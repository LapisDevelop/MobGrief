package com.lapisdev.mobgrief;

import com.lapisdev.craftgui.config.ConfigOption;
import com.lapisdev.craftgui.config.ConfigOptions;
import org.bukkit.Material;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class Config {
    public static final ConfigOptions options = new ConfigOptions("LapisMobGrief");

    public static void load(LapisMobGrief plugin) {
        plugin.saveDefaultConfig();
        File configFile = new File(plugin.getDataFolder(), "config.yml");
        YamlConfiguration config = new YamlConfiguration();
        try {
            config.load(configFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InvalidConfigurationException e) {
            throw new RuntimeException(e);
        }

        options.add(new ConfigOption("Creeper Explosions", "If enabled, creepers will break blocks upon exploding", Material.CREEPER_HEAD, config.getBoolean("creeper-explosions")));
        options.add(new ConfigOption("Enderman Pickups", "If enabled, endermen will be able to pick up blocks", Material.ENDERMAN_SPAWN_EGG, config.getBoolean("enderman-pickups")));
        options.add(new ConfigOption("Fireball Explosions", "If enabled, fireballs (e.g. from ghasts) will break blocks upon exploding", Material.FIRE_CHARGE, config.getBoolean("fireball-explosions")));
    }

    public static void save(LapisMobGrief plugin) {
        File configFile = new File(plugin.getDataFolder(), "config.yml");
        FileConfiguration config = new YamlConfiguration();

        config.set("creeper-explosions", options.get("Creeper Explosions").enabled);
        config.set("enderman-pickups", options.get("Enderman Pickups").enabled);
        config.set("fireball-explosions", options.get("Fireball Explosions").enabled);

        try {
            config.save(configFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
