package com.jemmerl.jemsgeology.world.geobuilding.weathering;

import com.jemmerl.jemsgeology.util.RefWeightedProbPicker;

public class RawWeatheringWrapper {
    public float temp;
    public float rain;
    RefWeightedProbPicker<WeatheringClimateType> weightedClimates;

    public RawWeatheringWrapper(float temp, float rain, RefWeightedProbPicker<WeatheringClimateType> weightedClimates) {
        this.temp = temp;
        this.rain = rain;
        this.weightedClimates = weightedClimates;
    }

    @Deprecated
    public WeatheringWrapper bake() {
        return new WeatheringWrapper((temp*rain*1.5f), weightedClimates, 0, 0);
    }

    public WeatheringWrapper bake(float blockDepth, int potential) {
        return new WeatheringWrapper((temp*rain*1.5f), weightedClimates, blockDepth, potential);
    }

}
