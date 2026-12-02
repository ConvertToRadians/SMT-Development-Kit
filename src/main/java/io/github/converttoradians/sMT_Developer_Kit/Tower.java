/*
 * Created by Sine on 2026.7.19
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.List;

public abstract class Tower extends Area {

    private String name;
    private final String acronym;
    private final Difficulty difficulty;
    private final Location portalCorner1;
    private final Location portalCorner2;
    private final BlockFace portalFacing;
    private final Location originLocation;

    /**
     * Constructor
     * @param name Name of the tower
     * @param acronym Tower's acronym
     * @param difficulty Tower's difficulty
     * @param portalCorner1 In-world location of the bottom left corner of the portal to the tower
     * @param portalCorner2 In-world location of the top right corner of the portal to the tower
     * @param originLocation In-world location of the tower's "origin point"
     *                       The origin is an arbitrary point that all in-tower locations should be referenced from
     *                       For example, music zones should be defined by their distance from the origin
     */
    public Tower(String name, String acronym, Difficulty difficulty, Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super(name);
        this.acronym = acronym;
        this.difficulty = difficulty;
        this.portalCorner1 = portalCorner1;
        this.portalCorner2 = portalCorner2;
        this.portalFacing = portalFacing;
        this.originLocation = originLocation;
    }

    public String getAcronym() {
        return acronym;
    }
    public Difficulty getDifficulty() {
        return difficulty;
    }
    public Location getPortalCorner1() {
        return portalCorner1;
    }
    public Location getPortalCorner2() {
        return portalCorner2;
    }
    public BlockFace getPortalFacing() {
        return portalFacing;
    }

    //To be implemented by subclasses, returns that specific Tower's start
    //Should be defined as an offset from the origin
    public abstract Location getStartPosition();

    //To be implemented by subclasses, returns that specific Tower's winpad
    //Should be defined as an offset from the origin
    public abstract Location getWinpadPosition();

    //In-game location of the arbitrary position in the tower that all tower-specific features
    //can be referenced locationally as a distance from said location. Think of it like an
    //anchor point that the rest of the tower is built around. Good origins to pick as a developer
    //could be the spawn point in the tower, the bottom front left corner of the frame, etc.
    public Location getOriginLocation() {
        return originLocation;
    }

    //Any tower specific setup
    public void setUp(PlayerData playerData) {
        FileConfiguration attemptsConfig =  SMT_Developer_Kit.getTowerAttemptsConfig();

        List<String> attempts = attemptsConfig.getStringList(playerData.getPlayer().getUniqueId().toString());

        int numOfAttempts = 0;

        for(String attempt: attempts) {
            if(attempt.startsWith(getAcronym() + "_")) {
                numOfAttempts = Integer.parseInt(attempt.substring(getAcronym().length() + 1));
                attempts.remove(attempt);
                break;
            }
        }

        numOfAttempts = numOfAttempts + 1;
        attempts.add(getAcronym()+"_"+numOfAttempts);
        attemptsConfig.set(playerData.getPlayer().getUniqueId().toString(), attempts);
        SMT_Developer_Kit.save();
    }

    //Any tower specific teardown
    public void tearDown(PlayerData playerData) {
        return;
    }

    //Anything that should happen if a player enables all-jump in the tower
    public void allJumpSetUp(PlayerData playerData) {
        return;
    }

    //Handles movement throughout music zones
    public void handleMusicMoves(Location newLocation, PlayerData playerData) {
        for (MusicZone musicZone : getMusicZones()) {
            if(Util.withinPrism(newLocation, getOriginLocation().clone().add(musicZone.getCorner1()), getOriginLocation().clone().add(musicZone.getCorner2()))) {
                super.handleMusicMove(playerData, musicZone);
            }
        }
    }

    public abstract TowerMenuIcon getTowerMenuIcon();
}
