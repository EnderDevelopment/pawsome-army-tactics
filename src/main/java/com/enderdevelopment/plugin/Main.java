package com.enderdevelopment.plugin;

import org.bukkit.NamespacedKey;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public final class Main extends JavaPlugin {

    private NamespacedKey armyKey;

    @Override
    public void onEnable() {
        armyKey = new NamespacedKey(this, "army_item");
        getServer().getPluginManager().registerEvents(new ArmyListener(this, armyKey), this);
        getLogger().info("ArmyPlugin enabled.");
    }

    @Override
    public void onDisable() {
        getServer().getScheduler().cancelTasks(this);
    }

    private ItemStack armyItem(Material material, String name, NamedTextColor color) {
        ItemStack item = new ItemStack(material);
        var meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text(name).color(color));
            meta.getPersistentDataContainer().set(armyKey, org.bukkit.persistence.PersistentDataType.STRING, name);
            item.setItemMeta(meta);
        }
        return item;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.").color(NamedTextColor.RED));
            return true;
        }
        switch (command.getName().toLowerCase()) {
            case "army" -> {
                player.getInventory().addItem(armyItem(Material.BOW, "Army", NamedTextColor.GOLD));
                player.sendMessage(Component.text("You received the Army bow!").color(NamedTextColor.GOLD));
            }
            case "darmy" -> {
                player.getInventory().addItem(armyItem(Material.FISHING_ROD, "Darmy", NamedTextColor.AQUA));
                player.sendMessage(Component.text("You received the Darmy fishing rod!").color(NamedTextColor.AQUA));
            }
            default -> {
                return false;
            }
        }
        return true;
    }
}
