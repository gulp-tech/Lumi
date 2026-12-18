package ru.kubixmc.kubixpoints;

import org.powernukkitx.Player;

import java.util.UUID;

/** Публичный API-фасад KubixPoints (на случай, если KubixMENU ищет getAPI()). */
public final class KubixPointsAPI {

    private static KubixPointsAPI instance;

    private final KubixPoints plugin;

    private KubixPointsAPI(KubixPoints plugin) {
        this.plugin = plugin;
    }

    static KubixPointsAPI of(KubixPoints plugin) {
        if (instance == null || instance.plugin != plugin) {
            instance = new KubixPointsAPI(plugin);
        }
        return instance;
    }

    public long getBalance(UUID id) {
        return plugin.getBalance(id);
    }

    public long getBalance(Player player) {
        return plugin.getBalance(player);
    }

    public boolean charge(UUID id, long amount) {
        return plugin.charge(id, amount);
    }

    public boolean charge(Player player, long amount) {
        return plugin.charge(player, amount);
    }

    public boolean refund(UUID id, long amount) {
        return plugin.refund(id, amount);
    }

    public boolean refund(Player player, long amount) {
        return plugin.refund(player, amount);
    }

    public String getCurrencyName() {
        return plugin.getCurrencyName();
    }
}
