/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w2;

import io.github.converttoradians.kit.ClientEvent;
import io.github.converttoradians.kit.Pushbox;
import io.github.converttoradians.kit.TagSupplier;
import io.github.converttoradians.sMT_Developer_Kit.*;
import io.github.converttoradians.sMT_Developer_Kit.Difficulty;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.block.data.Powerable;
import org.bukkit.block.data.type.BubbleColumn;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.vehicle.VehicleEntityCollisionEvent;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;

public class ToVIP extends Tower implements Listener {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    private final SMT_Developer_Kit plugin;

    private final String[] f1dialogues = {"A weed's roots have made it into this vivarium's water system,","clogging up the water system, cutting off water from the other plants","Save the vivarium fast by exterminating this plant!"};
    private final int[] f1dialogueDelays = {0,3,3};

    private final ArrayList<Location> f1leverLocations = new ArrayList<>();
    private final Location f1pipe = getOriginLocation().clone().add(-11, -16, -7);

    private final Location killPitc1 = getOriginLocation().clone().add(-13.8,1,-57.8);
    private final Location killPitc2 = getOriginLocation().clone().add(-9.2,1.1,-53.2);

    //fake three block
    private final Location threeBlockTPc1 = getOriginLocation().clone().add(-14, 10, -24);
    private final Location threeBlockTPc2 = getOriginLocation().clone().add(-10, 11, -21);
    private final Location threeBlockTPdest = getOriginLocation().clone().add(-11.5, 13, -20.5);

    private final Location f7net1c1 = getOriginLocation().clone().add(-24, 33, -77);
    private final Location f7net1c2 = getOriginLocation().clone().add(7, 34, -52);

    private final Location f7net2c1 = getOriginLocation().clone().add(-2, 38, -46);
    private final Location f7net2c2 = getOriginLocation().clone().add(12, 39, -31);

    private final TagSupplier f7plate1 = new TagSupplier(getOriginLocation().clone().add(-10, 45, -63), "f7plate1");
    private final TagSupplier f7plate2 = new TagSupplier(getOriginLocation().clone().add(7, 37, -52), "f7plate2");
    private final TagSupplier f7plate3 = new TagSupplier(getOriginLocation().clone().add(4, 47, -52), "f7plate3");

    private final TagSupplier[] f7plates = {f7plate1, f7plate2, f7plate3};

    private final Location f7waterColumnBottom = getOriginLocation().clone().add(-13, 32, -42);
    private final int waterColumnHeight = 21;

    //end of f7
    private final Location f7TPc1 = getOriginLocation().clone().add(-14, 52, -43);
    private final Location f7TPc2 = getOriginLocation().clone().add(-12, 54, -41);
    private final Location f7TPdest = getOriginLocation().clone().add(0, -6, -25);

    //f8 dialogue
    private final String[] f8dialogue = {
            "Turns out jumping in it's digestive system killed it...",
            "Make your way through the filtration system this root is connected to. It should lead you towards a way out."
    };
    private final int[] f8dialogueDelays = {0, 3};

    //end of f8
    private final Location f8TPc1 = getOriginLocation().clone().add(-26,-23,-39);
    private final Location f8TPc2 = getOriginLocation().clone().add(-22,-22,-35);

    //end of f9
    private final Location f9TPc1 = getOriginLocation().clone().add(-21,-6,-64);
    private final Location f9TPc2 = getOriginLocation().clone().add(-20,-4,-63);

    //end of f10
    private final Location f10TPc1 = getOriginLocation().clone().add(-14,-17,-50.5);
    private final Location f10TPc2 = getOriginLocation().clone().add(-11,-16,-49.5);
    private final Location f10TPdest = getOriginLocation().clone().add(-14,62,-42).setRotation(-90,0);

