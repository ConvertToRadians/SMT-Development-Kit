/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w2;

import io.github.converttoradians.sMT_Developer_Kit.*;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.BlockFace;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class ToTR extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();
    private final Location tpfloor1c1 = getOriginLocation().clone().add(-6,-1,3);
    private final Location tpfloor1c2 = getOriginLocation().clone().add(26,1,66);
    private final Location tpfloor2c1 = getOriginLocation().clone().add(-15,-28,66);
    private final Location tpfloor2c2 = getOriginLocation().clone().add(34,-24,100);
    private final Location spawn2 = getOriginLocation().clone().add(17,3,67);
    private final Location tpfloor3c1 = getOriginLocation().clone().add(-7,0,102);
    private final Location tpfloor3c2 = getOriginLocation().clone().add(30,1,159);
    private final Location spawn3 = getOriginLocation().clone().add(3,1,99);
    private final Location tpfloor4c1 = getOriginLocation().clone().add(-22,-8,161);
    private final Location tpfloor4c2 = getOriginLocation().clone().add(44,-6,216);
    private final Location spawn4 = getOriginLocation().clone().add(11,1,163);

    //Origin is back right corner of the road (behind start)
    public ToTR(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Tower of The Road", "ToTR", Difficulty.HARD, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(0, 0, 0),
                new Vector(27, 18, 38),
                "Kevin Macleod - Morgana Rides",
                "totr:f1",
                246289
        ));
        musicZones.add(new MusicZone(
                new Vector(-9, -2, 40),
                new Vector(27, 18, 59),
                "Borislav Slavov - The Cult of the Absolute",
                "totr:f3",
                223008
        ));
        musicZones.add(new MusicZone(
                new Vector(-9, -28, 63),
                new Vector(32, 16, 97),
                "Ripley's Aquarium Of Canada - Enchanted Abyss (a dream you've had before Edit)",
                "totr:f4",
                84693
        ));
        musicZones.add(new MusicZone(
                new Vector(-11, -1, 99),
                new Vector(32, 28, 158),
                "Apparat - Joel",
                "totr:f6",
                171236
        ));
        musicZones.add(new MusicZone(
                new Vector(-14, -2, 162),
                new Vector(27, 44, 204),
                "Levente Toth - Intro Background (Pitch Shifted)",
                "totr:f9",
                227409
        ));


    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().add(new Vector(10, 1, 1));
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(7, 39, 194);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        TerracottaHandler.handlePurpleTerracotta(playerData.getPlayer(), newLocation, this.getOriginLocation().getWorld(), playerData);
        TerracottaHandler.handleBrownTerracotta(playerData.getPlayer(), newLocation, this.getOriginLocation().getWorld());
        TerracottaHandler.checkYLevels(playerData.getPlayer(), playerData);
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        if(Util.withinPrism(newLocation, tpfloor1c1, tpfloor1c2)) {
            Util.teleportPreserveLook(getStartPosition(), playerData.getPlayer());
            playerData.getPlayer().playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_BREEZE_JUMP, 1, 1);
        }
        if(Util.withinPrism(newLocation, tpfloor2c1, tpfloor2c2)) {
            Util.teleportPreserveLook(spawn2, playerData.getPlayer());
            playerData.getPlayer().playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_BREEZE_JUMP, 1, 1);
        }
        if(Util.withinPrism(newLocation, tpfloor3c1, tpfloor3c2)) {
            Util.teleportPreserveLook(spawn3, playerData.getPlayer());
            playerData.getPlayer().playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_BREEZE_JUMP, 1, 1);
        }
        if(Util.withinPrism(newLocation, tpfloor4c1, tpfloor4c2)) {
            Util.teleportPreserveLook(spawn4, playerData.getPlayer());
            playerData.getPlayer().playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_BREEZE_JUMP, 1, 1);
        }
    }

    @Override
    public void setUp(PlayerData playerData) {
        playerData.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, PotionEffect.INFINITE_DURATION, 5, false, false));
        playerData.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, PotionEffect.INFINITE_DURATION, 5, false, false));
        super.setUp(playerData);
    }

    @Override
    public void tearDown(PlayerData playerData) {
        playerData.getPlayer().removePotionEffect(PotionEffectType.DARKNESS);
        playerData.getPlayer().removePotionEffect(PotionEffectType.NIGHT_VISION);
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.TRIAL_KEY,false,3);
    }
}
