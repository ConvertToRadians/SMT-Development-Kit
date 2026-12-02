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

public class SoBE extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public SoBE(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Steeple of Biome Exploration", "SoBE", Difficulty.EASY, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-37,-3,-4),
                new Vector(4,14,17),
                "Prymony - Sakura",
                "sobe:f1",
                205000
        ));
        musicZones.add(new MusicZone(
                new Vector(-37,20,-4),
                new Vector(4,34,17),
                "Bernth - Eulogy",
                "sobe:f3",
                180400
        ));
        musicZones.add(new MusicZone(
                new Vector(-37,40,-4),
                new Vector(4,54,17),
                "syncatto - Blossom",
                "sobe:f5",
                163900
        ));
        musicZones.add(new MusicZone(
                new Vector(-43,46,19),
                new Vector(-26,61,34),
                "Ari Gumora - Set Your Heart Ablaze",
                "sobe:winroom",
                184300
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().setRotation(90,0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(-34, 51, 28);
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
        TerracottaHandler.handleLimeTerracotta(playerData.getPlayer(), newLocation, playerData.getWorld().getServerWorld());
        return;
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.RED_MUSHROOM, false,1);
    }
}
