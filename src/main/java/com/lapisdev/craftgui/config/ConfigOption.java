package com.lapisdev.craftgui.config;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class ConfigOption {
    public String name;
    public String description;
    public Material material;
    public boolean enabled;

    public ConfigOption(String name, String description, Material material, boolean enabled) {
        this.name = name;
        this.description = description;
        this.material = material;
        this.enabled = enabled;
    }

    public ConfigOption(String name, String description, Material material) {
        this(name, description, material, false);
    }

    public ConfigOption(String name, Material material) {
        this(name, "", material, false);
    }

    public ItemStack getItemStack() {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        meta.displayName(Component.text(name));
        Component enabledComponent;
        if (enabled) enabledComponent = Component.text("Currently ENABLED", NamedTextColor.GREEN);
        else enabledComponent = Component.text("Currently DISABLED", NamedTextColor.RED);
        if (!description.isEmpty()) {
            meta.lore(List.of(Component.text(description), enabledComponent));
        }
        stack.setItemMeta(meta);
        return stack;
    }

    public void toggle() {
        enabled = !enabled;
    }
}
