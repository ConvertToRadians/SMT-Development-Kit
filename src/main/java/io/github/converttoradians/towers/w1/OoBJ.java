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

public class OoBJ extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();
    private final Location chicken = getOriginLocation().clone().add(3,353,-31);

    public OoBJ(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Obelisk of Beef Jumping", "OoBJ", Difficulty.EASY, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-12,-5,-29),
                new Vector(19,335,15),
                "Yo-Yo Ma - Bach: Cello Suite No. 1 in G Major, Prélude",
                "oobj:f1",
                145200
        ));
        musicZones.add(new MusicZone(
                new Vector(-6,-2,-55),
                new Vector(15,353,-34),
                "Claude Debussy - Clair De Lune",
                "oobj:f17",
                262500
        ));
        musicZones.add(new MusicZone(
                new Vector(-5,353,-31),
                new Vector(12,363,-15),
                "Kotoro Oshio - Cherry Blossom Time (Sungha Jung Cover)",
                "oobj:winroom",
                264800
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation();
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(4, 358, -19);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        //jump for beef
        if(newLocation.clone().add(0,-.1,0).getBlock().getLocation().equals(chicken)){
            playerData.getPlayer().kill();
        }
    }

    @Override
    public void setUp(PlayerData playerData) {
        playerData.getPlayer().setFoodLevel(5);
        super.setUp(playerData);
    }

    @Override
    public void tearDown(PlayerData playerData) {
        playerData.getPlayer().setFoodLevel(20);
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        playerData.getPlayer().setFoodLevel(5);
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.BEEF, true,21);
    }
}
