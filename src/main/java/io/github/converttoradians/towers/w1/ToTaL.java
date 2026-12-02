/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class ToTaL extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    private final Location f6redstone = getOriginLocation().clone().add(2,102,5);
    private SMT_Developer_Kit plugin;

    public ToTaL(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation, SMT_Developer_Kit plugin) {
        super("Tower of Tutorials and Learning", "ToTaL", Difficulty.EASY, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-9,-2,-3),
                new Vector(12,34,18),
                "Mort Garson - Swingin' Spathiphyllums",
                "total:f1",
                178600
        ));
        musicZones.add(new MusicZone(
                new Vector(-9,38,-3),
                new Vector(12,74,18),
                "Mahito Yokota - Honeyhive Galaxy",
                "total:f3",
                116200
        ));
        musicZones.add(new MusicZone(
                new Vector(-9,78,-3),
                new Vector(12,114,21),
                "linear ring - enchanted love",
                "total:f5",
                130300
        ));
        musicZones.add(new MusicZone(
                new Vector(-9,120,-3),
                new Vector(12,154,18),
                "t+pazolite - Toxic",
                "total:f7",
                182200
        ));
        musicZones.add(new MusicZone(
                new Vector(-20,159,-3),
                new Vector(19,194,18),
                "Kobaryo - Resurrection",
                "total:f9",
                241700
        ));
        musicZones.add(new MusicZone(
                new Vector(-7,190,23),
                new Vector(7,199,44),
                "Lena Raine - My Dearest Friends",
                "total:winroom",
                133400
        ));

        this.plugin = plugin;

        //Runs continuously
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor6redstoneOn();
            }
        }, 0, 40);

        //Runs continuously
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor6redstoneOff();
            }
        }, 20, 40);

    }

    private void floor6redstoneOn() {
        getOriginLocation().getWorld().getBlockAt(f6redstone).setType(Material.REDSTONE_BLOCK);
    }

    private void floor6redstoneOff() {
        getOriginLocation().getWorld().getBlockAt(f6redstone).setType(Material.AIR);
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation();
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(0, 193, 38);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        //Nothing of note
        return;
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        //Nothing of note
        return;
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.SUNFLOWER, false,2);
    }
}
