/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.*;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class SoHBM extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public SoHBM(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Steeple of Happy Birthday Michael", "SoHBM", Difficulty.MEDIUM, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-6,-2,-2),
                new Vector(15,16,19),
                "The Living Tombstone - It's Been So Long",
                "sohbm:f1",
                175000
        ));
        musicZones.add(new MusicZone(
                new Vector(-6,-2,19),
                new Vector(15,16,39),
                "Metallica - Enter Sandman",
                "sohbm:f2",
                331700
        ));
        musicZones.add(new MusicZone(
                new Vector(-26,-2,19),
                new Vector(-7,16,39),
                "Addison Rae - Diet Pepsi",
                "sohbm:f3",
                169900
        ));
        musicZones.add(new MusicZone(
                new Vector(-26,-2,-2),
                new Vector(-7,16,19),
                "The Living Tombstone - Die In A Fire",
                "sohbm:f4",
                185700
        ));
        musicZones.add(new MusicZone(
                new Vector(-26,20,-2),
                new Vector(15,45,39),
                "Taylor Swift - 22",
                "sohbm:f5",
                232300
        ));
        musicZones.add(new MusicZone(
                new Vector(-61,42,17),
                new Vector(-35,57,30),
                "R3 Music Box - Happy Birthday To You",
                "sohbm:winroom",
                37000
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation();
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(-55, 45, 23);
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
        return new TowerMenuIcon(Material.CAKE, false,6);
    }
}
