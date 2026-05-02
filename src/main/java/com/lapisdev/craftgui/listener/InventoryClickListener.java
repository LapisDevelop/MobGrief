package com.lapisdev.craftgui.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import com.lapisdev.craftgui.menu.ImmutableMenu;
import com.lapisdev.craftgui.menu.Menu;
import com.lapisdev.craftgui.button.MenuButton;

public class InventoryClickListener implements Listener {
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getInventory().getHolder() instanceof Menu menu) {
            if (menu instanceof ImmutableMenu) {
                event.setCancelled(true);
            }
            MenuButton menuButton = menu.getButton(event.getRawSlot());
            if (menuButton != null) {
                menuButton.click();
            }
        }
    }
}
