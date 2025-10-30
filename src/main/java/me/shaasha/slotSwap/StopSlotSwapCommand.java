package me.shaasha.slotSwap;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class StopSlotSwapCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        Bukkit.getScheduler().cancelTasks(SlotSwap.getInstance());
        sender.sendMessage(ChatColor.GREEN + "SlotSwap stopped!");
        return true;
    }
}