    //pushbox 1
    private final Location pushboxSpawner1 = getOriginLocation().clone().add(-22, 28, -17);
    private final Location pushboxSpawn1 = getOriginLocation().clone().add(-19, 28, -18);
    private final Location pushbox1destc1 = getOriginLocation().clone().add(-13, 27, -18);
    private final Location pushbox1destc2 = getOriginLocation().clone().add(-10, 29, -16);

    private final Location pushbox1progressSourcec1 = getOriginLocation().clone().add(-13, -16, 0);
    private final Location pushbox1progressSourcec2 = getOriginLocation().clone().add(-10, -11, 8);
    private final Location pushbox1progressDestc1 = getOriginLocation().clone().add(-7, 27, -15);
    private final Location pushbox1progressDestc2 = getOriginLocation().clone().add(-4, 32, -7);

    private final Pushbox pushbox1 = new Pushbox(pushboxSpawner1, pushboxSpawn1, pushbox1destc1, pushbox1destc2, new ClientEvent() {
        @Override
        public void run(Player player) {
            pushbox1progress(player);
            player.playSound(player.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1, 1);
        }
    });

    //minecart puzzle on f7
    private final Location pushboxSpawner2 = getOriginLocation().clone().add(0, 41, -50);
    private final Location pushboxSpawn2 = getOriginLocation().clone().add(-2.5, 41, -49);

    private final Pushbox pushbox2 = new Pushbox(pushboxSpawner2, pushboxSpawn2, null, null, null);

    private final Pushbox[] pushboxes = {pushbox1, pushbox2};

    private final HashMap<Player, ArrayList<Integer>> brokenBlockTasks = new HashMap<>();

    private final Location brokenBlocksSectionc1 = getOriginLocation().clone().add(-20, 42, -66);
    private final Location brokenBlocksSectionc2 = getOriginLocation().clone().add(-13, 44, -53);

    //pusher on floor 4
    private final Location pusher1 = getOriginLocation().clone().add(-15, 24, -22);
    private final Location pusher2 = getOriginLocation().clone().add(-15, 24, -23);

