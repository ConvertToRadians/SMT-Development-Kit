/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.*;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import org.bukkit.block.BlockFace;

import java.util.ArrayList;

public class SoDM extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public SoDM(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Steeple of Dihydrogen Monoxide", "SoDM", Difficulty.DIFFICULT, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-10,-2,-18),
                new Vector(11,15,3),
                "Sine - Rising Water (SMT OST)",
                "sodm:f1",
                105000
        ));
        musicZones.add(new MusicZone(
                new Vector(-10,18,-18),
                new Vector(11,55,3),
                "Kry.exe - Hibike!! (Extended Mix)",
                "sodm:f2",
                186800
        ));
        musicZones.add(new MusicZone(
                new Vector(-15,60,-18),
                new Vector(17,95,3),
                "Laur - KOTONOHA",
                "sodm:f4",
                242200
        ));
        musicZones.add(new MusicZone(
                new Vector(-15,101,-18),
                new Vector(17,118,3),
                "Toby Fox - Quiet Water",
                "sodm:winroom",
                64600
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().setRotation(-180,0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(1, 103, -3);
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
        return new TowerMenuIcon(Material.WATER_BUCKET, false,7);
    }
}
