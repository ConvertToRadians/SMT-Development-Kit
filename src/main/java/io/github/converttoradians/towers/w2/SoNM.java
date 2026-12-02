/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w2;

import io.github.converttoradians.sMT_Developer_Kit.Difficulty;
import io.github.converttoradians.sMT_Developer_Kit.MusicZone;
import io.github.converttoradians.sMT_Developer_Kit.Tower;
import io.github.converttoradians.sMT_Developer_Kit.TowerMenuIcon;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class SoNM extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    //Origin is front right corner (facing tower)
    public SoNM(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Steeple of New Magic", "SoNM", Difficulty.DIFFICULT, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(0,0,-21),
                new Vector(21,18,0),
                "jacal - escape",
                "sonm:f1",
                195505
        ));
        musicZones.add(new MusicZone(
                new Vector(0,23,-21),
                new Vector(21,37,0),
                "Verse Metrics - Evil Only Travels In Straight Lines",
                "sonm:f2",
                183515
        ));
        musicZones.add(new MusicZone(
                new Vector(0,43,-21),
                new Vector(21,57,0),
                "The Bog Bodies - Rabbitology",
                "sonm:f3",
                170087
        ));
        musicZones.add(new MusicZone(
                new Vector(0,63,-21),
                new Vector(21,77,0),
                "Polyphia - 40oz",
                "sonm:f4",
                233880
        ));
        musicZones.add(new MusicZone(
                new Vector(0,83,-21),
                new Vector(21,97,0),
                "adore - dancing while the world burns",
                "sonm:f5",
                152145
        ));
        musicZones.add(new MusicZone(
                new Vector(0,103,-21),
                new Vector(21,117,0),
                "past self - 녹슨 칼",
                "sonm:f6",
                193885
        ));
        musicZones.add(new MusicZone(
                new Vector(22,94,-15),
                new Vector(32,120,-7),
                "creature - half·alive",
                "sonm:winroom",
                324106
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().add(11,1,-11).setRotation(-90, 0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(31,95,-11);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.AMETHYST_CLUSTER,false,5);
    }
}
