package com.enderdevelopment.plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Wolf;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public class ArmyListener implements Listener {

    private final Plugin plugin;
    private final NamespacedKey armyKey;
    private final Map<UUID, BukkitTask> activeArmies = new HashMap<>();

    public ArmyListener(Plugin plugin, NamespacedKey armyKey) {
        this.plugin = plugin;
        this.armyKey = armyKey;
    }

    private boolean isArmy(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        var meta = item.getItemMeta();
        if (meta == null) return false;
        return meta.getPersistentDataContainer().has(armyKey, PersistentDataType.STRING);
    }

    @EventHandler
    public void onShoot(EntityShootBowEvent event) {
        if (!(event.getEntity() instanceof org.bukkit.entity.Player player)) return;
        if (!isArmy(event.getBow())) return;
        ItemStack bow = event.getBow();
        if (bow == null) return;

        // Consume one durability worth: only fire the army on fully drawn shot.
        if (event.getForce() < 0.9) return;

        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_WOLF_AMBIENT, 1.0f, 1.0f);
        player.sendMessage(Component.text("Your dog army charges!").color(NamedTextColor.GOLD));

        // Spawn 8 enchanted wolves around the player.
        for (int i = 0; i < 8; i++) {
            double angle = (Math.PI * 2 * i) / 8;
            double x = player.getLocation().getX() + Math.cos(angle) * 2.5;
            double z = player.getLocation().getZ() + Math.sin(angle) * 2.5;
            Wolf wolf = player.getWorld().spawn(
                    new org.bukkit.Location(player.getWorld(), x, player.getLocation().getY(), z),
                    Wolf.class, w -> {
                        w.setTamed(true);
                        w.setOwner(player);
                        w.customName(Component.text("Army Dog").color(NamedTextColor.GOLD));
                        w.setCustomNameVisible(true);
                        w.setCollarColor(org.bukkit.DyeColor.ORANGE);
                        w.setAngry(true);
                    });
            wolf.setTarget(null);
        }
    }

    @EventHandler
    public void onFish(PlayerFishEvent event) {
        if (event.getState() != PlayerFishEvent.State.CAUGHT_FISH
                && event.getState() != PlayerFishEvent.State.FISHING) return;
        org.bukkit.entity.Player player = event.getPlayer();
        ItemStack rod = player.getInventory().getItemInMainHand();
        if (!isArmy(rod)) return;

        int despawned = 0;
        for (Wolf wolf : player.getWorld().getEntitiesByClass(Wolf.class)) {
            if (player.equals(wolf.getOwner())
                    && wolf.customName() != null
                    && "Army Dog".equals(net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(wolf.customName()))) {
                wolf.remove();
                despawned++;
            }
        }
        if (despawned > 0) {
            player.sendMessage(Component.text("Your dog army was dismissed (" + despawned + " dogs).").color(NamedTextColor.AQUA));
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_WOLF_WHINE, 1.0f, 1.0f);
        }
    }

    // Remove stray projectiles on hit so nothing lingers
    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        Projectile proj = event.getEntity();
        if (proj.getShooter() instanceof org.bukkit.entity.Player shooter) {
            ItemStack hand = shooter.getInventory().getItemInMainHand();
            if (isArmy(hand)) {
                proj.remove();
            }
        }
    }
}
