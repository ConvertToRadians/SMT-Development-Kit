/*
 * Created by Sine on 2026.6.23
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

import java.util.*;

public class PlayerData {
    private final UUID playerId;
    private SMTworld world;
    private SMT_Developer_Kit plugin;
    private Tower attempting;
    private boolean attemptingTowerRush;
    private boolean allJumping;
    private final Stack<Location> allJumpCheckpoints;
    private long checkpointTimestamp;
    private Stopwatch stopwatch;
    private MusicPlayer musicPlayer;
    private final HashSet<String> additionalFlags;
    private double yLevelForNoBlindness;
    private double yLevelForNoJumpLoss;
    private long bounceTimestamp;
    private boolean shouldDisplayTimers;
    private boolean shouldGiveNowPlaying;
    private boolean respawnOnDeath;
    private long interactTimeStamp;

    public PlayerData(UUID playerId, SMTworld world, SMT_Developer_Kit plugin) {
        this.playerId = playerId;
        this.world = world;
        this.plugin = plugin;
        this.attempting = null;
        this.attemptingTowerRush = false;
        this.allJumping = false;
        this.allJumpCheckpoints = new Stack<>();
        this.stopwatch = null;
        this.musicPlayer = new MusicPlayer();
        this.additionalFlags = new HashSet<String>();
        this.checkpointTimestamp = 0;
        this.yLevelForNoBlindness = -64;
        this.yLevelForNoJumpLoss = -64;
        this.bounceTimestamp = 0;
        this.shouldDisplayTimers = true;
        this.shouldGiveNowPlaying = true;
        this.respawnOnDeath = false;
        this.interactTimeStamp = 0;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(playerId);
    }

    public Tower getAttempting() {
        return attempting;
    }

    public SMT_Developer_Kit getPlugin() {
        return this.plugin;
    }

    public void setAttempting(Tower attempting) {
        this.attempting = attempting;
    }

    public boolean isAttemptingTowerRush() {
        return attemptingTowerRush;
    }

    public boolean isAllJumping() {
        return allJumping;
    }

    public void setAttemptingTowerRush(boolean attemptingTowerRush) {
        this.attemptingTowerRush = attemptingTowerRush;
    }

    public void setAllJumping(boolean allJumping) {
        this.allJumping = allJumping;
    }

    public void setCheckpoint() {
        /**
         int checkpointCooldown = 100;
         if(System.currentTimeMillis()-this.checkpointTimestamp> checkpointCooldown) {
         */
        System.out.println("Velocity: " + this.getPlayer().getVelocity());
        if (this.getPlayer().getVelocity().distance(new Vector(0, 0, 0)) < .1) {
            this.allJumpCheckpoints.push(getPlayer().getLocation());
            getPlayer().sendMessage(Component.text("Checkpoint placed!"));
            getPlayer().playSound(getPlayer().getLocation(), Sound.BLOCK_NOTE_BLOCK_CHIME, 1, 1);
            this.checkpointTimestamp = System.currentTimeMillis();
        }
    }

    public void clearCheckpoints() {
        this.allJumpCheckpoints.clear();
    }

    public void removeCheckpoint() {
        if (!allJumpCheckpoints.isEmpty()) {
            this.allJumpCheckpoints.pop();
            getPlayer().sendMessage(Component.text("Checkpoint removed!"));
            getPlayer().playSound(getPlayer().getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1, 1);
        }
    }

    public void returnToCheckpoint() {
        if (!allJumpCheckpoints.isEmpty()) {
            getPlayer().teleport(allJumpCheckpoints.peek());
            getPlayer().playSound(getPlayer().getLocation(), Sound.ITEM_CHORUS_FRUIT_TELEPORT, 1, 1);
        }
    }

    public Stopwatch getStopwatch() {
        return stopwatch;
    }

    public MusicPlayer getMusicPlayer() {
        return musicPlayer;
    }

    public void setMusicPlayer(MusicPlayer musicPlayer) {
        this.musicPlayer = musicPlayer;
    }

    public void setStopwatch(Stopwatch stopwatch) {
        this.stopwatch = stopwatch;
    }

    public void setCheckpointTimestamp() {
        this.checkpointTimestamp = System.currentTimeMillis();
    }

    public SMTworld getWorld() {
        return world;
    }

    public void setWorld(SMTworld world) {
        this.world = world;
    }

    public double getyLevelForNoBlindness() {
        return yLevelForNoBlindness;
    }

    public double getyLevelForNoJumpLoss() {
        return yLevelForNoJumpLoss;
    }

    public void setyLevelForNoBlindness(double yLevelForNoBlindness) {
        this.yLevelForNoBlindness = yLevelForNoBlindness;
    }

    public void setyLevelForNoJumpLoss(double yLevelForNoJumpLoss) {
        this.yLevelForNoJumpLoss = yLevelForNoJumpLoss;
    }

    public long getBounceTimestamp() {
        return bounceTimestamp;
    }

    public void setBounceTimestamp() {
        this.bounceTimestamp = System.currentTimeMillis();
    }

    public boolean shouldDisplayTimers() {
        return shouldDisplayTimers;
    }

    public void toggleTimers() {
        this.shouldDisplayTimers = !this.shouldDisplayTimers;
    }

    public boolean shouldGiveNowPlaying() {
        return shouldGiveNowPlaying;
    }

    public void toggleNowPlaying() {
        this.shouldGiveNowPlaying = !this.shouldGiveNowPlaying;
    }

    public boolean shouldRespawnOnDeath() {
        return respawnOnDeath;
    }

    public void toggleRespawnOnDeath() {
        this.respawnOnDeath = !this.respawnOnDeath;
    }

    public HashSet<String> getAdditionalFlags() {
        return additionalFlags;
    }

    public long getInteractTimeStamp() {
        return interactTimeStamp;
    }

    public void setInteractTimeStamp() {
        this.interactTimeStamp = System.currentTimeMillis();
    }

    public void addVictory(SMT_Developer_Kit plugin) {
        FileConfiguration clearsConfig = SMT_Developer_Kit.getTowerClearsConfig();
        FileConfiguration allJumpsConfig = SMT_Developer_Kit.getTowerAllJumpsConfig();

        List<String> completedTowers = clearsConfig.getStringList(getPlayer().getUniqueId().toString());
        List<String> allJumpedTowers = allJumpsConfig.getStringList(getPlayer().getUniqueId().toString());

        if (!isAllJumping()) {
            updatePR(completedTowers, clearsConfig);
        }

        updatePR(allJumpedTowers, allJumpsConfig);

        SMT_Developer_Kit.save();
    }

    private void updatePR(List<String> clears, FileConfiguration config) {
        if (isAttemptingTowerRush()) {
            return;
        }


        int bestTimeInCentis = findPastWin(clears, attempting.getAcronym());
        int currentTimeInCentis = getStopwatch().getElapsedMilliseconds() / 10;

        //Already cleared tower and did not beat PR
        if (bestTimeInCentis != -1 && bestTimeInCentis < currentTimeInCentis) {
            return;
        }

        //Has already cleared but time has improved
        if (bestTimeInCentis != -1) {
            removePastWin(clears, attempting.getAcronym());
        }
        //Adds new best time regardless
        clears.add(attempting.getAcronym() + "_" + getStopwatch().getFormattedTime());
        config.set(getPlayer().getUniqueId().toString(), clears);
    }

    private int findPastWin(List<String> clears, String acronym) {
        for (String clear : clears) {
            if (clear.startsWith(acronym + "_")) {
                String formattedTime = clear.substring(acronym.length() + 1);
                String[] split = formattedTime.split(":");
                int minutes = Integer.parseInt(split[0]);
                int seconds = Integer.parseInt(split[1]);
                int centiseconds = Integer.parseInt(split[2]);
                return 6000 * minutes + 100 * seconds + centiseconds;
            }
        }
        return -1;
    }

    private void removePastWin(List<String> clears, String acronym) {
        for (String clear : clears) {
            if (clear.startsWith(acronym)) {
                clears.remove(clear);
                return;
            }
        }
    }

    public void openTowerMenu() {
        if (getAttempting() != null) return;

        TowerMenu menu = new TowerMenu(this);
        Bukkit.getServer().getPluginManager().registerEvents(menu, plugin);
        menu.openInventory(this.getPlayer());
    }
}
