package com.jemmerl.jemsgeology.geology.ores;

import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.GeoGroup;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public class GeoPredicate {

    public static final GeoPredicate NONE = new GeoPredicate(false);
    public static final GeoPredicate ALL = new GeoPredicate(true);
    public static final GeoPredicate NOT_DESERT_SAND = new GeoPredicate(EnumSet.of(GeoGroup.DESERT_SAND), Collections.emptySet(), true);
    public static final GeoPredicate REGOLITH_NOT_DESERT_SAND = new GeoPredicate(EnumSet.of(GeoGroup.REGOLITH), Collections.singleton(GeoEnum.LATERITE), false);

    private final boolean inverted;
    private final EnumSet<GeoGroup> validGeoGroups;
    private final Set<IGeoType> validGeoTypes;

    private GeoPredicate(boolean inverted) {
        this.inverted = inverted;
        this.validGeoGroups = EnumSet.noneOf(GeoGroup.class);
        this.validGeoTypes = Collections.emptySet();
    }

    public GeoPredicate(EnumSet<GeoGroup> validGeoGroups, Set<IGeoType> validGeoTypes, boolean inverted) {
        this.inverted = inverted;
        this.validGeoGroups = GeoGroup.simplifyGeoGroups(validGeoGroups);
        this.validGeoTypes = GeoGroup.simplifyGeoTypes(validGeoTypes, this.validGeoGroups);
    }

    public boolean generatesIn(IGeoType geoType) {
        return ((geoType.getGeoGroup().isAny(validGeoGroups)) || validGeoTypes.contains(geoType)) != inverted;
    }
}
