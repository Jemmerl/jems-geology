package com.jemmerl.jemsgeology.blocks;

import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.geology.geotypes.GeoType;

public class RegolithGeoBlock extends BaseGeoBlock {
    public RegolithGeoBlock(Properties properties, IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        super(properties, geoType, oreType, oreGrade);
    }

    // TODO have a map of ore types to hardness modifiers, used for calcrete, etc
}
