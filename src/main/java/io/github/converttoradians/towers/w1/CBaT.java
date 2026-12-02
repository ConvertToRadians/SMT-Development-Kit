/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.Difficulty;
import io.github.converttoradians.sMT_Developer_Kit.MusicZone;
import io.github.converttoradians.sMT_Developer_Kit.Tower;
import io.github.converttoradians.sMT_Developer_Kit.TowerMenuIcon;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class CBaT extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public CBaT(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Could Be a Tower", "CBaT", Difficulty.CATASTROPHIC, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-12,-2,-13),
                new Vector(19,6,20),
                "Creo - Dimension",
                "cbat:f1",
                192100
        ));
        musicZones.add(new MusicZone(
                new Vector(-12,10,-13),
                new Vector(19,16,20),
                "Lorna Shore - Pain Remains II: After All I've Done, I'll Disappear (Instrumental)",
                "cbat:f2",
                337000
        ));
        musicZones.add(new MusicZone(
                new Vector(-12,20,-13),
                new Vector(19,26,20),
                "Suehiro Kenichirou - Death",
                "cbat:f3",
                93400
        ));
        musicZones.add(new MusicZone(
                new Vector(25,28,-4),
                new Vector(36,35,8),
                "Adam Sandler - At a Medium Pace",
                "cbat:winroom",
                197900
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().setRotation(-90,0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(34, 29, 4);
    }

    @Override
    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.END_ROD, true,23);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }
}
