package com.lapisdev.mobgrief;

import com.lapisdev.craftgui.button.MenuButton;
import com.lapisdev.craftgui.button.MenuItem;
import com.lapisdev.craftgui.config.ConfigOption;
import com.lapisdev.craftgui.config.ConfigOptions;
import com.lapisdev.craftgui.menu.ImmutableMenu;
import com.lapisdev.craftgui.menu.ToggleMenu;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import static com.lapisdev.mobgrief.LapisMobGrief.plugin;

public class CmdLmobgrief {
    public static void register(Commands commands) {
        commands.register(Commands.literal("lmobgrief")
                        .executes(CmdLmobgrief::showMobgriefGui)
                .then(Commands.literal("reload").executes(ctx -> {
                    Config.load(plugin());
                    ctx.getSource().getSender().sendMessage("Reloaded LapisMobGrief configuration");
                    return 1;
                })).build());
    }

    public static int showMobgriefGui(CommandContext<CommandSourceStack> ctx) {
        if (!(ctx.getSource().getExecutor() instanceof Player player)) {
            ctx.getSource().getSender().sendMessage("This command can only be executed by a player.");
            return 1;
        }

        ToggleMenu menu = new ToggleMenu(Config.options);
        menu.onUpdate = () -> {
            Config.save(plugin());
        };
        menu.open(player);

        return 1;
    }
}
