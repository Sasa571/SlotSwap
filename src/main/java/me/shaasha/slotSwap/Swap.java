package me.shaasha.slotSwap;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class Swap {

    static List<Integer> numbers = new ArrayList<>();
    static boolean make_sound = false;
    static int numberOfSlots = 9;
    private static final Random random = new Random();

    public static void swapInit() {
        for (int i = 0; i < 36; i++) {
            numbers.add(i);
        }
    }

    public static void swapAction() {
        List<Integer> slotsToSwap = new ArrayList<>();
        List<Integer> shuffledNumbers = new ArrayList<>(numbers);
        Collections.shuffle(shuffledNumbers);
        for (int i = 0; i < numberOfSlots; i++) {
            slotsToSwap.add(shuffledNumbers.get(i));
        }

        List<Player> players = new ArrayList<>(Bukkit.getOnlinePlayers());
        if (players.size() < 2) {
            Bukkit.getLogger().warning("Not enough players to swap.");
            return;
        }

        // Save the itemStacks for each player & slot (so we don't overwrite while reading)
        List<Map<Integer, ItemStack>> playerInventories = new ArrayList<>(players.size());
        for (Player p : players) {
            Map<Integer, ItemStack> map = new HashMap<>();
            for (int slot : slotsToSwap) {
                ItemStack item = p.getInventory().getItem(slot);
                map.put(slot, item == null ? null : item.clone());
            }
            playerInventories.add(map);
        }

        List<Integer> shuffledPlayers = new ArrayList<>(players.size());
        for (int i = 0; i < players.size(); i++) shuffledPlayers.add(i);
        do {
            Collections.shuffle(shuffledPlayers);
        } while (isNotValidShuffle(shuffledPlayers));

        for (int i = 0; i < players.size(); i++) {
            Player receiver = players.get(i);
            Map<Integer, ItemStack> inventoryToSwapWith = playerInventories.get(shuffledPlayers.get(i));
            for (int slot : slotsToSwap) {
                receiver.getInventory().setItem(slot, inventoryToSwapWith.get(slot) == null ? null : inventoryToSwapWith.get(slot).clone());
            }
            receiver.updateInventory();
        }
        if (make_sound)
            for (Player p : players)
                p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 0.5f, 1.0f);
    }

    public static void startSlotSwap(int minTime, int maxTime) {
        long delaySeconds = minTime + random.nextInt(maxTime - minTime + 1);
        new BukkitRunnable() {
            @Override
            public void run() {
                swapAction();
                startSlotSwap(minTime, maxTime);
            }
        }.runTaskLater(SlotSwap.getInstance(), delaySeconds * 20L);
    }

    private static boolean isNotValidShuffle(List<Integer> players) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i) == i) return true;
        }
        return false;
    }
}
