/*
 * Created by Sine on 2026.6.22
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;


public class DataReader {

    public static ArrayList<Tower> readTowerFile(InputStream inputStream) throws FileNotFoundException {
        ArrayList<Tower> towers = new ArrayList<>();
        Scanner scanner = new Scanner(inputStream);


        scanner.nextLine(); //Clears first line

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] towerData = line.split(",");
            String name = towerData[0];

            String acronym = towerData[1];
            Difficulty difficulty = Difficulty.valueOf(towerData[2].toUpperCase());
            double portalCorner1X =  Double.parseDouble(towerData[3]);
            double portalCorner1Y = Double.parseDouble(towerData[4]);
            double portalCorner1Z = Double.parseDouble(towerData[5]);
            double portalCorner2X =  Double.parseDouble(towerData[6]);
            double portalCorner2Y = Double.parseDouble(towerData[7]);
            double portalCorner2Z = Double.parseDouble(towerData[8]);
            double startX = Double.parseDouble(towerData[9]);
            double startY = Double.parseDouble(towerData[10]);
            double startZ = Double.parseDouble(towerData[11]);
            double winpadX = Double.parseDouble(towerData[12]);
            double winpadY = Double.parseDouble(towerData[13]);
            double winpadZ = Double.parseDouble(towerData[14]);

            Location portalCorner1 = new Location(Bukkit.getWorlds().getFirst(), portalCorner1X, portalCorner1Y, portalCorner1Z);
            Location portalCorner2 = new Location(Bukkit.getWorlds().getFirst(), portalCorner2X, portalCorner2Y, portalCorner2Z);
            Location towerStart = new Location(Bukkit.getWorlds().getFirst(), startX, startY, startZ);
            Location towerWinpad =  new Location(Bukkit.getWorlds().getFirst(), winpadX, winpadY, winpadZ);
            /**
            Tower tower = new Tower(name, acronym, difficulty, portalCorner1, portalCorner2, towerStart, towerWinpad);
            towers.add(tower);
             */
        }

        return towers;
    }

}
