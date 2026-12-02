/*
 * Created by Sine on 2026.6.23
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static aQute.bnd.annotation.headers.Category.discovery;
import static aQute.bnd.annotation.headers.Category.json;

/**
 * random things that are helpful
 */
public class Util {

    /**
     * Converts difficulty to a hex color for stopwatch/win message purposes
     *
     * @param difficulty Difficulty to parse
     * @return Color of the difficulty
     */
    public static int getHexFromDifficulty(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> 0x32A852; //green
            case MEDIUM -> 0xF0F046; //yellow
            case HARD -> 0xF2951B; //orange
            case DIFFICULT -> 0xFF0000; //red
            case CHALLENGING -> 0x7D0000; //crimson
            case INTENSE -> 0x3B3B3B; //dark grey
            case REMORSELESS -> 0xF944FC; //pink
            case INSANE -> 0x020DD6; //dark blue
            case EXTREME -> 0x0468B0; //turquoise
            case TERRIFYING -> 0x00FFFF; //cyan
            case CATASTROPHIC -> 0xFFFFFF; //white
            case HORRIFIC -> 0x51396E; //purple
            case UNREAL -> 0x15002E; //dark indigo
            default -> 0x808080; //light grey (nil)
        };
    }

    /**
     * Determines whether a Location is in a rectangular prism
     *
     * @param loc     Location to check
     * @param corner1 Bottom front left corner of prism
     * @param corner2 Top back right corner of prism
     * @return True corner1<=loc<=corner2, false otherwise
     */
    public static boolean withinPrism(Location loc, Location corner1, Location corner2) {
        return loc.getWorld().equals(corner1.getWorld()) &&
                loc.getWorld().equals(corner2.getWorld()) &&
                loc.getX() >= corner1.getX() &&
                loc.getY() >= corner1.getY() &&
                loc.getZ() >= corner1.getZ() &&
                loc.getX() <= corner2.getX() &&
                loc.getY() <= corner2.getY() &&
                loc.getZ() <= corner2.getZ();
    }

    /**
     * Creates an icon to be used by GUIs
     *
     * @param material Item for the icon
     * @param name     Name of the icon
     * @param lore     Any amount of lines of description for the icon
     * @return Completed icon
     */
    public static ItemStack createGuiItem(final Material material, final Component name, final Component... lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();

        // Set the name of the item
        meta.displayName(name);

        // Set the lore of the item
        meta.lore(Arrays.asList(lore));

        item.setItemMeta(meta);

        return item;
    }

    /**
     * Moves a player without changing their camera
     *
     * @param dest   Where the player should move to
     * @param player Player to move
     */
    public static void teleportPreserveLook(Location dest, Player player) {
        float pitch = player.getLocation().getPitch();
        float yaw = player.getLocation().getYaw();
        Location newDest = new Location(player.getWorld(), dest.getX(), dest.getY(), dest.getZ(), yaw, pitch);
        player.teleport(newDest);
    }

    /**
     * Determines whether a difficulty is soul crushing
     *
     * @param difficulty Difficulty to check
     * @return If difficulty is at least Insane
     */
    public static boolean isSoulCrushing(Difficulty difficulty) {
        return difficulty == Difficulty.INSANE
                || difficulty == Difficulty.EXTREME
                || difficulty == Difficulty.TERRIFYING
                || difficulty == Difficulty.CATASTROPHIC
                || difficulty == Difficulty.HORRIFIC
                || difficulty == Difficulty.UNREAL
                || difficulty == Difficulty.NIL;
    }

    /**
     * Gets a hashmap of all the towers a player has beat that are AT LEAST each difficulty
     * For example, clearing 1 medium and 1 hard will return a hashmap with 2 easy, 2 medium, and 1 hard
     *
     * @param clears List of clears to check (could be completions or all jumps)
     * @param plugin Plugin (for getting clears
     * @return aforementioned hashmap
     */
    public static HashMap<Difficulty, Integer> getClearsByDifficulty(List<String> clears, SMT_Developer_Kit plugin) {
        HashMap<Difficulty, Integer> difficulties = new HashMap<>();
        for (Difficulty difficulty : Difficulty.values()) {
            difficulties.put(difficulty, 0);
        }
        for (String clear : clears) {
            String acronym = clear.substring(0, clear.indexOf("_"));
            for (SMTworld world : plugin.getWorlds()) {
                for (Tower tower : world.getTowers()) {
                    if (acronym.equals(tower.getAcronym())) {
                        switch (tower.getDifficulty()) {
                            case NIL:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case UNREAL:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case HORRIFIC:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case CATASTROPHIC:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case TERRIFYING:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case EXTREME:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case INSANE:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case REMORSELESS:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case INTENSE:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case CHALLENGING:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case DIFFICULT:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case HARD:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            case MEDIUM:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                            default:
                                difficulties.put(tower.getDifficulty(), difficulties.get(tower.getDifficulty()) + 1);
                        }
                    }
                }
            }
        }
        return difficulties;
    }

    public static void resetRegionForPlayer(Player player, Location c1, Location c2) {
        for(int x = c1.getBlockX(); x <= c2.getBlockX(); x++) {
            for(int y = c1.getBlockY(); y <= c2.getBlockY(); y++) {
                for(int z = c1.getBlockZ(); z <= c2.getBlockZ(); z++) {
                    player.sendBlockChange(new Location(c1.getWorld(), x, y, z), c1.getWorld().getBlockData(x, y, z));
                }
            }
        }
    }

    /**
     * Sends the player multiple messages in sequence
     * @param player Player to send messages to
     * @param plugin Plugin with access to the scheduler
     * @param messages Messages to send
     * @param delays Delays for sending the messages. Should be how many seconds there are between messages
     * @return An array list with all scheduled dialogue tasks
     */
    public static ArrayList<Integer> sendDialogues(Player player, SMT_Developer_Kit plugin, String[] messages, int[] delays) {
        ArrayList<Integer> tasks = new ArrayList<>();

        if(messages.length != delays.length) {
            return new ArrayList<>();
        }
        int totalTime = 0;
        for(int i = 0; i < messages.length; i++) {
            totalTime += delays[i];
            String message = messages[i];
            tasks.add(Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> player.sendMessage(message), 20L*totalTime));
        }
        return tasks;
    }
    public static void sendWinMessageToDiscord(String message, Difficulty difficulty) {
        String webhookUrl = Util.isSoulCrushing(difficulty) ?
                "https://discord.com/api/webhooks/1567651060699496653/lTpsu7imgib4SQ0Kdpf4NeBXH45AofIHDVrl3XARjutMVgURTaM7iAUnhZ6GJgE1Oh76" : //sc-tower-clears
                "https://discord.com/api/webhooks/1566935114208780410/nXoPhSGM1znxQJkEj0v5Koq2jGK7xnkvso7xoSgqNTrmjw9quguTnToY6d9uotwH71lr"; //tower-clears

        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("content", "**" + message + " [" + getEmojiFromDifficulty(difficulty) + "]**");
            jsonObject.addProperty("username", "SMT");
            HttpRequest request = HttpRequest.newBuilder(URI.create(webhookUrl)).header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString()))
                    .build();

            SMT_Developer_Kit.getHttpClient().sendAsync(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            System.out.println("Discord message failed to send");
        }
    }

    public static String getEmojiFromDifficulty(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> "<:EASY:1567654393547989185>";
            case MEDIUM -> "<:MEDIUM:1567654336509779989>";
            case HARD -> "<:HARD:1567654333317648444>";
            case DIFFICULT -> "<:DIFFICULT:1567654351130992761>";
            case CHALLENGING -> "<:CHALLENGING:1567654353228136488>";
            case INTENSE -> "<:INTENSE:1567654338883485746>";
            case REMORSELESS -> "<:REMORSELESS:1567654335100358787>";
            case INSANE -> "<:INSANE:1567654341010006256>";
            case EXTREME -> "<:EXTREME:1567654342784454676>";
            case TERRIFYING -> "<:TERRIFYING:1567654329748426903>";
            case CATASTROPHIC -> "<:CATASTROPHIC:1567654327131185182>";
            case HORRIFIC -> "<:HORRIFIC:1567654332000772156>";
            case UNREAL -> "<:UNREAL:1567654328167047289>";
            default -> "<:NIL:1567654237029146775>";
        };
    }
}
