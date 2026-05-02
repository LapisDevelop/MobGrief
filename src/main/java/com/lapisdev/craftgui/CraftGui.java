package com.lapisdev.craftgui;

import org.bukkit.plugin.Plugin;
import com.lapisdev.craftgui.listener.CraftGuiListeners;

public class CraftGui {
    public static Plugin plugin;

    public CraftGui(Plugin plugin) {
        CraftGui.plugin = plugin;
        CraftGuiListeners.register();
    }
}
