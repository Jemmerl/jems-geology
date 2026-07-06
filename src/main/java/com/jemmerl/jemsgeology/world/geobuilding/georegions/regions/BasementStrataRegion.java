package com.jemmerl.jemsgeology.world.geobuilding.georegions.regions;

import com.jemmerl.jemsgeology.init.geology.geotypes.GeoType;

public class BasementStrataRegion extends StrataRegion {

    private final GeoType subBasementGeoType;

    public BasementStrataRegion(int seed, int avgBaseAge, int baseAgeDeviate) {
        super(seed, avgBaseAge, baseAgeDeviate);

        // todo random
        subBasementGeoType = GeoType.PINK_GRANITE;
    }
}
