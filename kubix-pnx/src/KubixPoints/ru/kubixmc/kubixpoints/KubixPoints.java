package ru.kubixmc.kubixpoints;

import org.powernukkitx.Player;
import org.powernukkitx.command.Command;
import org.powernukkitx.command.CommandSender;
import org.powernukkitx.plugin.PluginBase;
import org.powernukkitx.utils.Config;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * KubixPoints — валюта сервера Kubix (донат-валюта «Осколки»).
 * API совместим с KubixMENU: getBalance / charge / refund / getCurrencyName.
 */
public class KubixPoints extends PluginBase {

    private static KubixPoints instance;

    private Config storage;
    private final Map<UUID, Long> balances = new HashMap<>();
    private String currencyName = "Осколков";

    public static KubixPoints getInstance() {
        return instance;
    }

    @Override
    public void onLoad() {
        instance = this;
    }

    @Override
    public void onEnable() {
        saveDefaultConfig();
        currencyName = getConfig().getString("currency-name", "Осколков");
        File data = getDataFolder();
        if (!data.exists()) {
            data.mkdirs();
        }
        storage = new Config(new File(data, "balances.yml"), Config.YAML);
        for (String key : storage.getKeys(false)) {
            try {
                balances.put(UUID.fromString(key), storage.getLong(key));
            } catch (Exception ignored) {
            }
        }
        getLogger().info("KubixPoints включён: " + balances.size() + " балансов, валюта «" + currencyName + "»");
    }

    @Override
    public void onDisable() {
        persistAll();
        instance = null;
    }

    // ---------- API для KubixMENU (по отражению) ----------

    public long getBalance(UUID id) {
        Long b = balances.get(id);
        return b == null ? 0L : b;
    }

    public long getBalance(Player player) {
        return getBalance(player.getUniqueId());
    }

    public boolean charge(UUID id, long amount) {
        if (amount < 0) {
            return false;
        }
        long balance = getBalance(id);
        if (balance < amount) {
            return false;
        }
        balances.put(id, balance - amount);
        persist(id);
        return true;
    }

    public boolean charge(Player player, long amount) {
        return charge(player.getUniqueId(), amount);
    }

    public boolean refund(UUID id, long amount) {
        if (amount < 0) {
            return false;
        }
        balances.merge(id, amount, Long::sum);
        persist(id);
        return true;
    }

    public boolean refund(Player player, long amount) {
        return refund(player.getUniqueId(), amount);
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public KubixPointsAPI getAPI() {
        return KubixPointsAPI.of(this);
    }

    public KubixPointsAPI getApi() {
        return getAPI();
    }

    // ---------- служебное ----------

    public void setBalance(UUID id, long amount) {
        if (amount < 0) {
            amount = 0;
        }
        balances.put(id, amount);
        persist(id);
    }

    private void persist(UUID id) {
        storage.set(id.toString(), balances.get(id));
        storage.save();
    }

    private void persistAll() {
        for (Map.Entry<UUID, Long> e : balances.entrySet()) {
            storage.set(e.getKey().toString(), e.getValue());
        }
        storage.save();
    }

    // ---------- команды ----------

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("kubixpoints")) {
            if (args.length == 0 || args[0].equalsIgnoreCase("balance") || args[0].equalsIgnoreCase("баланс")) {
                if (sender instanceof Player) {
                    Player p = (Player) sender;
                    sender.sendMessage("§eВаш баланс: §f" + getBalance(p) + " " + currencyName);
                    return true;
                }
                sender.sendMessage("§cУкажите игрока: /kubixpoints balance <ник>");
                return true;
            }
            if (!sender.hasPermission("kubixpoints.admin")) {
                sender.sendMessage("§cНет прав.");
                return true;
            }
            String sub = args[0].toLowerCase();
            if (args.length < 2) {
                sender.sendMessage("§c/kubixpoints <give|take|set|balance> <ник> [кол-во]");
                return true;
            }
            Player target = getServer().getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage("§cИгрок не найден: " + args[1]);
                return true;
            }
            long amount = 0;
            if (args.length >= 3) {
                try {
                    amount = Long.parseLong(args[2]);
                } catch (NumberFormatException e) {
                    sender.sendMessage("§cНеверное число: " + args[2]);
                    return true;
                }
            }
            UUID id = target.getUniqueId();
            switch (sub) {
                case "give":
                case "выдать":
                    balances.merge(id, amount, Long::sum);
                    persist(id);
                    sender.sendMessage("§a+" + amount + " " + currencyName + " → " + target.getName() + " (баланс: " + getBalance(id) + ")");
                    break;
                case "take":
                case "снять":
                    balances.put(id, Math.max(0, getBalance(id) - amount));
                    persist(id);
                    sender.sendMessage("§a-" + amount + " " + currencyName + " → " + target.getName() + " (баланс: " + getBalance(id) + ")");
                    break;
                case "set":
                case "установить":
                    setBalance(id, amount);
                    sender.sendMessage("§aБаланс " + target.getName() + " = " + amount + " " + currencyName);
                    break;
                case "balance":
                case "баланс":
                    sender.sendMessage("§e" + target.getName() + ": §f" + getBalance(id) + " " + currencyName);
                    break;
                default:
                    sender.sendMessage("§cНеизвестная подкоманда: " + sub);
                    break;
            }
            return true;
        }
        return false;
    }
}
