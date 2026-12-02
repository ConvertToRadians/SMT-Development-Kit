/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.MultipleFacing;
import org.bukkit.block.data.Rotatable;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class W1TR extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

private final Location portalFaceCorner1 = new Location(getOriginLocation().getWorld(), 225, 78, 150);
private final Location portalFaceCorner2 = new Location(getOriginLocation().getWorld(), 225,80,151);

    public W1TR(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation, SMT_Developer_Kit plugin) {
        super("World 1 Tower Rush", "W1TR", Difficulty.EXTREME, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-2, -1, -5),
                new Vector(22, 5, 5),
                "VectorManDingo - Zenith (NO WHISTLE)",
                "w1tr:lasthall",
                18500
        ));

        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, new Runnable() {
            @Override
            public void run() {
                cyclePortal();
                cycleWinpad();
            }
        }, 0, 2);
    }

    private void cyclePortal() {
        for(int x = portalFaceCorner1.getBlockX(); x <= portalFaceCorner2.getBlockX(); x++){
            for(int y = portalFaceCorner1.getBlockY(); y <= portalFaceCorner2.getBlockY(); y++){
                for(int z = portalFaceCorner1.getBlockZ(); z <= portalFaceCorner2.getBlockZ(); z++){
                    Block portalBlock = getOriginLocation().getWorld().getBlockAt(x, y, z);

                    switch(portalBlock.getType()){
                        case GREEN_STAINED_GLASS_PANE -> portalBlock.setType(Material.WHITE_STAINED_GLASS_PANE);
                        case YELLOW_STAINED_GLASS_PANE -> portalBlock.setType(Material.GREEN_STAINED_GLASS_PANE);
                        case ORANGE_STAINED_GLASS_PANE -> portalBlock.setType(Material.YELLOW_STAINED_GLASS_PANE);
                        case RED_STAINED_GLASS_PANE -> portalBlock.setType(Material.ORANGE_STAINED_GLASS_PANE);
                        case BROWN_STAINED_GLASS_PANE -> portalBlock.setType(Material.RED_STAINED_GLASS_PANE);
                        case GRAY_STAINED_GLASS_PANE -> portalBlock.setType(Material.BROWN_STAINED_GLASS_PANE);
                        case MAGENTA_STAINED_GLASS_PANE -> portalBlock.setType(Material.GRAY_STAINED_GLASS_PANE);
                        case BLUE_STAINED_GLASS_PANE -> portalBlock.setType(Material.MAGENTA_STAINED_GLASS_PANE);
                        case CYAN_STAINED_GLASS_PANE -> portalBlock.setType(Material.BLUE_STAINED_GLASS_PANE);
                        case LIGHT_BLUE_STAINED_GLASS_PANE -> portalBlock.setType(Material.CYAN_STAINED_GLASS_PANE);
                        default -> portalBlock.setType(Material.LIGHT_BLUE_STAINED_GLASS_PANE); //WHITE STAINED_GLASS_PANE
                    }

                    MultipleFacing multipleFacing = ((MultipleFacing)portalBlock.getBlockData());
                    multipleFacing.setFace(BlockFace.NORTH, true);
                    multipleFacing.setFace(BlockFace.SOUTH, true);
                    portalBlock.setBlockData(multipleFacing);
                    portalBlock.getState().update();
                }
            }
        }
    }

    private void cycleWinpad() {
        Block winpad = getWinpadPosition().getBlock();

        switch(winpad.getType()) {
            case GREEN_BANNER -> winpad.setType(Material.WHITE_BANNER);
            case YELLOW_BANNER -> winpad.setType(Material.GREEN_BANNER);
            case ORANGE_BANNER -> winpad.setType(Material.YELLOW_BANNER);
            case RED_BANNER -> winpad.setType(Material.ORANGE_BANNER);
            case BROWN_BANNER -> winpad.setType(Material.RED_BANNER);
            case GRAY_BANNER -> winpad.setType(Material.BROWN_BANNER);
            case MAGENTA_BANNER -> winpad.setType(Material.GRAY_BANNER);
            case BLUE_BANNER -> winpad.setType(Material.MAGENTA_BANNER);
            case CYAN_BANNER -> winpad.setType(Material.BLUE_BANNER);
            case LIGHT_BLUE_BANNER -> winpad.setType(Material.CYAN_BANNER);
            default -> winpad.setType(Material.LIGHT_BLUE_BANNER); //WHITE BANNER
        }

        Rotatable facing = ((Rotatable)winpad.getBlockData());
        facing.setRotation(BlockFace.WEST);
        winpad.setBlockData(facing);
        winpad.getState().update();
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation();
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(18, -1, 0);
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
        //Nothing of note
        return;
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.STONE_BRICKS, true,25);
    }
}
