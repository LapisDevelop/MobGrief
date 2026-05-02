package com.lapisdev.mobgrief;

import com.lapisdev.craftgui.CraftGui;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class LapisMobGrief extends JavaPlugin {

    @Override
    public void onEnable() {
        Config.load(this);

        handle(new EntityExplodeListener());
        handle(new EntityChangeBlockListener());

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, registry -> {
            CmdLmobgrief.register(registry.registrar());
        });

        new CraftGui(this);
    }

    public void handle(Listener listener) {
        getServer().getPluginManager().registerEvents(listener, this);
    }

    public static LapisMobGrief plugin() {
        return getPlugin(LapisMobGrief.class);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
