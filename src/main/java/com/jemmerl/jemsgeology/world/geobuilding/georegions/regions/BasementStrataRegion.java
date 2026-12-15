package com.jemmerl.jemsgeology.world.geobuilding.georegions.regions;

import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;

public class BasementStrataRegion extends StrataRegion {

    private final IGeoType subBasementGeoType;

    public BasementStrataRegion(int seed, int avgBaseAge, int baseAgeDeviate) {
        super(seed, avgBaseAge, baseAgeDeviate);

        // todo random
        subBasementGeoType = ModGeoTypes.PINK_GRANITE;
    }
}
