package com.jemmerl.jemsgeology.world.geobuilding.georegions.noise;

import com.jemmerl.jemsgeology.init.BuildersInit;
import com.jemmerl.jemsgeology.util.noise.FastNoiseLite;

// Used to generate the overarching DEFAULT unique basement strata formation areas.
// Some basement regions may override this to represent the emplacement of a foreign strata area.
// Compared to "ceiling" strata region noise, areas are much more deformed and may even be separated.
// Changes between regions may be more abrupt, with individual "cells" being smaller
public class BasementStrataRegionNoise {

    private static FastNoiseLite basementStrataRegionNoise = new FastNoiseLite();
    private static FastNoiseLite basementStrataWarp = new FastNoiseLite();

    public static int getBasementStrataSeed(int x, int y, int z) {
        FastNoiseLite.Vector3 v3 = new FastNoiseLite.Vector3(x, y*.25f, z);
        basementStrataWarp.DomainWarp(v3);
        return BuildersInit.getWorldSeed() + Math.round(basementStrataRegionNoise.GetNoise(v3.x, v3.z) * 1000000);
    }

    public static void initNoise(long seed) {
        basementStrataRegionNoise = new FastNoiseLite((int)seed - 645357447);
        basementStrataRegionNoise.SetNoiseType(FastNoiseLite.NoiseType.Cellular);
        basementStrataRegionNoise.SetRotationType3D(FastNoiseLite.RotationType3D.None);
        basementStrataRegionNoise.SetFractalType(FastNoiseLite.FractalType.None);
        basementStrataRegionNoise.SetCellularDistanceFunction(FastNoiseLite.CellularDistanceFunction.Hybrid);
        basementStrataRegionNoise.SetCellularReturnType(FastNoiseLite.CellularReturnType.CellValue);
        basementStrataRegionNoise.SetCellularJitter(0.65f);
        basementStrataRegionNoise.SetFrequency(0.004f);

        basementStrataWarp = new FastNoiseLite((int)seed + 64533484);
        basementStrataWarp.SetDomainWarpType(FastNoiseLite.DomainWarpType.OpenSimplex2);
        basementStrataWarp.SetRotationType3D(FastNoiseLite.RotationType3D.None);
        basementStrataWarp.SetDomainWarpAmp(60f);
        basementStrataWarp.SetFrequency(0.001f);
        basementStrataWarp.SetFractalType(FastNoiseLite.FractalType.None);
    }

}
