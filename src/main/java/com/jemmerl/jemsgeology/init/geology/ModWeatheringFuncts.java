package com.jemmerl.jemsgeology.init.geology;

import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.WeatheringWrapper;

import java.util.function.BiFunction;

public class ModWeatheringFuncts {

    // TODO have general and specific mappers
    public static BiFunction<WeatheringWrapper, IGeoType, IGeoType> GENERIC_WEATHERING = (w, geoIn) -> w.chem2physRatio > 0.5f ? ModGeoTypes.CLAY : ModGeoTypes.DIRT;
    public static BiFunction<WeatheringWrapper, IGeoType, IGeoType> NO_WEATHERING = (w, geoIn) -> geoIn;

}
