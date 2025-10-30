package me.shaasha.slotSwap;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class ConfigSlotSwapCommand implements CommandExecutor, TabExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (args.length != 2) {
            sender.sendMessage(ChatColor.RED + "Please enter a valid request!");
            return true;
        }
        if (Objects.equals(args[0], "make_sound")) {
            if (Objects.equals(args[1], "true")) {
                Swap.make_sound = true;
                sender.sendMessage(ChatColor.YELLOW + "Make sound: " + ChatColor.GREEN + args[1]);
            } else if (Objects.equals(args[1], "false")) {
                Swap.make_sound = false;
                sender.sendMessage(ChatColor.YELLOW + "Make sound: " + ChatColor.GREEN + args[1]);
            } else {
                sender.sendMessage(ChatColor.RED + "Invalid format, please enter true or false");
                return true;
            }
        } else if (Objects.equals(args[0], "number_of_slots")) {
            int numberOfSlots;
            try {
                numberOfSlots = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                sender.sendMessage(ChatColor.RED + "Invalid format, please enter a number");
                return true;
            }
            if (numberOfSlots < 1 || numberOfSlots > 36) {
                sender.sendMessage(ChatColor.RED + "Please enter a number between 1 and 36");
                return true;
            }
            Swap.numberOfSlots = numberOfSlots;
            sender.sendMessage(ChatColor.YELLOW + "Number of slots: " + ChatColor.GREEN + args[1]);
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1)
            return List.of("make_sound", "number_of_slots");
        else if (args.length == 2 && args[0].equals("make_sound"))
            return List.of("true", "false");
        else if (args.length == 2 && args[0].equals("number_of_slots"))
            return List.of("9");
        return List.of();
    }
}
