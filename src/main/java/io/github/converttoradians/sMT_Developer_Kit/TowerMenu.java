/*
 * Created by Sine on 2026.7.24
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.List;


public class TowerMenu implements Listener {
    private final Inventory inv;
    private final PlayerData playerData;
    private final HashMap<ItemStack, Location> teleporters;

    public TowerMenu(PlayerData playerData) {
        this.playerData = playerData;
        // Create a new inventory, with no owner (as this isn't a real inventory), a size of nine, called example
        inv = Bukkit.createInventory(null, 27);
        inv.setMaxStackSize(1);

        teleporters = new HashMap<>();

        // Put the items into the inventory
        initializeItems();
    }

    // You can call this whenever you want to put the items in
    public void initializeItems() {

        FileConfiguration clearsConfig = SMT_Developer_Kit.getTowerClearsConfig();
        FileConfiguration allJumpsConfig = SMT_Developer_Kit.getTowerAllJumpsConfig();
        FileConfiguration attemptsConfig = SMT_Developer_Kit.getTowerAttemptsConfig();

        List<String> completedTowers = clearsConfig.getStringList(playerData.getPlayer().getUniqueId().toString());
        List<String> allJumpedTowers = allJumpsConfig.getStringList(playerData.getPlayer().getUniqueId().toString());
        List<String> attempts = attemptsConfig.getStringList(playerData.getPlayer().getUniqueId().toString());

        Component teleportPrompt = Component.text("Click to teleport");

        for (Tower tower : playerData.getWorld().getTowers()) {

            Component name = Component.text(tower.getName()).color(TextColor.color(Util.getHexFromDifficulty(tower.getDifficulty())));
            Component bestClear = Component.text("Fastest clear: " + findEntry(completedTowers, tower.getAcronym()));
            Component bestAllJump = Component.text("Fastest all-jump: " + findEntry(allJumpedTowers, tower.getAcronym()));
            String attemptsNum = findEntry(attempts, tower.getAcronym());
            Component attemptsComponent = Component.text("Attempts: " + attemptsNum);


            ItemStack icon;

            if (tower.getTowerMenuIcon().shouldBeHiddenByDefault() && attemptsNum.equals("N/A")) {
                icon = Util.createGuiItem(Material.PAINTING, Component.text("Secret Tower"), bestClear, bestAllJump, attemptsComponent, teleportPrompt);
            } else {
                icon = Util.createGuiItem(tower.getTowerMenuIcon().material(), name, bestClear, bestAllJump, attemptsComponent, teleportPrompt);
            }
            inv.setItem(tower.getTowerMenuIcon().slot(), icon);
            Location average = new Location(tower.getOriginLocation().getWorld(),
                    (tower.getPortalCorner1().getX() + tower.getPortalCorner2().getX()) / 2,
                    tower.getPortalCorner1().getY(),
                    (tower.getPortalCorner1().getZ() + tower.getPortalCorner2().getZ()) / 2
            );
            double z = tower.getPortalFacing().getDirection().getZ();
            double x = tower.getPortalFacing().getDirection().getX();
            float yaw = (float) (Math.atan2(z, x) * (180.0 / Math.PI)) - 90.0f;
            average.add(tower.getPortalFacing().getDirection().multiply(-1.5));
            average.setRotation(yaw, 0);
            teleporters.put(icon, average);
        }

        if (playerData.getWorld().getViewingAreaHub() != null) {
            ItemStack viewingAreaHub = Util.createGuiItem(Material.SPYGLASS, Component.text("Viewing Area Hub"), teleportPrompt);
            inv.setItem(13, viewingAreaHub);
            teleporters.put(viewingAreaHub, playerData.getWorld().getViewingAreaHub());
        }
    }

    private String findEntry(List<String> list, String acronym) {
        for (String string : list) {
            if (string.startsWith(acronym + "_")) {
                return string.substring(acronym.length() + 1);
            }
        }
        return "N/A";
    }

    // You can open the inventory with this
    public void openInventory(final HumanEntity ent) {
        ent.openInventory(inv);
    }

    // Check for clicks on items
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {

        if (e.getCurrentItem() == null) return;
        if (teleporters.get(e.getCurrentItem()) == null) return;

        e.setCancelled(true);

        if (e.getCurrentItem().getType().equals(Material.PAINTING)) return;

        e.getWhoClicked().teleport(teleporters.get(e.getCurrentItem()));
        e.getWhoClicked().getInventory().remove(Material.SPYGLASS);
        e.getWhoClicked().closeInventory();


    }

    // Cancel dragging in our inventory
    @EventHandler
    public void onInventoryClick(final InventoryDragEvent e) {
        if (e.getInventory().equals(inv)) {
            e.setCancelled(true);
        }
    }

    /** maybe needed idk
     @EventHandler public void onInventoryClose(InventoryCloseEvent e) {
     if(e.getInventory().equals(inv)) {
     inv = null;
     }
     }
     */
}
