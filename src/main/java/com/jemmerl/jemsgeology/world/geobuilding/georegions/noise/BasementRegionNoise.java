package com.jemmerl.jemsgeology.world.geobuilding.georegions.noise;

import com.jemmerl.jemsgeology.init.BuildersInit;
import com.jemmerl.jemsgeology.util.UtilMethods;
import com.jemmerl.jemsgeology.util.noise.FastNoiseLite;

// TODO BOARD
// 1st - finalize basic metamorphosism methods/class. move from enum to range of values, with methods that select
//  from that range of values
// 2nd - implement VERY basic strata for the basement rock. randomize strata tilt. make all sedimentary
// 3rd - begin implementing regions. begin with batholiths, as that has been done already. note, watch for origin of
//  previously seen bug?

// Used to generate the regions basement geology can be in.
public class BasementRegionNoise {
    private static FastNoiseLite basementCellNoise = new FastNoiseLite();
    private static FastNoiseLite basementDistNoise = new FastNoiseLite();
    private static FastNoiseLite basementWarp = new FastNoiseLite();

    private static FastNoiseLite basementBoundaryRegional = new FastNoiseLite();
    private static FastNoiseLite basementBoundaryLocal = new FastNoiseLite();
    private static FastNoiseLite basementBoundaryLocalFluct = new FastNoiseLite();

    private static final int BASEMENT_BASE_HEIGHT = 25;

    public static int getBasementRegionSeed(int x, int z) {
        return BuildersInit.getWorldSeed() + Math.round(getRawBasementRegionNoise(x, z, false) * 100000);
    }

    public static float getBasementRegionDist(int x, int z) {
        return getRawBasementRegionNoise(x, z, true);
    }

    public static float getBasementRegionDistAVG(int x, int z, int R) {
        float sumAvg = 0f;
        for (int ix = -R; ix <= R; ix+=R) {
            for (int iz = -R; iz <= R; iz+=R) {
                float gaussKernel = UtilMethods.gaussKernel3[(ix+R)/R][(iz+R)/R];
                sumAvg += (getBasementRegionDist(x+ix, z+iz) * gaussKernel);
            }
        }
        return sumAvg;
    }

    private static float getRawBasementRegionNoise(int x, int z, boolean dist) {
        FastNoiseLite.Vector2 v2 = new FastNoiseLite.Vector2(x, z);
        basementWarp.DomainWarp(v2);
        return (dist ? basementDistNoise : basementCellNoise).GetNoise(v2.x, v2.y);
    }

    public static int getBasementDepth(int x, int z) {
        float localFluctNoise = (basementBoundaryLocalFluct.GetNoise(x, z) + 1f) * 0.5f;
        localFluctNoise *= localFluctNoise * localFluctNoise;
        return Math.round(BASEMENT_BASE_HEIGHT
                + (80 * basementBoundaryRegional.GetNoise(x, z))
                + (20 * basementBoundaryLocal.GetNoise(x, z) * localFluctNoise));
    }

    public static void initNoise(long seed) {
        // Basement type region noise
        basementCellNoise = new FastNoiseLite(((int)seed) + 436102);
        basementCellNoise.SetNoiseType(FastNoiseLite.NoiseType.Cellular);
        basementCellNoise.SetRotationType3D(FastNoiseLite.RotationType3D.None);
        basementCellNoise.SetFractalType(FastNoiseLite.FractalType.None);
        basementCellNoise.SetCellularDistanceFunction(FastNoiseLite.CellularDistanceFunction.Euclidean);
        basementCellNoise.SetCellularReturnType(FastNoiseLite.CellularReturnType.CellValue);
        basementCellNoise.SetCellularJitter(0.65f);
        basementCellNoise.SetFrequency(0.0012f);

        basementDistNoise = new FastNoiseLite(((int)seed) + 436102);
        basementDistNoise.SetNoiseType(FastNoiseLite.NoiseType.Cellular);
        basementDistNoise.SetRotationType3D(FastNoiseLite.RotationType3D.None);
        basementDistNoise.SetFractalType(FastNoiseLite.FractalType.None);
        basementDistNoise.SetCellularDistanceFunction(FastNoiseLite.CellularDistanceFunction.Euclidean);
        basementDistNoise.SetCellularReturnType(FastNoiseLite.CellularReturnType.Distance);
        basementDistNoise.SetCellularJitter(0.65f);
        basementDistNoise.SetFrequency(0.0012f);

        basementWarp = new FastNoiseLite(((int)seed) - 3449);
        basementWarp.SetDomainWarpType(FastNoiseLite.DomainWarpType.OpenSimplex2);
        basementWarp.SetRotationType3D(FastNoiseLite.RotationType3D.None);
        basementWarp.SetDomainWarpAmp(120f);
        basementWarp.SetFrequency(0.006f);
        basementWarp.SetFractalType(FastNoiseLite.FractalType.None);

        // Basement weathering height noise
        basementBoundaryRegional = new FastNoiseLite((int)seed);
        basementBoundaryRegional.SetNoiseType(FastNoiseLite.NoiseType.ValueCubic);
        basementBoundaryRegional.SetFrequency(0.0005f);

        basementBoundaryLocal = new FastNoiseLite((int)seed - 1088822);
        basementBoundaryLocal.SetNoiseType(FastNoiseLite.NoiseType.OpenSimplex2S);
        basementBoundaryLocal.SetFrequency(0.0150f);

        basementBoundaryLocalFluct = new FastNoiseLite((int)seed + 10329);
        basementBoundaryLocalFluct.SetNoiseType(FastNoiseLite.NoiseType.ValueCubic);
        basementBoundaryLocalFluct.SetFrequency(0.001f);
    }
}
