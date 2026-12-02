/*
 * Created by Sine on 2026.7.28
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.SoundCategory;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.vehicle.VehicleEntityCollisionEvent;
import org.bukkit.event.vehicle.VehicleMoveEvent;

import java.util.ArrayList;

public abstract class Area implements Listener {

    private final String name;

    public Area(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    //To be implemented by subclasses, returns that specific areas's music zones
    public abstract ArrayList<MusicZone> getMusicZones();

    public void handleMusicMove(PlayerData playerData, MusicZone musicZone) {
        //If the song currently playing to the player is the same as the zone the player is in
        if (playerData.getMusicPlayer().getCurrentlyPlaying().equals(musicZone.getSongName())) {
            return;
        }
        //If the player has changed zones

        playerData.getPlayer().stopSound(SoundCategory.MUSIC);

        playerData.getMusicPlayer().setCurrentlyPlaying(musicZone.getSongName(), musicZone.getResource(), musicZone.getDuration());
        playerData.getPlayer().playSound(playerData.getPlayer().getLocation(), musicZone.getResource(), SoundCategory.MUSIC, 1, 1);

        if (playerData.shouldGiveNowPlaying()) {
            playerData.getPlayer().sendMessage(Component.text("♫ Now Playing: " + musicZone.getSongName() + " ♫").color(NamedTextColor.LIGHT_PURPLE));
        }
    }

    //To be implemented by subclasses, returns that specific Tower's move events
    //This includes (but not limited to)
    //  teleporters
    //  [EXPAND UPON WHEN YOU THINK OF SOMETHING ELSE]
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        return;
    }

    //To be implemented by subclasses, includes things that should happen every tick
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        return;
    }

    //To be implemented by subclasses, handles buttons pressed in that specific area
    public void handleButtonPresses(PlayerInteractEvent event, PlayerData playerData) {
        return;
    }

    public void handlePressurePlatePresses(PlayerInteractEvent event, PlayerData playerData) {
        return;
    }

    public void handleLeverToggles(PlayerInteractEvent event, PlayerData playerData) {
        return;
    }

    public void handleVehicleCollisions(VehicleEntityCollisionEvent event) {
        return;
    }

    public void handleVehicleMoves(VehicleMoveEvent event) {
        return;
    }


}
