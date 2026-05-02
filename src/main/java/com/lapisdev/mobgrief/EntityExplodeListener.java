package com.lapisdev.mobgrief;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;

public class EntityExplodeListener implements Listener {
    @EventHandler
    public void onEntityExplode(EntityExplodeEvent event) {
        if (event.getEntityType() == EntityType.CREEPER) {
            if (!Config.options.get("Creeper Explosions").enabled) {
                event.setCancelled(true);
                event.getEntity().remove();
            }
        }
        if (event.getEntityType() == EntityType.FIREBALL || event.getEntityType() == EntityType.SMALL_FIREBALL) {
            if (!Config.options.get("Fireball Explosions").enabled) {
                event.setCancelled(true);
            }
        }
    }
}
