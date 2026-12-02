/*
 * Created by Sine on 2026.6.24
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.sMT_Developer_Kit;

import java.util.List;

public class TowerRushManager {

    public static Tower nextTower(List<Tower> towers, PlayerData playerData) {
        Tower destination = null;
        return switch (playerData.getAttempting().getAcronym()) {
            case "SoBE" -> findTower("SoHBM", towers);
            case "SoHBM" -> findTower("SoDM", towers);
            case "SoDM" -> findTower("ToTaL", towers);
            case "ToTaL" -> findTower("ToEM", towers);
            case "ToEM" -> findTower("ToT", towers);
            case "ToT" -> findTower("ToPH", towers);
            case "ToPH" -> findTower("ToSV", towers);
            case "ToSV" -> findTower("CoUS", towers);
            case "CoUS" -> findTower("W1TR", towers);
            default -> null; //W1TR
        };
    }

    public static Tower findTower(String acronym, List<Tower> towers) {
        for (Tower tower : towers) {
            if (tower.getAcronym().equals(acronym)) {
                return tower;
            }
        }
        return null;
    }

}
