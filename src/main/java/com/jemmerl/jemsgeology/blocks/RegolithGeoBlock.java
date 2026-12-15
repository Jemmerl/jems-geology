package com.jemmerl.jemsgeology.blocks;

import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.geology.geotypes.GeoType;

public class RegolithGeoBlock extends BaseGeoBlock {
    public RegolithGeoBlock(Properties properties, GeoType geoType, OreType oreType, OreGrade oreGrade) {
        super(properties, geoType, oreType, oreGrade);
    }
}
