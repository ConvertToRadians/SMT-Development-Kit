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

public class ToSV extends Tower {

    private final ArrayList<MusicZone> musicZones =  new ArrayList<>();

    private final Location f6pusherActivator1 = this.getOriginLocation().clone().add(-15,118,3);
    private final Location f6pusherActivator2 = this.getOriginLocation().clone().add(-19,118,6);
    private final Location f10pusherActivator1 = this.getOriginLocation().clone().add(13,195,12);
    private final Location f10pusherActivator2 = this.getOriginLocation().clone().add(9,216,5);
    private SMT_Developer_Kit plugin;

    public ToSV(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation, SMT_Developer_Kit plugin) {
        super("Tower of Sheep Vengeance", "ToSV", Difficulty.REMORSELESS, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-11,-1,-3),
                new Vector(10,15,18),
                "Funk Fiction - Chemical Plant Zone",
                "tosv:f1",
                205400
        ));
        musicZones.add(new MusicZone(
                new Vector(-14,21,-13),
                new Vector(15,55,18),
                "aran - Casual Encounter",
                "tosv:f2",
                226800
        ));
        musicZones.add(new MusicZone(
                new Vector(-11,61,-3),
                new Vector(10,95,18),
                "Auvic - Upgrades",
                "tosv:f4",
                232300
        ));
        musicZones.add(new MusicZone(
                new Vector(-14,101,-13),
                new Vector(15,135,18),
                "Xtrullor - Supernova",
                "tosv:f6",
                311900
        ));
        musicZones.add(new MusicZone(
                new Vector(-18,141,-15),
                new Vector(17,177,21),
                "Team Grimoire - Rrhar'il",
                "tosv:f8",
                140200
        ));
        musicZones.add(new MusicZone(
                new Vector(-46,-112,-34),
                new Vector(24,-24,39),
                "OMORI - Acrophobia",
                "tosv:basement",
                142400
        ));
        musicZones.add(new MusicZone(
                new Vector(30,-124,-2),
                new Vector(44,-113,15),
                "Da Vinci's Notebook - Another Irish Drinking Song",
                "tosv:unlucky",
                237200
        ));
        musicZones.add(new MusicZone(
                new Vector(-42,181,-31),
                new Vector(31,231,34),
                "Camellia - Galaxy Burst",
                "tosv:f10",
                249000
        ));
        musicZones.add(new MusicZone(
                new Vector(-3,250,-28),
                new Vector(2,253,1),
                "Mahito Yokoto - Luma",
                "tosv:winroom",
                56800
        ));

        this.plugin = plugin;

        //Runs continuously
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor6pusherA();
            }
        }, 0, 80);

        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor6pusherB();
            }
        }, 20, 80);

        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor6pusherC();
            }
        }, 40, 80);

        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor6pusherD();
            }
        }, 60, 80);

        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor10pusherA();
            }
        }, 0, 20);

        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {

            @Override
            public void run() {
                floor10pusherB();
            }
        }, 10, 20);
    }

    private void floor6pusherA() {
        getOriginLocation().getWorld().getBlockAt(f6pusherActivator1).setType(Material.REDSTONE_BLOCK);
        getOriginLocation().getWorld().getBlockAt(f10pusherActivator2).setType(Material.REDSTONE_BLOCK);
    }

    private void floor6pusherB() {
        getOriginLocation().getWorld().getBlockAt(f6pusherActivator1).setType(Material.AIR);
        getOriginLocation().getWorld().getBlockAt(f10pusherActivator2).setType(Material.AIR);
    }

    private void floor6pusherC() {
        getOriginLocation().getWorld().getBlockAt(f6pusherActivator2).setType(Material.REDSTONE_BLOCK);
        getOriginLocation().getWorld().getBlockAt(f10pusherActivator2).setType(Material.REDSTONE_BLOCK);
    }

    private void floor6pusherD() {
        getOriginLocation().getWorld().getBlockAt(f6pusherActivator2).setType(Material.AIR);
        getOriginLocation().getWorld().getBlockAt(f10pusherActivator2).setType(Material.AIR);
    }

    private void floor10pusherA() {
        getOriginLocation().getWorld().getBlockAt(f10pusherActivator1).setType(Material.REDSTONE_BLOCK);
    }

    private void floor10pusherB() {
        getOriginLocation().getWorld().getBlockAt(f10pusherActivator1).setType(Material.AIR);
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation();
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(-1, 251, -26);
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
        return new TowerMenuIcon(Material.SHEEP_SPAWN_EGG, false,16);
    }
}
