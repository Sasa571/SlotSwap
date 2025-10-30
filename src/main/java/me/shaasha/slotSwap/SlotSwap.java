package me.shaasha.slotSwap;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class SlotSwap extends JavaPlugin {

    @Override
    public void onEnable() {
        Objects.requireNonNull(getCommand("swap")).setExecutor(new SwapCommand());
        Objects.requireNonNull(getCommand("startslotswap")).setExecutor(new StartSlotSwapCommand());
        Objects.requireNonNull(getCommand("stopslotswap")).setExecutor(new StopSlotSwapCommand());
        Objects.requireNonNull(getCommand("configslotswap")).setExecutor(new ConfigSlotSwapCommand());
        Swap.swapInit();
    }

    public static SlotSwap getInstance() {
        return getPlugin(SlotSwap.class);
    }
}
