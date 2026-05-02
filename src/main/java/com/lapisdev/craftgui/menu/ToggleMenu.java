package com.lapisdev.craftgui.menu;

import com.lapisdev.craftgui.button.MenuButton;
import com.lapisdev.craftgui.config.ConfigOption;
import com.lapisdev.craftgui.config.ConfigOptions;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public class ToggleMenu extends ImmutableMenu {
    public ConfigOptions configOptions;
    public Runnable onUpdate;

    public ToggleMenu(ConfigOptions configOptions) {
        super(((configOptions.options.size()-1)/9+1)*9, configOptions.title);
        for (int i = 0; i < configOptions.options.size(); i++) {
            ConfigOption option = configOptions.get(i);
            final int buttonIndex = i;
            MenuButton button = new MenuButton(option.getItemStack(), () -> {
                configOptions.get(buttonIndex).toggle();
                onUpdate.run();
                close();
                ToggleMenu newMenu = new ToggleMenu(configOptions);
                newMenu.onUpdate = onUpdate;
                newMenu.open(player);
            });
            setButton(i, button);
        }

        this.configOptions = configOptions;
    }

    public void open() {
        open(player);
    }
}
