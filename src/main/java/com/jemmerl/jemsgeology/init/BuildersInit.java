package com.jemmerl.jemsgeology.init;

import com.jemmerl.jemsgeology.capabilities.CapabilityUtils;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.RegolithBuilder;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.noise.BasementRegionNoise;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.noise.BasementStrataRegionNoise;

public class BuildersInit {
    public static boolean configured = false;
    private static int WORLD_SEED = 0;
    public static final int BUILD_LIMIT = 256;

    public static int getWorldSeed() { return WORLD_SEED; }

    // todo why did i change this to return soemthing? maybe omething about using it to update the noise seeds?
    public static boolean init(long seed) {
        initNoise(seed);
        initBuilderConfigs();
        CapabilityUtils.initWT_Cache();
        configured = true;
        return true;
    }

    private static void initNoise(long seed) {
        WORLD_SEED = (int)seed;
        BasementRegionNoise.initNoise(WORLD_SEED);
        BasementStrataRegionNoise.initNoise(WORLD_SEED);
        RegolithBuilder.initNoise(WORLD_SEED);
    }

    // Called to propagate (or update) geology builders with server config settings
    // Server world-gen settings really should not be changed once created, but the option is there.
    private static void initBuilderConfigs() {
        //e.g. the below will tell the regolith builder that it can go check the server config for new juicy detailss
        //RegolithBuilder.updateConfig();

    }
}
