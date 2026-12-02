/*
 * Created by Sine on 2026.7.24
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;

public abstract class SMTworld extends Area {

    protected World world;
    protected final ArrayList<Tower> towers = new ArrayList<>();
    protected final ArrayList<ViewingAreaTeleporter> viewingAreas = new ArrayList<>();

    public SMTworld(World world, String name) {
        super(name);
        this.world = world;
    }

    public ArrayList<Tower> getTowers() {
        return towers;
    }

    public World getServerWorld() {
        return world;
    }

    //To be implemented by subclasses, returns the spawnpoint of that World
    public abstract Location getSpawn();

    //To be implemented by subclasses, returns where the tower rush ends
    public abstract Location getTowerRushWinroom();

    //To be implemented by subclasses, returns the location of the viewing area hub
    public abstract Location getViewingAreaHub();

    //Handles movement throughout music zones
    public void handleMusicMoves(Location newLocation, PlayerData playerData) {
        for (MusicZone musicZone : getMusicZones()) {
            if(Util.withinPrism(newLocation, musicZone.getCorner1().toLocation(world), musicZone.getCorner2().toLocation(world))) {
                super.handleMusicMove(playerData, musicZone);
            }
        }
    }

    public Tower findTower(String acroynm) {
        for(Tower tower : towers) {
            if(tower.getAcronym().equalsIgnoreCase(acroynm)) {
                return tower;
            }
        }
        return null;
    }

    public void teleportToViewingArea(Location destination, Player player) {
        player.teleport(destination);
        player.give(new ItemStack(Material.SPYGLASS));
    }

    protected static class ViewingAreaTeleporter {
        Location sender;
        Location destination;

        public ViewingAreaTeleporter(Location sender, Location destination) {
            this.sender = sender;
            this.destination = destination;
        }
    }

    @Override
    public void handlePressurePlatePresses(PlayerInteractEvent event, PlayerData playerData) {
        Block pressurePlate = event.getClickedBlock();
        assert pressurePlate != null;
        for(ViewingAreaTeleporter viewingAreaTeleporter : viewingAreas) {
            if(pressurePlate.getLocation().equals(viewingAreaTeleporter.sender)) {
                playerData.getPlayer().teleport(viewingAreaTeleporter.destination);
                playerData.getPlayer().give(new ItemStack(Material.SPYGLASS));
            }
        }
    }
}
