/*
 * Created by Sine on 2026.7.19
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import org.bukkit.util.Vector;

public class MusicZone {

    private final Vector corner1;
    private final Vector corner2;
    private final String songName;
    private final String resource;
    private final int duration;

    /**
     * Constructor for musicZone
     * @param corner1 bottom front left corner of music zone
     * @param corner2 top back right corner of music zone
     * @param songName Song name in the form of "Artist - Title"
     * @param resource Path in resource pack
     * @param duration Duration of the song in milliseconds
     */
    public MusicZone(Vector corner1, Vector corner2, String songName, String resource, int duration) {
        this.corner1 = corner1;
        this.corner2 = corner2;
        this.songName = songName;
        this.resource = resource;
        this.duration = duration;
    }

    public Vector getCorner1() {
        return corner1;
    }

    public Vector getCorner2() {
        return corner2;
    }

    public String getSongName() {
        return songName;
    }

    public int getDuration() {
        return duration;
    }

    public String getResource() {
        return resource;
    }
}
