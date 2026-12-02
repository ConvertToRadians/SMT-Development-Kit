/*
 * Created by Sine on 2026.11.18
 * Copyright © 2026 Sine. All rights reserved.
 *
 */

package io.github.converttoradians.kit;

import org.bukkit.Location;

public class TagSupplier {
    private final Location location;
    private final String tag;
    public TagSupplier(Location location, String tag) {
        this.location = location;
        this.tag = tag;
    }
    public Location getLocation() {
        return location;
    }
    public String getTag() {
        return tag;
    }
}
