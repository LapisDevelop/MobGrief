package com.lapisdev.craftgui.config;

import java.util.ArrayList;

public class ConfigOptions {
    public String title;
    public ArrayList<ConfigOption> options;

    public ConfigOptions(String title, ArrayList<ConfigOption> options) {
        this.title = title;
        this.options = options;
    }

    public ConfigOptions(String title) {
        this(title, new ArrayList<>());
    }

    public void add(ConfigOption option) {
        options.add(option);
    }

    public ConfigOption get(int index) {
        return options.get(index);
    }

    public ConfigOption get(String name) {
        for (ConfigOption option : options) {
            if (option.name.equals(name)) {
                return option;
            }
        }
        return null;
    }
}
