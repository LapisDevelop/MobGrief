package com.lapisdev.craftgui.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import com.lapisdev.craftgui.menu.Menu;
import com.lapisdev.craftgui.playermenu.PlayerMenus;

public class InventoryCloseListener implements Listener {
    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        if (event.getInventory().getHolder() instanceof Menu) {
            Menu menu = (Menu) event.getInventory().getHolder();
            if (PlayerMenus.getMenuOwner(menu) != null) {
                PlayerMenus.closeMenu(menu);
            }
        }
    }
}
