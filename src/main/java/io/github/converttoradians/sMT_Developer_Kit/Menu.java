/*
 * Created by Sine on 2026.7.24
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;


public class Menu implements Listener {
    private final Inventory inv;

    private final ItemStack resetButton = Util.createGuiItem(Material.RED_BED, Component.text("Reset Run"), Component.text("§aReturn to the beginning of the Tower"), Component.text("§bOnly available in Towers"));
    private final ItemStack leaveButton = Util.createGuiItem(Material.OAK_DOOR, Component.text("§bLeave Tower"), Component.text("§aReturn to the World's spawn point"));
    private final ItemStack allJumpButton = Util.createGuiItem(Material.EMERALD_BLOCK, Component.text("Enable all-jump mode"), Component.text("§aAllows placing checkpoints with the Tower"), Component.text("§bDoes not award a Tower clear"));
    private final ItemStack returnToWorldSelect = Util.createGuiItem(Material.FILLED_MAP, Component.text("World Select"), Component.text("Return to the World Select"));
    private final ItemStack toggleTimers = Util.createGuiItem(Material.CLOCK, Component.text("Toggle Timer"), Component.text("Enable/disable your run timer being shown"));
    private final ItemStack toggleNowPlaying = Util.createGuiItem(Material.NOTE_BLOCK, Component.text("Toggle Now Playing Message"), Component.text("Enable/disable the \"Now Playing\" message"));
    private final ItemStack toggleRespawnOnDeath = Util.createGuiItem(Material.ZOMBIE_HEAD, Component.text("Toggle Respawn On Death"), Component.text("Enable/disable restarting a tower immediately after dying"));
    private final ItemStack openTowerMenu = Util.createGuiItem(Material.CARTOGRAPHY_TABLE, Component.text("Open Tower Menu"), Component.text("See and teleport to this world's Towers"), Component.text("Only available in lobbies"));

    public Menu() {
        // Create a new inventory, with no owner (as this isn't a real inventory), a size of nine, called example
        inv = Bukkit.createInventory(null, 9);

        // Put the items into the inventory
        initializeItems();
    }

    // You can call this whenever you want to put the items in
    public void initializeItems() {
        inv.addItem(resetButton);
        inv.addItem(leaveButton);
        inv.addItem(allJumpButton);
        inv.addItem(returnToWorldSelect);
        inv.addItem(toggleTimers);
        inv.addItem(toggleNowPlaying);
        inv.addItem(toggleRespawnOnDeath);
        inv.addItem(openTowerMenu);
    }

    // You can open the inventory with this
    public void openInventory(final HumanEntity ent) {
        ent.openInventory(inv);
    }

    // Check for clicks on items
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
        if (!e.getInventory().equals(inv)) return;

        e.setCancelled(true);

        final ItemStack clickedItem = e.getCurrentItem();

        // verify current item is not null
        if (clickedItem == null || clickedItem.getType().isAir()) return;

        final Player p = (Player) e.getWhoClicked();

        if (clickedItem.getType().equals(resetButton.getType())) {
            SMT_Developer_Kit.resetRun(p);
        } else if (clickedItem.getType().equals(leaveButton.getType())) {
            SMT_Developer_Kit.leaveTower(p);
        } else if (clickedItem.getType().equals(allJumpButton.getType())) {
            SMT_Developer_Kit.enableAllJump(p);
        } else if (clickedItem.getType().equals(returnToWorldSelect.getType())) {
            SMT_Developer_Kit.returnToWorldSelect(p);
        } else if (clickedItem.getType().equals(toggleTimers.getType())) {
            SMT_Developer_Kit.toggleTimers(p);
        } else if (clickedItem.getType().equals(toggleNowPlaying.getType())) {
            SMT_Developer_Kit.toggleNowPlaying(p);
        } else if (clickedItem.getType().equals(toggleRespawnOnDeath.getType())) {
            SMT_Developer_Kit.toggleRespawnOnDeath(p);
        } else if (clickedItem.getType().equals(openTowerMenu.getType())) {
            SMT_Developer_Kit.getPlayerDataFromPlayer(p).openTowerMenu();
        }
    }

    // Cancel dragging in our inventory
    @EventHandler
    public void onInventoryClick(final InventoryDragEvent e) {
        if (e.getInventory().equals(inv)) {
            e.setCancelled(true);
        }
    }
}
