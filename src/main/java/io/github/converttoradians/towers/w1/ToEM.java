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

public class ToEM extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public ToEM(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Tower of Evolved Movement", "ToEM", Difficulty.DIFFICULT, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-10,-2,-5),
                new Vector(11,35,16),
                "Schtiffles - The Funk Tank",
                "toem:f1",
                166200
        ));
        musicZones.add(new MusicZone(
                new Vector(-10,40,-5),
                new Vector(11,75,16),
                "Panda Eyes & Teminite - Highscore",
                "toem:f3",
                259300
        ));
        musicZones.add(new MusicZone(
                new Vector(12,58,-5),
                new Vector(33,96,16),
                "Pegboard Nerds - FrainBreeze",
                "toem:f5",
                233500
        ));
        musicZones.add(new MusicZone(
                new Vector(12,100,-5),
                new Vector(33,156,16),
                "NitroFun - New Game",
                "toem:f7",
                259500
        ));
        musicZones.add(new MusicZone(
                new Vector(-10,98,-5),
                new Vector(11,115,16),
                "Yume Nikki - Mall Stairs",
                "toem:f8",
                102200
        ));
        musicZones.add(new MusicZone(
                new Vector(-10,120,-5),
                new Vector(11,155,16),
                "nanobii - Rainbow Road",
                "toem:f9",
                174000
        ));
        musicZones.add(new MusicZone(
                new Vector(-3,177,8),
                new Vector(5,181,29),
                "Toby Fox - Here We Are",
                "toem:winroom",
                126300
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().setRotation(-90,0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(2, 176, 24);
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
        TerracottaHandler.handleAllBlocks(playerData);
        return;
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.MAGENTA_GLAZED_TERRACOTTA, false,10);
    }

}
