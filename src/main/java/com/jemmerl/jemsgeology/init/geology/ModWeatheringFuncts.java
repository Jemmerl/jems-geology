package com.jemmerl.jemsgeology.init.geology;

import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.WeatheringWrapper;

import java.util.function.BiFunction;

public class ModWeatheringFuncts {

    // TODO have general and specific mappers
    public static BiFunction<WeatheringWrapper, IGeoType, IGeoType> GENERIC_WEATHERING = (w, geoIn) -> {
        //todo this is not how thi willl actually work.
        //
        float t = w.chem2physRatio;
        if (t <= .25f) {
            return GeoEnum.OXISOL;
        } else if (t <= .5f) {
            return ModGeoTypes.CLAY;
        } else if (t <= .75f) {
            return ModGeoTypes.LOAM_SOIL;
        } else {
            return ModGeoTypes.COARSE_DIRT; //top
        }
    };
    public static BiFunction<WeatheringWrapper, IGeoType, IGeoType> NO_WEATHERING = (w, geoIn) -> geoIn;

}
