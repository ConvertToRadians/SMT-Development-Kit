/*
 * Created by Sine on 2026.8.5
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.towers.w1;

import io.github.converttoradians.sMT_Developer_Kit.*;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

import java.util.ArrayList;

public class CoUS extends Tower {

    private final ArrayList<MusicZone> musicZones = new ArrayList<>();

    public CoUS(Location portalCorner1, Location portalCorner2, BlockFace portalFacing, Location originLocation) {
        super("Citadel of Untold Stories", "CoUS", Difficulty.INTENSE, portalCorner1, portalCorner2, portalFacing, originLocation);

        musicZones.add(new MusicZone(
                new Vector(-12,-1,-2),
                new Vector(9,19,19),
                "Todd Masten - Spring War",
                "cous:f1",
                82500
        ));
        musicZones.add(new MusicZone(
                new Vector(-34,-1,-2),
                new Vector(-13,19,19),
                "Gareth Coker - Dash Through Their Home",
                "cous:f2",
                210100
        ));
        musicZones.add(new MusicZone(
                new Vector(-56,-1,-2),
                new Vector(-35,19,19),
                "Billy Vicente - The Painted Bird",
                "cous:f3",
                204100
        ));
        musicZones.add(new MusicZone(
                new Vector(-78,-1,-2),
                new Vector(-57,19,19),
                "Destiny 2 - EDZ",
                "cous:f4",
                155100
        ));
        musicZones.add(new MusicZone(
                new Vector(-100,-1,-2),
                new Vector(-79,15,19),
                "Stellar - Bad Dream",
                "cous:f5",
                147900
        ));
        musicZones.add(new MusicZone(
                new Vector(-100,20,-2),
                new Vector(-79,35,19),
                "Ice Nine Kills - The Great Unknown",
                "cous:f6",
                182100
        ));
        musicZones.add(new MusicZone(
                new Vector(-100,40,-2),
                new Vector(-79,55,19),
                "Scro - fractures (feat. Andy Cizek)",
                "cous:f7",
                193700
        ));
        musicZones.add(new MusicZone(
                new Vector(-100,60,-2),
                new Vector(-79,75,19),
                "RIOT - Hurricane",
                "cous:f8",
                244000
        ));
        musicZones.add(new MusicZone(
                new Vector(-100,58,20),
                new Vector(-79,79,41),
                "Never Get Used To People - Life Letters",
                "cous:f9",
                148600
        ));
        musicZones.add(new MusicZone(
                new Vector(-122,-1,-2),
                new Vector(-101,35,19),
                "The Used - Blood On My Hands",
                "cous:f10",
                199000
        ));
        musicZones.add(new MusicZone(
                new Vector(-122,40,-2),
                new Vector(-101,75,19),
                "Hail The Sun - Maladapted",
                "cous:f12",
                231100
        ));
        musicZones.add(new MusicZone(
                new Vector(-122,80,-2),
                new Vector(-101,95,19),
                "Vastive - Cages",
                "cous:f14",
                246600
        ));
        musicZones.add(new MusicZone(
                new Vector(-125,80,20),
                new Vector(-98,105,46),
                "Glimmers - Dancing Through The Flames",
                "cous:winroom",
                184300
        ));
    }

    @Override
    public Location getStartPosition() {
        return getOriginLocation();
    }

    @Override
    public Location getWinpadPosition() {
        return getOriginLocation().clone().add(-112, 84, 41);
    }

    @Override
    public ArrayList<MusicZone> getMusicZones() {
        return musicZones;
    }

    @Override
    public void otherMoveEvents(Location newLocation, PlayerData playerData) {
        //TODO implement fake winroom teleporter
    }

    @Override
    public void otherTickEvents(Location newLocation, PlayerData playerData) {
        //Nothing of note
        return;
    }

    public TowerMenuIcon getTowerMenuIcon() {
        return new TowerMenuIcon(Material.BOOK, false,19);
    }
}
