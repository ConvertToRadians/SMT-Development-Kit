/*
 * Created by Sine on 2026.7.26
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.block.data.Directional;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.Objects;

public class TerracottaHandler {

    //Instakill
    public static void handleBlackTerracotta(Player p, Location loc, World world) {

        if (
                world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1.8, 0)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(-.5, 0, 0)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(.5, 0, 0)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 0, -.5)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 0, .5)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(-.5, 1, 0)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(.5, 1, 0)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1, -.5)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1, .5)).getType().equals(Material.BLACK_GLAZED_TERRACOTTA)
        ) {
            p.damage(100);
        }
    }

    //Damage
    public static void handleRedTerracotta(Player p, Location loc, World world) {

        if (
                world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1.8, 0)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(-.5, 0, 0)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(.5, 0, 0)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 0, -.5)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 0, .5)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(-.5, 1, 0)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(.5, 1, 0)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1, -.5)).getType().equals(Material.RED_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1, .5)).getType().equals(Material.RED_GLAZED_TERRACOTTA)
        ) {
            p.damage(2);
        }
    }

    //Conveyor
    public static void handleMagentaTerracotta(Player player, Location loc, World world) {
        /**
         double yBelow = loc.getY() - 0.01;

         Block feetBlock = world.getBlockAt(loc.getBlockX(), (int) Math.floor(yBelow), loc.getBlockZ());

         if (feetBlock.getType() != Material.MAGENTA_GLAZED_TERRACOTTA) {
         feetBlock = getAdjacentTerracottaBlock(world, loc, yBelow);
         if (feetBlock == null) return;
         }

         if (!(feetBlock.getBlockData() instanceof Directional directional)) {
         return;
         }

         BlockFace facing = directional.getFacing();
         Vector pushDir = facing.getDirection();

         final double TARGET_SPEED = -0.6;
         final double GRIP = 0.25;

         Vector currentVel = player.getVelocity();

         double currentHorizontalSpeed = (currentVel.getX() * pushDir.getX()) + (currentVel.getZ() * pushDir.getZ());
         double speedDelta = (TARGET_SPEED - currentHorizontalSpeed) * GRIP;

         currentVel.add(pushDir.multiply(speedDelta));
         player.setVelocity(currentVel);
         */

        /**
         * Right
         * This is the original conveyor
         * we'll leave this in for a while
         */

        double conveyorSpeed = -0.15;

        double[] xOffsets = {0, 0.3, -0.3, 0, 0};
        double[] zOffsets = {0, 0, 0, 0.3, -0.3};

        boolean shouldGoWest = false;
        boolean shouldGoEast = false;
        boolean shouldGoNorth = false;
        boolean shouldGoSouth = false;

        for (int i = 0; i < xOffsets.length; i++) {
            Block b = world.getBlockAt(
                    (int) Math.floor(loc.getX() + xOffsets[i]),
                    (int) Math.floor(loc.getY() - .01),
                    (int) Math.floor(loc.getZ() + zOffsets[i])
            );
            if (b.getType() == Material.MAGENTA_GLAZED_TERRACOTTA) {
                switch (((Directional) b.getBlockData()).getFacing()) {
                    case NORTH:
                        shouldGoNorth = true;
                        break;
                    case EAST:
                        shouldGoEast = true;
                        break;
                    case SOUTH:
                        shouldGoSouth = true;
                        break;
                    case WEST:
                        shouldGoWest = true;
                        break;
                    default:
                        break;
                }
            }
        }

        Vector delta = new Vector(0,0,0);

        if(shouldGoNorth) {
            delta.add(BlockFace.NORTH.getDirection());
        }
        if(shouldGoEast) {
            delta.add(BlockFace.EAST.getDirection());
        }
        if(shouldGoWest) {
            delta.add(BlockFace.WEST.getDirection());
        }
        if(shouldGoSouth) {
            delta.add(BlockFace.SOUTH.getDirection());
        }

        if(delta.equals(new Vector(0,0,0))) {
            return;
        }

        delta.multiply(conveyorSpeed);

        Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), String.format("execute in %s as %s at %s run tp ~%.2f ~%.2f ~%.2f",
                world.getName().toLowerCase(),
                player.getName(),
                player.getName(),
                delta.getX(),
                delta.getY(),
                delta.getZ())
        );

    }

    /**
     * Utility method to safely check player boundary edges without allocating Location objects.
     */
    private static Block getAdjacentTerracottaBlock(World world, Location loc, double y) {
        int blockY = (int) Math.floor(y);
        double x = loc.getX();
        double z = loc.getZ();

        double[] xOffsets = {0.3, -0.3, 0, 0};
        double[] zOffsets = {0, 0, 0.3, -0.3};

        for (int i = 0; i < 4; i++) {
            Block b = world.getBlockAt(
                    (int) Math.floor(x + xOffsets[i]),
                    blockY,
                    (int) Math.floor(z + zOffsets[i])
            );
            if (b.getType() == Material.MAGENTA_GLAZED_TERRACOTTA) {
                return b;
            }
        }
        return null;
    }

    //Slow falling
    public static void handleBlueTerracotta(Player p, Location loc, World world) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.BLUE_GLAZED_TERRACOTTA)) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 100, 1));
        }
    }

    //Speed
    public static void handleYellowTerracotta(Player p, Location loc, World world) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.YELLOW_GLAZED_TERRACOTTA)) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2));
        }
    }

    //Jump
    public static void handleLimeTerracotta(Player p, Location loc, World world) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.LIME_GLAZED_TERRACOTTA)) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 100, 2));
        }
    }

    //Bounce pad
    public static void handlePinkTerracotta(Player p, Location loc, World world, PlayerData playerData) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.PINK_GLAZED_TERRACOTTA)) {
            if (System.currentTimeMillis() - playerData.getBounceTimestamp() > 1000) {
                p.setVelocity(p.getVelocity().clone().add(new Vector(0, 1.2, 0)));
                playerData.setBounceTimestamp();
            }
        }
    }

    //Levitate
    public static void handleOrangeTerracotta(Player p, Location loc, World world) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.ORANGE_GLAZED_TERRACOTTA)) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, 100, 0));
        }
    }

    //Cancel levitation
    public static void handleLightGrayTerracotta(Player p, Location loc, World world) {
        if (
                world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1.8, 0)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(-.5, 0, 0)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(.5, 0, 0)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 0, -.5)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 0, .5)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(-.5, 1, 0)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(.5, 1, 0)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1, -.5)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA) ||
                        world.getBlockAt(loc.clone().add(0, 1, .5)).getType().equals(Material.LIGHT_GRAY_GLAZED_TERRACOTTA)
        ) {
            p.removePotionEffect(PotionEffectType.LEVITATION);
        }
    }

    //clear effects
    public static void handleBrownTerracotta(Player p, Location loc, World world) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.BROWN_GLAZED_TERRACOTTA)) {
            clear(p);
        }
    }

    public static void clear(Player p) {
        p.removePotionEffect(PotionEffectType.SLOW_FALLING);
        p.removePotionEffect(PotionEffectType.SPEED);
        p.removePotionEffect(PotionEffectType.JUMP_BOOST);
        p.removePotionEffect(PotionEffectType.LEVITATION);
        p.removePotionEffect(PotionEffectType.BLINDNESS);
        Objects.requireNonNull(p.getAttribute(Attribute.JUMP_STRENGTH)).setBaseValue(Attribute.JUMP_STRENGTH.getDefaultValue());
    }

    //blindness (infinite)
    public static void handlePurpleTerracotta(Player p, Location loc, World world, PlayerData playerData) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.PURPLE_GLAZED_TERRACOTTA)) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, PotionEffect.INFINITE_DURATION, 5, false, false));
            playerData.setyLevelForNoBlindness(p.getY());
        }
    }

    //No jump (infinite)
    public static void handleGrayTerracotta(Player p, Location loc, World world, PlayerData playerData) {
        if (world.getBlockAt(loc.clone().add(0, -.01, 0)).getType().equals(Material.GRAY_GLAZED_TERRACOTTA)) {
            Objects.requireNonNull(p.getAttribute(Attribute.JUMP_STRENGTH)).setBaseValue(0);
            playerData.setyLevelForNoJumpLoss(p.getY());
        }
    }

    //Checks if sight or jump should be restored (player has fallen below the point where they got it)
    public static void checkYLevels(Player p, PlayerData playerData) {
        if (p.getY() < playerData.getyLevelForNoBlindness()) {
            p.removePotionEffect(PotionEffectType.BLINDNESS);
        }
        if (p.getY() < playerData.getyLevelForNoJumpLoss()) {
            Objects.requireNonNull(p.getAttribute(Attribute.JUMP_STRENGTH)).setBaseValue(Attribute.JUMP_STRENGTH.getDefaultValue());
        }
    }

    //runs everything
    public static void handleAllBlocks(PlayerData playerData) {
        Player p = playerData.getPlayer();
        Location loc = p.getLocation();
        World world = p.getWorld();

        handleMagentaTerracotta(p, loc, world);
        handleRedTerracotta(p, loc, world);
        handleBlackTerracotta(p, loc, world);
        handleBlueTerracotta(p, loc, world);
        handleYellowTerracotta(p, loc, world);
        handleLimeTerracotta(p, loc, world);
        handleOrangeTerracotta(p, loc, world);
        handleLightGrayTerracotta(p, loc, world);
        handleBrownTerracotta(p, loc, world);
        handlePinkTerracotta(p, loc, world, playerData);
        handlePurpleTerracotta(p, loc, world, playerData);
        handleGrayTerracotta(p, loc, world, playerData);
        checkYLevels(p, playerData);
    }

}
