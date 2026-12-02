/*
 * Created by Sine on 2026.7.19
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

public class MusicPlayer {
    private String currentlyPlaying;
    private String resource;
    private long startTime;
    private int duration;
    private long endTime;

    /**
     * Default constructor
     */
    public MusicPlayer() {
        this.currentlyPlaying = "No author - no song";
        this.resource = "none";
        this.startTime = System.currentTimeMillis();
        this.duration = 999999999;
        this.endTime = this.startTime + duration;
    }

    public String getCurrentlyPlaying() {
        return currentlyPlaying;
    }

    public String getResource() {
        return resource;
    }

    public void setCurrentlyPlaying(String currentlyPlaying, String resource, int duration) {
        this.currentlyPlaying = currentlyPlaying;
        this.resource = resource;
        this.startTime = System.currentTimeMillis();
        this.endTime = this.startTime + duration;
        this.duration = duration;
    }

    public void setNewEndTime() {
        this.endTime = System.currentTimeMillis() + duration;
    }

    public boolean shouldRestart() {
        return this.endTime < System.currentTimeMillis();
    }
}
