/*
 * Created by Sine on 2026.8.11
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w2;

import io.github.converttoradians.sMT_Developer_Kit.*;
import io.github.converttoradians.sMT_Developer_Kit.Difficulty;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

public class SoAR extends Tower {

    private SMT_Developer_Kit plugin;

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    private final HashMap<Player, Integer> acidFloors = new HashMap<>();
    private final HashMap<Player, Integer> acidFloorTasks = new HashMap<>();
    private final HashMap<Player, Integer> rainTasks = new HashMap<>();
    private final HashMap<Player, ArrayList<Integer>> brokenBlockTasks = new HashMap<>();
    private final HashMap<Player, HashSet<HashSet<Block>>> breakingBlocks = new HashMap<>();
    private final HashMap<Player, HashSet<HashSet<Block>>> brokenBlocks = new HashMap<>();
    private final HashMap<Player, Integer> bestFloor = new HashMap<>();

    private final Location rainCorner1 = getOriginLocation().clone().add(0, 81, 0);
    private final Location rainCorner2 = getOriginLocation().clone().add(21, 100, 21);

    private final int debugFloor = 1;

    //Origin is front left corner (facing tower)
    public SoAR(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation, SMT_Developer_Kit plugin) {
        super("Steeple of Acid Rain", "SoAR", Difficulty.CHALLENGING, portalCorner1, portalCorner2, portalFacing, originLocation);

        this.plugin = plugin;

        musicZones.add(new MusicZone(
                new Vector(0, 0, 0),
                new Vector(21, 37, 21),
                "Koji Kondo - Speedy Comet",
                "soar:f1",
                89294
        ));
        musicZones.add(new MusicZone(
                new Vector(0,41,0),
                new Vector(21,78,21),
                "Boom Kitty - Power Trip",
                "soar:f3",
                226356
        ));
        musicZones.add(new MusicZone(
                new Vector(0,81,0),
                new Vector(21,100,21),
                "BlackY - GENOC!DER",
                "soar:f5",
                251722
        ));
        musicZones.add(new MusicZone(
                new Vector(21,101,4),
                new Vector(39,115,24),
                "ConcernedApe - A Sad Story",
                "soar:winroom",
                59015
        ));
    }

    @Override
    public Location getStartPosition() {
        if (debugFloor == 1) {
            //FLOOR 1
            return getOriginLocation().clone().add(11, 1, 10).setRotation(0, 0);
        } else if (debugFloor == 2) {
            //FLOOR 2
            return getOriginLocation().clone().add(10, 20, 1);
        } else if (debugFloor == 3) {
            //FLOOR 3
            return getOriginLocation().clone().add(11, 42, 13);
        } else if (debugFloor == 4){
            //FLOOR 4
            return getOriginLocation().clone().add(20,62,16);
        } else {
            //FLOOR 5
            return getOriginLocation().clone().add(10,84,11);
        }

    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(33,104,10);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void setUp(PlayerData playerData) {
        Player p = playerData.getPlayer();
        p.setSaturatedRegenRate(40);


        if (debugFloor == 1) {
            //FLOOR 1
            acidFloors.put(p, -5);
        } else if (debugFloor == 2) {
            //FLOOR 2
            acidFloors.put(p, 16);
        } else if (debugFloor == 3) {
            //FLOOR 3
            acidFloors.put(p, 30);
        } else if (debugFloor == 4) {
            //FLOOR 4
            acidFloors.put(p,47);
        }  else {
            //FLOOR 5
            acidFloors.put(p,70);
        }


        int sched = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, new Runnable() {
            @Override
            public void run() {
                if (acidFloors.get(p) < 98) {
                    acidFloors.put(p, acidFloors.get(p) + 1);
                    redrawAcid(p, acidFloors.get(p));
                }
            }
        }, 100, 60);

        acidFloorTasks.put(p, sched);

        brokenBlocks.put(p, new HashSet<>());
        breakingBlocks.put(p, new HashSet<>());
        brokenBlockTasks.put(p, new ArrayList<>());

        bestFloor.put(p, 0);

        Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            @Override
            public void run() {
                setUpBreakingBlocks(p);
            }
        }, 20);

        super.setUp(playerData);

    }

    private void setUpBreakingBlocks(Player p) {
        BlockData crackedData = Material.CRACKED_STONE_BRICKS.createBlockData();
        for (int x = 1; x < 21; x++) {
            for (int y = 30; y < 100; y++) {
                for (int z = 1; z < 21; z++) {
                    if (getOriginLocation().clone().add(x, y, z).getBlock().getType() == Material.VOID_AIR) {
                        p.sendBlockChange(getOriginLocation().clone().add(x, y, z), crackedData);
                    }
                }
            }
        }
    }

    private void redrawAcid(Player p, int acidFloor) {
        BlockData blockData = Material.GREEN_WOOL.createBlockData();
        for (int x = 1; x < 21; x++) {
            for (int z = 1; z < 21; z++) {
                p.sendBlockChange(this.getOriginLocation().clone().add(new Vector(x, acidFloor, z)), blockData);
            }
        }
    }

    private void resetChanges(Player p) {
        for (int x = 1; x < 21; x++) {
            for (int y = -5; y < 100; y++) {
                for (int z = 1; z < 21; z++) {
                    Location loc = getOriginLocation().clone().add(new Vector(x, y, z));
                    p.sendBlockChange(loc, this.getOriginLocation().getWorld().getBlockData(loc));
                }
            }
        }
    }

    @Override
    public void tearDown(PlayerData playerData) {

        Player p = playerData.getPlayer();

        if(!playerData.isAllJumping()) {
            acidFloors.remove(p);
            Bukkit.getScheduler().cancelTask(acidFloorTasks.get(p));
            acidFloorTasks.remove(p);
        }
        p.setSaturatedRegenRate(10);
        if (rainTasks.containsKey(p)) {
            Bukkit.getScheduler().cancelTask(rainTasks.get(p));
            rainTasks.remove(p);
        }
        p.resetPlayerWeather();
        brokenBlocks.remove(p);
        breakingBlocks.remove(p);
        for (int i = 0; i < brokenBlockTasks.get(p).size(); i++) {
            Bukkit.getScheduler().cancelTask(brokenBlockTasks.get(p).get(i));
        }
        brokenBlockTasks.remove(p);
        bestFloor.remove(p);
        resetChanges(p);
    }

    @Override
    public void allJumpSetUp(PlayerData playerData) {
        Player p = playerData.getPlayer();

        acidFloors.remove(p);
        Bukkit.getScheduler().cancelTask(acidFloorTasks.get(p));
        acidFloorTasks.remove(p);
    }

    private boolean isSheltered(Location loc) {
        for (int y = 0; y < 20; y++) {
            if (!loc.getWorld().getBlockAt(loc.clone().add(0, y, 0)).getBlockData().getMaterial().equals(Material.AIR)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        Player p = playerData.getPlayer();

        Block blockBelow = newLocation.getWorld().getBlockAt(newLocation.clone().add(0, -.1, 0));
        if (blockBelow.getType().equals(Material.VOID_AIR)) {
            breakPlatform(blockBelow, p);
        }

        if(p.getLocation().getY() > getOriginLocation().getY() + 2 && bestFloor.get(p) < 1) {
            bestFloor.put(p, 1);
            p.playSound(p.getLocation(), "soar:warning1", SoundCategory.MUSIC, 1, 1);
        }
        if(p.getLocation().getY() > getOriginLocation().getY() + 42 && bestFloor.get(p) < 3) {
            bestFloor.put(p, 3);
            p.playSound(p.getLocation(), "soar:warning3", SoundCategory.MUSIC, 1, 1);
        }
        if(p.getLocation().getY() > getOriginLocation().getY() + 82 && bestFloor.get(p) < 5) {
            bestFloor.put(p, 5);
            p.playSound(p.getLocation(), "soar:warning5", SoundCategory.MUSIC, 1, 1);
        }

    }

    /**
     * Breaks a platform if it is not already broken
     *
     * @param blockBelow part of the platform to break
     * @param p          Player the platform is breaking for
     */
    private void breakPlatform(Block blockBelow, Player p) {
        if (isAlreadyBreaking(blockBelow, breakingBlocks.get(p), brokenBlocks.get(p))) {
            return;
        }

        HashSet<Block> currentCrackedPlatform = new HashSet<>();
        findAdjacentCrackedBlocks(currentCrackedPlatform, blockBelow, BlockFace.SELF);
        breakingBlocks.get(p).add(currentCrackedPlatform);
        BlockData normalData = Material.CRACKED_STONE_BRICKS.createBlockData();
        BlockData crackedData = Material.CRACKED_DEEPSLATE_BRICKS.createBlockData();
        BlockData airData = Material.AIR.createBlockData();

        //Initial crack
        for (Block block : currentCrackedPlatform) {
            p.sendBlockChange(block.getLocation(), crackedData);
            p.playSound(block.getLocation(), Sound.BLOCK_SNIFFER_EGG_CRACK, 1, 1);
        }

        //Break
        brokenBlockTasks.get(p).add(Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            @Override
            public void run() {
                for (Block block : currentCrackedPlatform) {
                    p.sendBlockChange(block.getLocation(), airData);
                    p.playSound(block.getLocation(), Sound.ITEM_WOLF_ARMOR_CRACK, 1, 1);
                }
                if (breakingBlocks.get(p) != null) {
                    breakingBlocks.get(p).remove(currentCrackedPlatform);
                }
                if (brokenBlocks.get(p) != null) {
                    brokenBlocks.get(p).add(currentCrackedPlatform);
                }

            }
        }, 20));

        //Reform
        brokenBlockTasks.get(p).add(Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            @Override
            public void run() {
                for (Block block : currentCrackedPlatform) {
                    p.sendBlockChange(block.getLocation(), normalData);
                    p.playSound(block.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_PLACE, 1, 1);
                }
                if (brokenBlocks.get(p) != null) {
                    brokenBlocks.get(p).remove(currentCrackedPlatform);
                }
            }
        }, 120));
    }

    /**
     * Determines if a given block is already crumbling
     *
     * @param block                Block being checked
     * @param allBreakingPlatforms Platforms the block could reside in
     * @return True if the block is part of a breaking/broken platform, false otherwise
     */
    private boolean isAlreadyBreaking(Block block, HashSet<HashSet<Block>> allBreakingPlatforms, HashSet<HashSet<Block>> allBrokenPlatforms) {
        for (HashSet<Block> breakingPlatform : allBreakingPlatforms) {
            if (breakingPlatform.contains(block)) {
                return true;
            }
        }
        for (HashSet<Block> brokenPlatform : allBrokenPlatforms) {
            if (brokenPlatform.contains(block)) {
                return true;
            }
        }
        return false;
    }

    private void findAdjacentCrackedBlocks(HashSet<Block> set, Block block, BlockFace from) {
        if (!block.getType().equals(Material.VOID_AIR) || set.contains(block)) {
            return;
        }
        set.add(block);
        if (from != BlockFace.EAST) {
            findAdjacentCrackedBlocks(set, block.getRelative(BlockFace.EAST), BlockFace.WEST);
        }
        if (from != BlockFace.WEST) {
            findAdjacentCrackedBlocks(set, block.getRelative(BlockFace.WEST), BlockFace.EAST);
        }
        if (from != BlockFace.NORTH) {
            findAdjacentCrackedBlocks(set, block.getRelative(BlockFace.NORTH), BlockFace.SOUTH);
        }
        if (from != BlockFace.SOUTH) {
            findAdjacentCrackedBlocks(set, block.getRelative(BlockFace.SOUTH), BlockFace.NORTH);
        }
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {

        Player p = playerData.getPlayer();

        //Acid Rain (floor 5)
        if (Util.withinPrism(newLocation, rainCorner1, rainCorner2)) {
            p.setPlayerWeather(WeatherType.DOWNFALL);
            if (!isSheltered(newLocation) && rainTasks.get(p) == null) {
                int sched = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, new Runnable() {
                    @Override
                    public void run() {
                        if (p.getHealth() == 1) {
                            p.kill();
                        } else if (p.getHealth() > 0){
                            p.setHealth(Math.max(p.getHealth() - 1, 0));
                            p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_HURT, 1, 1);
                        }
                    }
                }, 0, 5);
                rainTasks.put(p, sched);
            }
            if (isSheltered(newLocation) && rainTasks.get(p) != null) {
                Bukkit.getScheduler().cancelTask(rainTasks.get(p));
                rainTasks.remove(p);

            }
        } else {
            p.resetPlayerWeather();
            if (rainTasks.get(p) != null) {
                Bukkit.getScheduler().cancelTask(rainTasks.get(p));
                rainTasks.remove(p);
            }
        }

        //Acid Floor
        if (acidFloors.get(p) != null && Util.withinPrism(newLocation.clone().add(0, -0.1, 0).getBlock().getLocation(), getOriginLocation().clone().add(0,-1,0), getOriginLocation().clone().add(22, acidFloors.get(p), 22))) {
            if (p.getHealth() != 0) {
                p.resetPlayerWeather();
                p.kill();
            }
        }
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.MYCELIUM, false,21);
    }

}

