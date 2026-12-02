/*
 * Created by Sine on 2026.11.13
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.kit;

import io.github.converttoradians.sMT_Developer_Kit.Util;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Player;
import org.bukkit.map.MinecraftFont;

import java.util.HashMap;

public class Pushbox {

    private final HashMap<Player, Minecart> playerToMinecartMap = new HashMap<>();
    private final HashMap<Minecart, Player> minecartToPlayerMap = new HashMap<>();
    private final Location pressurePlate;
    private final Location boxSpawn;
    private final Location destCorner1;
    private final Location destCorner2;
    private final ClientEvent clearEvent;
    private final World world;

    public Pushbox(Location pressurePlate, Location boxSpawn, Location destCorner1, Location destCorner2, ClientEvent clearEvent) {
        this.pressurePlate = pressurePlate;
        this.boxSpawn = boxSpawn;
        this.destCorner1 = destCorner1;
        this.destCorner2 = destCorner2;
        this.clearEvent = clearEvent;
        this.world = pressurePlate.getWorld();
    }

    public HashMap<Minecart, Player> getMinecartToPlayerMap() {
        return minecartToPlayerMap;
    }

    public HashMap<Player, Minecart> getPlayerToMinecartMap() {
        return playerToMinecartMap;
    }

    public Location getPressurePlate() {
        return pressurePlate;
    }

    public void spawnMinecart(Player player) {
        if(playerToMinecartMap.containsKey(player)) {
            playerToMinecartMap.get(player).remove();
            minecartToPlayerMap.remove(playerToMinecartMap.remove(player));
        }
        Minecart minecart = (Minecart)world.spawnEntity(boxSpawn, EntityType.MINECART);
        playerToMinecartMap.put(player, minecart);
        minecartToPlayerMap.put(minecart, player);
    }

    public void checkClear(Minecart minecart) {
        if (!minecartToPlayerMap.containsKey(minecart)) {
            return;
        }
        System.out.println("Checking if " + minecart.getLocation() + " is within " + destCorner1 + " and " + destCorner2);
        if(Util.withinPrism(minecart.getLocation(),destCorner1,destCorner2)) {
            clearEvent.run(minecartToPlayerMap.get(minecart));
            playerToMinecartMap.remove(minecartToPlayerMap.remove(minecart));
            minecart.remove();
        }
    }

    public void clearPlayer(Player player) {
        minecartToPlayerMap.remove(playerToMinecartMap.remove(player));
    }
}
