/*
 * Created by Sine on 2026.6.21
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Server;

public class Stopwatch {

    private final PlayerData playerData;
    private long startTime;

    public Stopwatch(PlayerData playerData) {
        this.playerData = playerData;
        this.startTime = System.currentTimeMillis();
    }

    public int getElapsedMilliseconds() {
        return (int) (System.currentTimeMillis() - this.startTime);
    }

    public void reset() {
        this.startTime = System.currentTimeMillis();
    }

    public String getFormattedTime() {
        int mins = getElapsedMilliseconds() / 60000;
        int secs = (getElapsedMilliseconds() % 60000) / 1000;
        int cs = (getElapsedMilliseconds() % 1000) / 10;
        return String.format("%d:%02d:%02d", mins, secs, cs);

        //execute positioned ~-50 ~-200 ~-30 as @a[dx=80,dy=600,dz=90,tag=!omitTimer,tag=!w1tr] run title @s actionbar [{"text":"OoBJ ","color":"green"},{"score":{"name":"@s","objective":"minutes"},"color":"white"},{"text":":","color":"white"},{"score":{"name":"@s","objective":"seconds"},"color":"white"},{"text":".","color":"white"},{"score":{"name":"@s","objective":"centiseconds"},"color":"white"}]
    }

    public void sendCurrentTime() {

        if (!this.playerData.shouldDisplayTimers()) {
            return;
        }

        Audience audience = this.playerData.getPlayer();
        if (audience == null || playerData.getAttempting() == null) return;

        Component acronym = Component.text(playerData.getAttempting().getAcronym()).color(TextColor.color(Util.getHexFromDifficulty(playerData.getAttempting().getDifficulty())));
        Component time = Component.text(" " + getFormattedTime()).color(TextColor.color(0xFFFFFF));
        acronym = acronym.append(time);

        if (playerData.isAttemptingTowerRush() && !playerData.getAttempting().getAcronym().equals("W1TR")) {
            Component towerRushProgress = determineTowerRushProgress(playerData);
            acronym = acronym.append(towerRushProgress);
        }

        audience.sendActionBar(acronym);
    }

    private Component determineTowerRushProgress(PlayerData playerData) {
        int towerNumber = switch (playerData.getAttempting().getAcronym()) {
            case "SoBE" -> 1;
            case "SoHBM" -> 2;
            case "SoDM" -> 3;
            case "ToTaL" -> 4;
            case "ToEM" -> 5;
            case "ToT" -> 6;
            case "ToPH" -> 7;
            case "ToSV" -> 8;
            default -> //CoUS
                    9;
        };

        return Component.text(" " + towerNumber + "/9").color(TextColor.color(0xBBBBBB));
    }

    public void declareWin() {
        Server server = Bukkit.getServer();
        Component clearStyle = Component.text("all-jumped").color(TextColor.color(0x00FF00));
        if (!playerData.isAllJumping()) {
            clearStyle = Component.text("completed");
        }
        Component message = Component.text((this.playerData.getPlayer().getName() + " has "))
                .append(clearStyle)
                .append(Component.text(" " + this.playerData.getAttempting().getName()))
                .append(Component.text(" in " + this.getFormattedTime() + "!"))
                .color(TextColor.color(Util.getHexFromDifficulty(this.playerData.getAttempting().getDifficulty())));
        if(Util.isSoulCrushing(this.playerData.getAttempting().getDifficulty())) {
            message = message.decorate(TextDecoration.BOLD);
        }
        server.broadcast(message);
        Util.sendWinMessageToDiscord(PlainTextComponentSerializer.plainText().serialize(message), this.playerData.getAttempting().getDifficulty());
        SMT_Developer_Kit.updateScores();
    }
}
