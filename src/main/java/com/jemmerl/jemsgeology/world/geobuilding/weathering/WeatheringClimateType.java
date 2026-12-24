package com.jemmerl.jemsgeology.world.geobuilding.weathering;

import it.unimi.dsi.fastutil.floats.Float2FloatArrayMap;
import it.unimi.dsi.fastutil.floats.Float2FloatArrayMap;
import it.unimi.dsi.fastutil.floats.Float2FloatMap;

public enum WeatheringClimateType {
    ARID(DIST._ARID),
    TUNDRA(DIST._TUNDRA),
    BOREAL(DIST._BOREAL),
    TEMPERATE(DIST._TEMPERATE),
    TROPICAL(DIST._TROPICAL);

    Float2FloatArrayMap gradient;

    WeatheringClimateType(Float2FloatArrayMap gradient) {
        this.gradient = gradient;
    }

    public static WeatheringClimateType get(float temp, float rain) {
        float climateVal = ((float) Math.sqrt(rain))*temp*temp*2.5f-0.01f;
        if (climateVal < 0f) return ARID;
        if (climateVal < 0.2f) return TUNDRA;
        if (climateVal < 0.45f) return BOREAL;
        if (climateVal < 0.75f) return TEMPERATE;
        return TROPICAL;
    }

    public float getRegoType(float perc) {
        return this.gradient.float2FloatEntrySet().stream().filter(e -> perc >= e.getFloatKey())
                .findFirst().map(Float2FloatMap.Entry::getFloatValue).orElse(1f);
    }

    // 1        top         coarse
    // 0.75                 dirt
    // 0.5                  clay
    // 0.25     bottom      oxisol


    private static class DIST {
        private static final Float2FloatArrayMap _ARID = new Float2FloatArrayMap(
                new float[]{0.50f, 1.00f, 1.00f, 0.00f}, // cutoff percent of overall gradient
                new float[]{1.00f, 0.75f, 0.50f, 0.25f} //output type
        );

        private static final Float2FloatArrayMap _TUNDRA = new Float2FloatArrayMap(
                new float[]{0.80f, 0.70f, 0.10f, 0.00f},
                new float[]{1.00f, 0.75f, 0.50f, 0.25f}
        );

        private static final Float2FloatArrayMap _BOREAL = new Float2FloatArrayMap(
                new float[]{0.90f, 0.50f, 0.20f, 0.00f},
                new float[]{1.00f, 0.75f, 0.50f, 0.25f}
        );

        private static final Float2FloatArrayMap _TEMPERATE = new Float2FloatArrayMap(
                new float[]{0.95f, 0.50f, 0.25f, 0.00f},
                new float[]{1.00f, 0.75f, 0.50f, 0.25f}
        );

        private static final Float2FloatArrayMap _TROPICAL = new Float2FloatArrayMap(
                new float[]{1.00f, 0.90f, 0.80f, 0.00f},
                new float[]{1.00f, 0.75f, 0.50f, 0.25f}
        );
    }

    /*
            if (t < .25f) {
            return ModGeoTypes.COARSE_DIRT;
        } else if (t < .5f) {
            return ModGeoTypes.DIRT;
        } else if (t < .75f) {
            return ModGeoTypes.CLAY;
        } else {
            return GeoEnum.OXISOL;
        }
     */


}