    //Origin is back right corner of the road (behind start)
    public ToVIP(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation, SMT_Developer_Kit plugin) {
        super("Tower of Vivarium In Peril", "ToVIP", Difficulty.DIFFICULT, portalCorner1, portalCorner2, portalFacing, originLocation);

        this.plugin = plugin;

        musicZones.add(new MusicZone(
                new Vector(-20, -22, -20),
                new Vector(-4, -3, -3),
                "James Primate - Garbage City Shuffle",
                "tovip:f1",
                196025
        ));
        musicZones.add(new MusicZone(
                new Vector(-28, 0, -67),
                new Vector(6, 11, 9),
                "BJ Burton - Home",
                "tovip:f2",
                112919
        ));
        musicZones.add(new MusicZone(
                new Vector(-28, 17, -67),
                new Vector(6, 29, 9),
                "Benjamin Martins - Pure Potentiality",
                "tovip:f4",
                235523
        ));
        musicZones.add(new MusicZone(
                new Vector(-26, 33, -58),
                new Vector(5, 56, -34),
                "James Primate - Albino",
                "tovip:f7",
                162063
        ));
        musicZones.add(new MusicZone(
                new Vector(-4, -7, -32),
                new Vector(2, -3, -24),
                "David Szymanski - Amid Bones",
                "tovip:f8",
                190068
        ));
        musicZones.add(new MusicZone(
                new Vector(-24, -17, -66),
                new Vector(-2, -5, -41),
                "James Primate - Swaying Fronds",
                "tovip:f9",
                100885
        ));
        //Levers on f1
        f1leverLocations.add(getOriginLocation().clone().add(-19, -9, -7));
        f1leverLocations.add(getOriginLocation().clone().add(-19, -9, -8));
        f1leverLocations.add(getOriginLocation().clone().add(-19, -9, -9));
        f1leverLocations.add(getOriginLocation().clone().add(-19, -9, -10));
        f1leverLocations.add(getOriginLocation().clone().add(-19, -10, -8));
        f1leverLocations.add(getOriginLocation().clone().add(-19, -10, -9));


        //Pusher on f4
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {
            @Override
            public void run() {
                activatePusher();
            }
        }, 0, 240);

        Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, new Runnable() {
            @Override
            public void run() {
                deactivatePusher();
            }
        }, 40, 240);


    }

    private void activatePusher() {
        getOriginLocation().getWorld().getBlockAt(pusher1).setType(Material.REDSTONE_BLOCK);
        getOriginLocation().getWorld().getBlockAt(pusher2).setType(Material.REDSTONE_BLOCK);
    }

    private void deactivatePusher() {
        getOriginLocation().getWorld().getBlockAt(pusher1).setType(Material.AIR);
        getOriginLocation().getWorld().getBlockAt(pusher2).setType(Material.AIR);
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation().clone().add(new Vector(-14, -15, -15));
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(-12, 62, -42);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        TerracottaHandler.handleMagentaTerracotta(playerData.getPlayer(), newLocation, this.getOriginLocation().getWorld());
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        Player p = playerData.getPlayer();

        //end of f1
        if (Util.withinPrism(newLocation, f1pipe.clone().add(0, -1, 0), f1pipe.clone().add(1, 1, 1))) {
            Util.teleportPreserveLook(getOriginLocation().clone().add(0, 1, 0), p);
            p.setVelocity(new Vector(-.3, 1.3, -.3));
            p.playSound(p.getLocation(), Sound.ENTITY_BREEZE_WIND_BURST, 1.0F, 1.0F);
        }

        //Breaking platforms
        Block blockBelow = newLocation.getWorld().getBlockAt(newLocation.clone().add(0, -.1, 0));
        if (blockBelow.getType().equals(Material.VOID_AIR)) {
            breakPlatform(blockBelow, p);
        }

        //kill pit
        if(Util.withinPrism(newLocation, killPitc1, killPitc2)) {
            p.kill();
        }

        //fake three block jump
        if (Util.withinPrism(newLocation, threeBlockTPc1, threeBlockTPc2)) {
            Util.teleportPreserveLook(threeBlockTPdest, p);
            p.playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_PLAYER_TELEPORT, 1, 1);
        }
        //end of floor 7 water column
        if (Util.withinPrism(newLocation, f7TPc1, f7TPc2)) {
            Util.teleportPreserveLook(f7TPdest, p);
            p.playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_PLAYER_TELEPORT, 1, 1);
        }
        //floor 7 challenge nets
        if (Util.withinPrism(newLocation, f7net1c1, f7net1c2) || Util.withinPrism(newLocation, f7net2c1, f7net2c2)) {
            Util.teleportPreserveLook(f7waterColumnBottom.clone().add(0, 1, 0), p);
            p.playSound(playerData.getPlayer().getLocation(), Sound.ENTITY_PLAYER_TELEPORT, 1, 1);
        }
        //f8 teleport
        if(Util.withinPrism(newLocation, f8TPc1, f8TPc2)) {
            p.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 400, 5, false, false));
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), String.format("execute as %s at @s run teleport ~25 ~15 ~4", p.getName()));
            Util.sendDialogues(p, plugin, f8dialogue, f8dialogueDelays);
        }
        //f9 teleport
        if(Util.withinPrism(newLocation, f9TPc1, f9TPc2)) {
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), String.format("execute as %s at @s run teleport ~12 ~-1 ~30", p.getName()));
        }
        //f10 teleport
        if(Util.withinPrism(newLocation, f10TPc1, f10TPc2)) {
            p.teleport(f10TPdest);
        }
    }

    /**
     * Breaks a platform if it is not already broken
     *
     * @param blockBelow part of the platform to break
     * @param p          Player the platform is breaking for
     */
    private void breakPlatform(Block blockBelow, Player p) {

        BlockData normalData = Material.WARPED_HYPHAE.createBlockData();
        BlockData crackedData = Material.LIGHT_BLUE_STAINED_GLASS.createBlockData();
        BlockData airData = Material.AIR.createBlockData();

        //Initial crack
        p.sendBlockChange(blockBelow.getLocation(), crackedData);
        p.playSound(blockBelow.getLocation(), Sound.BLOCK_SNIFFER_EGG_CRACK, 1, 1);

        //Break
        brokenBlockTasks.get(p).add(Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            @Override
            public void run() {
                p.sendBlockChange(blockBelow.getLocation(), airData);
                p.playSound(blockBelow.getLocation(), Sound.ITEM_WOLF_ARMOR_CRACK, 1, 1);

            }
        }, 20));

        //Reform
        brokenBlockTasks.get(p).add(Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            @Override
            public void run() {
                p.sendBlockChange(blockBelow.getLocation(), normalData);
                p.playSound(blockBelow.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_PLACE, 1, 1);

            }
        }, 120));
    }

    @Override
    public void setUp(PlayerData playerData) {
        Player p = playerData.getPlayer();

        brokenBlockTasks.put(p, new ArrayList<>());
        p.sendBlockChange(f1pipe, Material.WAXED_COPPER_GRATE.createBlockData());


        Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, new Runnable() {
            @Override
            public void run() {
                setUpBreakingBlocks(p);
                BlockData leverData = Material.LEVER.createBlockData();
                ((Directional) leverData).setFacing(BlockFace.EAST);
                Util.sendDialogues(p, plugin, f1dialogues, f1dialogueDelays);
            }
        }, 20);

        super.setUp(playerData);
    }

    @Override
    public void tearDown(PlayerData playerData) {
        Player p = playerData.getPlayer();

        Util.resetRegionForPlayer(p, pushbox1progressDestc1, pushbox1progressDestc2);
        Util.resetRegionForPlayer(p, brokenBlocksSectionc1, brokenBlocksSectionc2);
        Util.resetRegionForPlayer(p, f7waterColumnBottom, f7waterColumnBottom.clone().add(0, waterColumnHeight, 0));
        Util.resetRegionForPlayer(p, f1leverLocations.get(0), f1leverLocations.get(3));
        Util.resetRegionForPlayer(p, f1leverLocations.get(4), f1leverLocations.get(5));
        Util.resetRegionForPlayer(p, f1pipe, f1pipe);

        for (int i = 0; i < brokenBlockTasks.get(p).size(); i++) {
            Bukkit.getScheduler().cancelTask(brokenBlockTasks.get(p).get(i));
        }
        brokenBlockTasks.remove(p);
        p.removePotionEffect(PotionEffectType.FIRE_RESISTANCE);

        for(Pushbox pushbox : pushboxes) {
            if(pushbox.getPlayerToMinecartMap().containsKey(p)) {
                pushbox.clearPlayer(p);
            }
        }
    }

    @Override
    public void handlePressurePlatePresses(PlayerInteractEvent event, PlayerData playerData) {
        assert event.getClickedBlock() != null;
        for (Pushbox pushbox : pushboxes) {
            if (event.getClickedBlock().getLocation().equals(pushbox.getPressurePlate())) {
                pushbox.spawnMinecart(playerData.getPlayer());
                System.out.println("Spawned minecart assigned to player " + playerData.getPlayer().getName());
            }
        }
        for (TagSupplier f7plate : f7plates) {
            if (event.getClickedBlock().getLocation().equals(f7plate.getLocation())) {
                playerData.getAdditionalFlags().add(f7plate.getTag());
                checkF7completion(playerData);
            }
        }

    }

    @Override
    public void handleLeverToggles(PlayerInteractEvent event, PlayerData playerData) {
        assert event.getClickedBlock() != null;
        event.setCancelled(true);
        BlockData leverData = Material.LEVER.createBlockData();
        ((Directional) leverData).setFacing(BlockFace.EAST);
        ((Powerable) leverData).setPowered(true);
        playerData.getPlayer().sendBlockChange(event.getClickedBlock().getLocation(), leverData);
        if (event.getClickedBlock().getLocation().equals(f1leverLocations.getLast())) {
            Util.resetRegionForPlayer(playerData.getPlayer(), f1pipe, f1pipe);
            playerData.getPlayer().sendMessage("Climb into the pipe labeled F2");
        }
    }

    private void checkF7completion(PlayerData playerData) {
        for (TagSupplier f7plate : f7plates) {
            if (!playerData.getAdditionalFlags().contains(f7plate.getTag())) {
                return;
            }
            BlockData waterData = Material.BUBBLE_COLUMN.createBlockData();
            ((BubbleColumn)waterData).setDrag(false);
            for (int y = 0; y <= waterColumnHeight; y++) {
                playerData.getPlayer().sendBlockChange(f7waterColumnBottom.clone().add(0, y, 0), waterData);
            }
        }
    }

    private void setUpBreakingBlocks(Player p) {
        BlockData crackedData = Material.WARPED_HYPHAE.createBlockData();
        for (int x = brokenBlocksSectionc1.getBlockX(); x <= brokenBlocksSectionc2.getBlockX(); x++) {
            for (int y = brokenBlocksSectionc1.getBlockY(); y <= brokenBlocksSectionc2.getBlockY(); y++) {
                for (int z = brokenBlocksSectionc1.getBlockZ(); z <= brokenBlocksSectionc2.getBlockZ(); z++) {
                    Location loc = new Location(getOriginLocation().getWorld(), x, y, z);
                    if (loc.getBlock().getType() == Material.VOID_AIR) {
                        p.sendBlockChange(loc, crackedData);
                    }
                }
            }
        }
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.VINE, false, 3);
    }

    private void pushbox1progress(Player player) {
        for (int x = pushbox1progressSourcec1.getBlockX(); x <= pushbox1progressSourcec2.getBlockX(); x++) {
            int newX = pushbox1progressDestc1.getBlockX() + x - pushbox1progressSourcec1.getBlockX();
            for (int y = pushbox1progressSourcec1.getBlockY(); y <= pushbox1progressSourcec2.getBlockY(); y++) {
                int newY = pushbox1progressDestc1.getBlockY() + y - pushbox1progressSourcec1.getBlockY();
                for (int z = pushbox1progressSourcec1.getBlockZ(); z <= pushbox1progressSourcec2.getBlockZ(); z++) {
                    int newZ = pushbox1progressDestc1.getBlockZ() + z - pushbox1progressSourcec1.getBlockZ();
                    World world = getOriginLocation().getWorld();
                    player.sendBlockChange(new Location(world, newX, newY, newZ), world.getBlockData(x, y, z));
                }
            }
        }
    }

    @Override
    public void handleVehicleCollisions(VehicleEntityCollisionEvent event) {
        if (!(event.getVehicle() instanceof Minecart minecart)) {
            return;
        }
        for (Pushbox pushbox : pushboxes) {
            //Checks if the minecart colliding with something is one of ToVIP's registered minecarts
            if (!pushbox.getMinecartToPlayerMap().containsKey(minecart)) {
                return;
            }
            //Pushboxes should not collide with other pushboxes
            if (event.getEntity() instanceof Minecart) {
                event.setCancelled(true);
            }
            //Pushboxes should only collide with their registered player
            if (event.getEntity() instanceof Player player) {
                PlayerData playerData = SMT_Developer_Kit.getPlayerDataFromPlayer(player);
                if (!pushbox.getMinecartToPlayerMap().get(minecart).equals(playerData.getPlayer())) {
                    event.setCancelled(true);
                }
            }
        }
    }

    @Override
    public void handleVehicleMoves(VehicleMoveEvent event) {
        if (!(event.getVehicle() instanceof Minecart minecart)) {
            return;
        }
        if (!pushbox1.getMinecartToPlayerMap().containsKey(minecart)) {
            return;
        }
        System.out.println(minecart + " is moving");
        pushbox1.checkClear(minecart);
    }


}
