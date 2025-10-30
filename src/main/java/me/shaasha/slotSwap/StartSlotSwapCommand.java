package me.shaasha.slotSwap;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class StartSlotSwapCommand implements CommandExecutor, TabExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        int minTime;
        int maxTime;
        if (args.length == 2) {
            try {
                minTime = Integer.parseInt(args[0]);
                maxTime = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                sender.sendMessage(ChatColor.RED + "Invalid format, please enter a number");
                return true;
            }
        } else if (args.length == 0) {
            minTime = 30;
            maxTime = 60;
        } else {
            sender.sendMessage(ChatColor.RED + "Please enter the minimum and maximum time in seconds after which should be the slots swapped, optionally also the number of slots you want to swap!");
            return true;
        }

        Swap.startSlotSwap(minTime, maxTime);
        Bukkit.broadcastMessage(ChatColor.GREEN + "Started SlotSwap!");

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1)
            return List.of("30");
        else if (args.length == 2)
            return List.of("60");
        return List.of();
    }
}
