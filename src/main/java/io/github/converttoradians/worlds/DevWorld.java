/*
 * Created by Sine on 2026.7.24
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.worlds;

import io.github.converttoradians.sMT_Developer_Kit.*;
import io.github.converttoradians.towers.w2.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;

import java.util.ArrayList;

public class DevWorld extends SMTworld {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();
    private final SMT_Developer_Kit plugin;

    //Origin is the copper grate you emerge from on f2
    public DevWorld(SMT_Developer_Kit plugin) {
        super(Bukkit.getWorld("overworld"), "Dev World");

        this.plugin = plugin;


    }

    public SMT_Developer_Kit getPlugin() {
        return this.plugin;
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public Location getSpawn() {
        return new Location(this.world, 0, -59, 0, -90, 0);
    }

    @Override
    public Location getTowerRushWinroom() {
        return new Location(this.world, 0, 0, 0);
    }

    @Override
    public Location getViewingAreaHub() {
        return null;
    }
}
