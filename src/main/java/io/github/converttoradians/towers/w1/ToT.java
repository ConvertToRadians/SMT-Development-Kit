/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.*;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.BlockFace;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;

public class ToT extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    private final Location f6button1 = getOriginLocation().clone().add(-12, 117, 9);
    private final Location f6button2 = getOriginLocation().clone().add(-12, 117, -6);
    private final Location f6button3 = getOriginLocation().clone().add(3, 117, -6);
    private final Location f6button4 = getOriginLocation().clone().add(3, 117, 9);

    private final Location f6finalButton = getOriginLocation().clone().add(-4, 101, 9);

    private final Location f9button = getOriginLocation().clone().add(new Vector(-4, 168, 1));

    private final Location f9floor1c1 = getOriginLocation().clone().add(new Vector(-11, 162, -27));
    private final Location f9floor1c2 = getOriginLocation().clone().add(new Vector(1, 165, -8));
    private final Location f9field1c1 = getOriginLocation().clone().add(new Vector(-11, 164, -27));
    private final Location f9field1c2 = getOriginLocation().clone().add(new Vector(1, 171, -8));
    private final Location f9spawn1 = getOriginLocation().clone().add(new Vector(-4, 168, -4.5));
    private final Location f9clear1c1 = getOriginLocation().clone().add(new Vector(-6, 164, -31));
    private final Location f9clear1c2 = getOriginLocation().clone().add(new Vector(-3, 167, -28));

    private final Location f9floor2c1 = getOriginLocation().clone().add(new Vector(-32, 162, -6));
    private final Location f9floor2c2 = getOriginLocation().clone().add(new Vector(-13, 165, 7));
    private final Location f9field2c1 = getOriginLocation().clone().add(new Vector(-32, 164, -6));
    private final Location f9field2c2 = getOriginLocation().clone().add(new Vector(-13, 171, 7));
    private final Location f9spawn2 = getOriginLocation().clone().add(new Vector(-14.5, 168, 2));
    private final Location f9clear2c1 = getOriginLocation().clone().add(new Vector(-37, 164, 0));
    private final Location f9clear2c2 = getOriginLocation().clone().add(new Vector(-34, 168, 3));

    private final Location f9floor3c1 = getOriginLocation().clone().add(new Vector(-10, 162, 10));
    private final Location f9floor3c2 = getOriginLocation().clone().add(new Vector(2, 165, 30));
    private final Location f9field3c1 = getOriginLocation().clone().add(new Vector(-10, 164, 10));
    private final Location f9field3c2 = getOriginLocation().clone().add(new Vector(2, 171, 29));
    private final Location f9spawn3 = getOriginLocation().clone().add(new Vector(-4, 168, 9.5));
    private final Location f9clear3c1 = getOriginLocation().clone().add(new Vector(-6, 164, 31));
    private final Location f9clear3c2 = getOriginLocation().clone().add(new Vector(-3, 168, 34));

    private final Location f9floor4c1 = getOriginLocation().clone().add(new Vector(4, 162, -5));
    private final Location f9floor4c2 = getOriginLocation().clone().add(new Vector(24, 165, 7));
    private final Location f9field4c1 = getOriginLocation().clone().add(new Vector(4, 164, -5));
    private final Location f9field4c2 = getOriginLocation().clone().add(new Vector(23, 171, 7));
    private final Location f9spawn4 = getOriginLocation().clone().add(new Vector(3.5, 168, 2));
    private final Location f9clear4c1 = getOriginLocation().clone().add(new Vector(25, 164, 0));
    private final Location f9clear4c2 = getOriginLocation().clone().add(new Vector(28, 168, 3));

    private final Floor9Trial[] f9trials = {new Floor9Trial(f9floor1c1, f9floor1c2, f9field1c1, f9field1c2, f9spawn1, f9clear1c1, f9clear1c2, "f9_1"),
            new Floor9Trial(f9floor2c1, f9floor2c2, f9field2c1, f9field2c2, f9spawn2, f9clear2c1, f9clear2c2, "f9_2"),
            new Floor9Trial(f9floor3c1, f9floor3c2, f9field3c1, f9field3c2, f9spawn3, f9clear3c1, f9clear3c2, "f9_3"),
            new Floor9Trial(f9floor4c1, f9floor4c2, f9field4c1, f9field4c2, f9spawn4, f9clear4c1, f9clear4c2, "f9_4"),};

    private final HashMap<PlayerData, Long> floor9timers = new HashMap<>();

    public ToT(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Tower of Tesseracts", "ToT", Difficulty.CHALLENGING, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-20, -2, -14),
                new Vector(11, 15, 12),
                "Djjaner - Speedbreaker",
                "tot:f1",
                178400
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 20, -14),
                new Vector(11, 36, 12),
                "TMM43 - Ultimate Destruction",
                "tot:f2",
                166400
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 40, -14),
                new Vector(11, 56, 12),
                "TMM43 - Eurodancer",
                "tot:f3",
                124900
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 60, -14),
                new Vector(11, 76, 12),
                "SHK - Identity Pt. 2",
                "tot:f4",
                180200
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 80, -14),
                new Vector(11, 96, 12),
                "II-L - SPUTNIK-3",
                "tot:f5",
                173800
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 100, -14),
                new Vector(11, 116, 12),
                "Camellia - Routing",
                "tot:f6",
                120100
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 120, -14),
                new Vector(11, 136, 12),
                "xi - Zauberkugel",
                "tot:f7",
                114800
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 140, -14),
                new Vector(11, 156, 12),
                "a_hisa - Logical Stimulus",
                "tot:f8",
                278700
        ));
        musicZones.add(new MusicZone(
                new Vector(-30, 160, -24),
                new Vector(21, 176, 22),
                "Mykra - Wish Upon Twin Stars Redux",
                "tot:f9",
                190800
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 180, -14),
                new Vector(11, 188, 12),
                "xi - Valhalla",
                "tot:f10",
                216000
        ));
        musicZones.add(new MusicZone(
                new Vector(-20, 192, -14),
                new Vector(11, 208, 12),
                "xi - ハッピーエンドオブザワールド",
                "tot:winroom",
                387200
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().setRotation(-180,0);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(-5, 201, 2);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    //Class for the four trials on floor 9
    static class Floor9Trial {
        //Floor that sends you back to spawn
        Location tpFloorCorner1;
        Location tpFloorCorner2;
        //Prism that decrements a timer
        Location trialFieldCorner1;
        Location trialFieldCorner2;
        //Spawn point of trial
        Location spawn;
        //Prism that marks the trial as cleared
        Location trialClearCorner1;
        Location trialClearCorner2;
        //Flag to give player once they lear the trial
        String flag;

        public Floor9Trial(Location tpFloorCorner1, Location tpFloorCorner2, Location trialFieldCorner1, Location trialFieldCorner2, Location spawn, Location trialClearCorner1, Location trialClearCorner2, String flag) {
            this.tpFloorCorner1 = tpFloorCorner1;
            this.tpFloorCorner2 = tpFloorCorner2;
            this.trialFieldCorner1 = trialFieldCorner1;
            this.trialFieldCorner2 = trialFieldCorner2;
            this.spawn = spawn;
            this.trialClearCorner1 = trialClearCorner1;
            this.trialClearCorner2 = trialClearCorner2;
            this.flag = flag;
        }
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        boolean inTrial = false;
        for (Floor9Trial f9trial : f9trials) {
            //tp area
            if (Util.withinPrism(newLocation, f9trial.tpFloorCorner1, f9trial.tpFloorCorner2)) {
                Util.teleportPreserveLook(f9trial.spawn, playerData.getPlayer());
                playerData.getPlayer().playSound(playerData.getPlayer(), Sound.ENTITY_LIGHTNING_BOLT_IMPACT, 1, 1);
                floor9timers.remove(playerData);
            }
            //Checks successful completion of area
            if (Util.withinPrism(newLocation, f9trial.trialClearCorner1, f9trial.trialClearCorner2)) {
                playerData.getAdditionalFlags().add(f9trial.flag);
                Util.teleportPreserveLook(f9trial.spawn, playerData.getPlayer());
                playerData.getPlayer().playSound(playerData.getPlayer(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1, 1);
                floor9timers.remove(playerData);
            }
            //Initializes timer for area
            if (Util.withinPrism(newLocation, f9trial.trialFieldCorner1, f9trial.trialFieldCorner2)) {
                if (!floor9timers.containsKey(playerData)) {
                    floor9timers.put(playerData, System.currentTimeMillis() + 15000);
                }
                inTrial = true;
            }
        }
        if(!inTrial) {
            floor9timers.remove(playerData);
        }
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        if (floor9timers.containsKey(playerData)) {
            //Show timer
            playerData.getPlayer().showTitle(Title.title(Component.text((int) (floor9timers.get(playerData) - System.currentTimeMillis()) / 1000), Component.text(""), Title.Times.times(Duration.ZERO, Duration.ofSeconds(1), Duration.ZERO)));
            //Time expired on timer
            if (floor9timers.get(playerData) - System.currentTimeMillis() < 0) {
                for (Floor9Trial f9trial : f9trials) {
                    if (Util.withinPrism(newLocation, f9trial.trialClearCorner1, f9trial.trialClearCorner2)) {
                        Util.teleportPreserveLook(f9trial.spawn, playerData.getPlayer());
                        playerData.getPlayer().playSound(playerData.getPlayer(), Sound.ENTITY_LIGHTNING_BOLT_IMPACT, 1, 1);
                    }
                }
                floor9timers.remove(playerData);
            }
        }
    }

    @Override
    public void handleButtonPresses(PlayerInteractEvent event, PlayerData playerData) {
        assert event.getClickedBlock() != null;
        //Floor 6 individual buttons
        if (event.getClickedBlock().getLocation().equals(f6button1)) {
            playerData.getAdditionalFlags().add("f6_1");
        }
        if (event.getClickedBlock().getLocation().equals(f6button2)) {
            playerData.getAdditionalFlags().add("f6_2");
        }
        if (event.getClickedBlock().getLocation().equals(f6button3)) {
            playerData.getAdditionalFlags().add("f6_3");
        }
        if (event.getClickedBlock().getLocation().equals(f6button4)) {
            playerData.getAdditionalFlags().add("f6_4");
        }
        //Floor 6 flags check
        if (event.getClickedBlock().getLocation().equals(f6finalButton)) {
            if (playerData.getAdditionalFlags().contains("f6_1") &&
                    playerData.getAdditionalFlags().contains("f6_2") &&
                    playerData.getAdditionalFlags().contains("f6_3") &&
                    playerData.getAdditionalFlags().contains("f6_4")) {
                Util.teleportPreserveLook(getOriginLocation().clone().add(new Vector(-4, 102, 5)), playerData.getPlayer());
            } else {
                int count = 4;
                count -= playerData.getAdditionalFlags().contains("f6_1") ? 1 : 0;
                count -= playerData.getAdditionalFlags().contains("f6_2") ? 1 : 0;
                count -= playerData.getAdditionalFlags().contains("f6_3") ? 1 : 0;
                count -= playerData.getAdditionalFlags().contains("f6_4") ? 1 : 0;

                playerData.getPlayer().sendMessage(Component.text("Still need " + count + " buttons on this floor!"));
            }
        }
        //Floor 9 flags check
        if (event.getClickedBlock().getLocation().equals(f9button)) {
            if (playerData.getAdditionalFlags().contains("f9_1") &&
                    playerData.getAdditionalFlags().contains("f9_2") &&
                    playerData.getAdditionalFlags().contains("f9_3") &&
                    playerData.getAdditionalFlags().contains("f9_4")) {
                Util.teleportPreserveLook(getOriginLocation().clone().add(new Vector(-4, 171, 2)), playerData.getPlayer());
            } else {
                int count = 4;
                count -= playerData.getAdditionalFlags().contains("f9_1") ? 1 : 0;
                count -= playerData.getAdditionalFlags().contains("f9_2") ? 1 : 0;
                count -= playerData.getAdditionalFlags().contains("f9_3") ? 1 : 0;
                count -= playerData.getAdditionalFlags().contains("f9_4") ? 1 : 0;

                playerData.getPlayer().sendMessage(Component.text("Still need to complete " + count + " trials on this floor!"));
            }
        }
    }

    @Override
    public void tearDown(PlayerData playerData) {
        //Removes flags if they're there
        playerData.getAdditionalFlags().remove("f6_1");
        playerData.getAdditionalFlags().remove("f6_2");
        playerData.getAdditionalFlags().remove("f6_3");
        playerData.getAdditionalFlags().remove("f6_4");
        playerData.getAdditionalFlags().remove("f9_1");
        playerData.getAdditionalFlags().remove("f9_2");
        playerData.getAdditionalFlags().remove("f9_3");
        playerData.getAdditionalFlags().remove("f9_4");
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.END_CRYSTAL, false,11);
    }
}
