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

public class ToPH extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public ToPH(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Tower of Polychromatic Highrises", "ToPH", Difficulty.REMORSELESS, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-2,-1,-16),
                new Vector(11,27,-4),
                "Cvmpliant - Vulcan",
                "toph:f1",
                199700
        ));
        musicZones.add(new MusicZone(
                new Vector(5,-1,1),
                new Vector(12,23,9),
                "lexycat - glitter ✩‧₊˚",
                "toph:f2",
                216300
        ));
        musicZones.add(new MusicZone(
                new Vector(0,-1,11),
                new Vector(14,23,27),
                "C4FF31N3 - lain",
                "toph:f3",
                226400
        ));
        musicZones.add(new MusicZone(
                new Vector(19,-1,16),
                new Vector(38,20,27),
                "Pizza Hotline - Level Select",
                "toph:f4",
                326000
        ));
        musicZones.add(new MusicZone(
                new Vector(40,-1,4),
                new Vector(45,23,18),
                "beansclub - sachiel",
                "toph:f5",
                420500
        ));
        //yeah there's more than one f5 because josh made this floor a RIGHT ANGLE FOR SOME REASON
        musicZones.add(new MusicZone(
                new Vector(31,-1,4),
                new Vector(47,23,10),
                "beansclub - sachiel",
                "toph:f5",
                420500
        ));
        musicZones.add(new MusicZone(
                new Vector(19,-1,0),
                new Vector(25,25,9),
                "lexycat - glitter ♪ ₊˚♬ Nightcore",
                "toph:f6",
                191900
                ));
        musicZones.add(new MusicZone(
                new Vector(14,-1,-15),
                new Vector(33,19,-3),
                "Cvmpliant - Ketamine",
                "toph:f7",
                281300
                ));
        musicZones.add(new MusicZone(
                new Vector(36,-1,-15),
                new Vector(45,34,1),
                "Aero-Ji - sex_motion",
                "toph:f8",
                323700
                ));
        musicZones.add(new MusicZone(
                new Vector(326,102,430),
                new Vector(337,130,442),
                "Cvmpliant - Vulcan - Y2K Alternate Version",
                "toph:f9",
                150900
                ));
        musicZones.add(new MusicZone(
                new Vector(21,61,-1),
                new Vector(25,56,6),
                "HOME - Before the Night",
                "toph:f10",
                233400
                ));
        musicZones.add(new MusicZone(
                new Vector(17,94,-7),
                new Vector(20,97,-4),
                "HOME - We're Finally Landing",
                "toph:winroom",
                272300
                ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().setRotation(-90,0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(22, 149, -25);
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
        return new TowerMenuIcon(Material.IRON_BARS, false,15);
    }
}
