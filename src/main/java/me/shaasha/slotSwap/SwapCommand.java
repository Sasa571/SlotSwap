package me.shaasha.slotSwap;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class SwapCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (args.length != 0) {
            sender.sendMessage(ChatColor.RED + "Please enter how many slots do you want to swap!");
            return true;
        }

        Swap.swapAction();
        return true;
    }
}
