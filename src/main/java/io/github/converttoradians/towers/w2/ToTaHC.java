/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w2;

import io.github.converttoradians.sMT_Developer_Kit.*;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Nameable;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;

public class ToTaHC extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();
    private final HashMap<PlayerData, Integer> floorTrackers = new HashMap<>();
    private final ArrayList<FloorChange> floorChanges = new ArrayList<>();
    private final ArrayList<BreezeChargeSpawner> breezeChargeSpawners = new ArrayList<>();

    //Origin is front right corner (facing tower)
    public ToTaHC(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Tower of Trips and Humbling Cliffs", "ToTaHC", Difficulty.INTENSE, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(0, 0, 0),
                new Vector(19, 15, 19),
                "Toby Fox - A DARK ZONE",
                "totahc:f1",
                138015
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 19, 0),
                new Vector(19, 34, 19),
                "Simon Chylinski - Abandon Ship",
                "totahc:f2",
                105210
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 38, 0),
                new Vector(19, 53, 19),
                "CrusherP - ECHO",
                "totahc:f3",
                229544
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 57, 0),
                new Vector(19, 72, 19),
                "Madame McHummus - Shinto",
                "totahc:f4",
                198433
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 76, 0),
                new Vector(19, 92, 19),
                "Scott Lloyd Shelly - Windy Day",
                "totahc:f5",
                80255
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 95, 0),
                new Vector(19, 111, 19),
                "Toby Fox - Spear of Justice",
                "totahc:f6",
                115053
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 114, 0),
                new Vector(19, 130, 19),
                "Christopher Larkin - Red Maiden",
                "totahc:f7",
                107553
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 133, 0),
                new Vector(19, 148, 19),
                "Christopher Larkin - Dung Defender",
                "totahc:f8",
                127222
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 152, 0),
                new Vector(19, 168, 19),
                "The Living Tombstone - It Doesn't Matter",
                "totahc:f9",
                224919
        ));
        musicZones.add(new MusicZone(
                new Vector(0, 171, 0),
                new Vector(19, 224, 19),
                "Pokemon Legends ZA - Rogue Mega Rayquaza Battle",
                "totahc:f10",
                300126
        ));

        for (int i = 0; i < musicZones.size(); i++) {
            floorChanges.add(new FloorChange(
                    getOriginLocation().clone().add(musicZones.get(i).getCorner1()),
                    getOriginLocation().clone().add(musicZones.get(i).getCorner2()),
                    i + 1));
        }

        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(3, 78, 1)),
                getOriginLocation().clone().add(new Vector(3.17, 78.78, 1.5)),
                "Punch Me!"
        ));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(5, 80, 1)),
                getOriginLocation().clone().add(new Vector(8.55, 81, 1.39)),
                "Punch Me!"
        ));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(9, 82, 2)),
                getOriginLocation().clone().add(new Vector(9.5, 82.3, 2.5)),
                "Punch Me!"
        ));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(1, 82, 11)),
                getOriginLocation().clone().add(new Vector(1.5, 82, 11.69)),
                "Punch Me!"
        ));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(2, 87, 18)),
                getOriginLocation().clone().add(new Vector(2.5, 87, 18.5)),
                "Punch Me!"
        ));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(17, 86, 13)),
                getOriginLocation().clone().add(new Vector(17.5, 86, 13.61)),
                "Punch Me!"
        ));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(17, 87, 6)),
                getOriginLocation().clone().add(new Vector(17.5, 87, 6.5)),
                "SPEED!"));
        breezeChargeSpawners.add(new BreezeChargeSpawner(
                getOriginLocation().clone().add(new Vector(18, 93, 5)),
                getOriginLocation().clone().add(new Vector(18.5, 93, 5.69)),
                "YIPPEE!!"));
    }

    private static class FloorChange {
        Location c1;
        Location c2;
        int floorNum;

        public FloorChange(Location c1, Location c2, int floorNum) {
            this.c1 = c1;
            this.c2 = c2;
            this.floorNum = floorNum;
        }
    }

    private static class BreezeChargeSpawner {
        Location pressurePlate;
        Location breezeSpawn;
        String name;
        Entity charge;

        public BreezeChargeSpawner(Location pressurePlate, Location breezeSpawn, String name) {
            this.pressurePlate = pressurePlate;
            this.breezeSpawn = breezeSpawn;
            this.name = name;
            this.charge = null;
        }
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().add(10, 0, 7);
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(27, 222, 6);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        //Handles inventory/effects between floors
        for (FloorChange floorChange : floorChanges) {
            if (Util.withinPrism(newLocation, floorChange.c1, floorChange.c2)) {
                if (floorTrackers.containsKey(playerData) && floorTrackers.get(playerData) != floorChange.floorNum) {
                    floorTrackers.remove(playerData);
                    floorTrackers.put(playerData, floorChange.floorNum);
                    switch (floorChange.floorNum) {
                        case 1:
                            playerData.getPlayer().getInventory().remove(Material.TRIDENT);
                            break;
                        case 2:
                            playerData.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, PotionEffect.INFINITE_DURATION, 5, false, false));
                            playerData.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, PotionEffect.INFINITE_DURATION, 5, false, false));
                            ItemStack trident = new ItemStack(Material.TRIDENT);
                            trident.addEnchantment(Enchantment.RIPTIDE, 3);
                            ItemMeta tridentMeta = trident.getItemMeta();
                            tridentMeta.setUnbreakable(true);
                            trident.setItemMeta(tridentMeta);
                            playerData.getPlayer().give(trident);
                            break;
                        case 3:
                            playerData.getPlayer().removePotionEffect(PotionEffectType.WATER_BREATHING);
                            playerData.getPlayer().removePotionEffect(PotionEffectType.DARKNESS);
                            playerData.getPlayer().getInventory().remove(Material.TRIDENT);
                            break;
                        case 5, 7:
                            playerData.getPlayer().getInventory().remove(Material.DIAMOND_SPEAR);
                            break;
                        case 6:
                            ItemStack spear = new ItemStack(Material.DIAMOND_SPEAR);
                            spear.addEnchantment(Enchantment.LUNGE, 2);
                            ItemMeta spearMeta = spear.getItemMeta();
                            spearMeta.setUnbreakable(true);
                            spear.setItemMeta(spearMeta);
                            playerData.getPlayer().give(spear);
                            break;
                        case 9:
                            playerData.getPlayer().getInventory().remove(Material.ELYTRA);
                            playerData.getPlayer().getInventory().setChestplate(new ItemStack(Material.AIR));
                            break;
                        case 10:
                            ItemStack elytra = new ItemStack(Material.ELYTRA);
                            ItemMeta elytraMeta = elytra.getItemMeta();
                            elytraMeta.setUnbreakable(true);
                            elytra.setItemMeta(elytraMeta);
                            playerData.getPlayer().give(elytra);
                            break;
                        default:
                            break;
                    }
                }
            }
        }
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {

    }

    @Override
    public void handleButtonPresses(PlayerInteractEvent event, PlayerData playerData) {

    }

    @Override
    public void handlePressurePlatePresses(PlayerInteractEvent event, PlayerData playerData) {
        assert event.getClickedBlock() != null;
        for(BreezeChargeSpawner breezeChargeSpawner : breezeChargeSpawners) {
            if(breezeChargeSpawner.pressurePlate.equals(event.getClickedBlock().getLocation())) {
                if(breezeChargeSpawner.charge != null) {
                    breezeChargeSpawner.charge.remove();
                }
                breezeChargeSpawner.charge = getOriginLocation().getWorld().spawnEntity(breezeChargeSpawner.breezeSpawn, EntityType.BREEZE_WIND_CHARGE);
                ((Nameable)breezeChargeSpawner.charge).customName(Component.text(breezeChargeSpawner.name));
                breezeChargeSpawner.charge.setVelocity(new Vector(0,0,0));
            }
        }
    }


    @Override
    public void tearDown(PlayerData playerData) {
        playerData.getPlayer().removePotionEffect(PotionEffectType.WATER_BREATHING);
        playerData.getPlayer().removePotionEffect(PotionEffectType.DARKNESS);
        playerData.getPlayer().getInventory().remove(Material.TRIDENT);
        playerData.getPlayer().getInventory().remove(Material.DIAMOND_SPEAR);
        playerData.getPlayer().getInventory().remove(Material.ELYTRA);
        playerData.getPlayer().getInventory().setChestplate(new ItemStack(Material.AIR));
        floorTrackers.remove(playerData);
    }

    @Override
    public void setUp(PlayerData playerData) {
        playerData.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, PotionEffect.INFINITE_DURATION, 5, false, false));
        floorTrackers.put(playerData, 1);
        super.setUp(playerData);
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.SCULK,false,23);
    }
}
