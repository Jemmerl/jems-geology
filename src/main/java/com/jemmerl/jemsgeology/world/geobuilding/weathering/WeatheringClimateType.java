package com.jemmerl.jemsgeology.world.geobuilding.weathering;

public enum WeatheringClimateType {
    ARID(new Float[][]{}),
    TUNDRA(new Float[][]{}),
    BOREAL(new Float[][]{}),
    TEMPERATE(new Float[][]{}),
    TROPICAL(DIST.trop);

    Float[][] floats;

    WeatheringClimateType(Float[][] floats) {
        this.floats = floats;
    }

    public static WeatheringClimateType get(float temp, float rain) {
        float climateVal = ((float) Math.sqrt(rain))*temp*temp*2.5f-0.01f;
        if (climateVal < 0f) return ARID;
        if (climateVal < 0.2f) return TUNDRA;
        if (climateVal < 0.45f) return BOREAL;
        if (climateVal < 0.75f) return TEMPERATE;
        return TROPICAL;
    }

    public Float[][] getDist() { return this.floats; }
    public float getRegoType(float perc) {
        return this.floats[Math.round(perc*100)][1];
    }

    private static class DIST {
        private static final Float[][] trop = {
                {0.1f, 1f},
                {0.2f, 2f},
                {0.3f, 3f}
        };
    }


}
