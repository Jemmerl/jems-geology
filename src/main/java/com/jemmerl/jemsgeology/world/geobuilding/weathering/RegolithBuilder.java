package com.jemmerl.jemsgeology.world.geobuilding.weathering;

import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.geotypes.props.GeoProp;
import com.jemmerl.jemsgeology.util.Pair;
import com.jemmerl.jemsgeology.util.noise.FastNoiseLite;
import com.jemmerl.jemsgeology.world.geobuilding.UnbakedGeo;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.IBiomeReader;
import net.minecraft.world.ISeedReader;
import net.minecraft.world.gen.Heightmap;

import java.util.Random;

// use potential to get depth, then apply soil gradient map over the resulting depth. two passes, unfortunately




/* Notes and Assumptions:
- All weathering surfaces are treated as non-paleosurfaces (meaning regolith is generally
    generated as thicker in valleys than on hilltops)
- As final heights of mountain/hill features are expensive to calculate from existing terrain (and since other mods
    may change the average heights of various features), slope (and maybe local/profile curvature) is the main factor
- Climate is assumed to be stable in an area forever. Aka, if it is currently a desert, it always was. Sorry, Sahara.
*/


public class RegolithBuilder {
    private static FastNoiseLite regolithDepthNoise = new FastNoiseLite();
    
    private static final int MIN_UPLAND_DEPTH = 0;
    private static final int MAX_UPLAND_DEPTH = 0;
    private static final int MIN_LOWLAND_DEPTH = 1;
    private static final int MAX_LOWLAND_DEPTH = 1;

    private static final int SEA_LEVEL = 63;
    private static final int UPLAND_BOUNDARY_Y = SEA_LEVEL + 30;

    // O - (humus, rich organic) -> 1 ... rarely. usually just things like leaf litter. may need a special grass block, as its usually a few inch thick
    private static final int BASE_A = 1; // topsoil, mixed mainly inorganic with some organic... aka vanilla dirt
    // E - (eluviated, leached material (no organics, clay) thats mainly sand/silt) -> ... probably not worth simulating
    private static final int BASE_B = 1; // subsoil, rich in minerals from A/E with less humus
    private static final int BASE_C = 3; // parent material, poorly weathered rocky regolith
    private static final int TOTAL_REGOLITH_DEPTH = BASE_A + BASE_B + BASE_C;

    // TODO the climate stuff is chunk based, try to separate and cache for the entire run? dont need to recalc
    //  biomes every column, tho potential will need to be
    public static void buildRegolith(UnbakedGeo[][][] wrapperArray, IBiomeReader world, BlockPos cornerPos, Random rand) {
        for (int x = 0; x < wrapperArray.length; x++) {
            for (int z = 0; z < wrapperArray[0].length; z++) {
                int adjX = cornerPos.getX()+x;
                int adjZ = cornerPos.getZ()+z;
                int surfaceHeight = world.getHeight(Heightmap.Type.OCEAN_FLOOR_WG, adjX, adjZ);

                ChunkPos cPos = new ChunkPos(new BlockPos(adjX, 0, adjZ));
                boolean FLAG = (adjX == 0) && (adjZ == 0) && (cPos.x%10 == 0) && (cPos.z%10 == 0);

                WeatheringWrapper weatheringWrapper = RegolithBuilder.getWeathering(world, adjX, adjZ);

                //each biome weathering type is recored for the 5x5 sample and put into a weighted map
                // for each block, sample at random to pick the graient?
                // not perfect, will needd redone, but a good start

                // Use potential and a target depth (assumess all blocks are 16 potential)
                // calculate depth% based on target blocks, no longer potential%
                // if softer blocks cause deeper than target, keep depth% at 0%  (or 100% if flip definition)


                int currPotential = weatheringWrapper.potential;
                if (currPotential <= 0) break;
                ///tp Dev -2661 80 -2126

                for (int y = surfaceHeight; y > 0; y--) {
                    IGeoType currGeoType = wrapperArray[x][z][y].getGeoType();
                    GeoProp currGeoProp = currGeoType.getGeoProp();
                    currPotential -= currGeoProp.getWeatherResist(); //TODO pass climate info for stones like limestone
                    weatheringWrapper.potentPercent = Math.max((1f - ((surfaceHeight-y) / weatheringWrapper.blockDepth)), 0f);

                    WeatheringClimateType type = weatheringWrapper.weightedClimates.pickRandom(rand); //remove debug
                    weatheringWrapper.chem2physRatio = type.getRegoType(weatheringWrapper.potentPercent);

                    if (FLAG) System.out.println("Y: " + y + ", Potent%: " + weatheringWrapper.potentPercent +
                            ", Climate: " + type.toString() + ", ratio: " + weatheringWrapper.chem2physRatio);

                    wrapperArray[x][z][y].setGeoType(currGeoProp.getWeatherFunct().apply(weatheringWrapper, currGeoType));
                    if (currPotential <= 0) break;
                }
            }
        }

    }


    public static WeatheringWrapper getWeathering(ISeedReader world, BlockPos pos) {
        return getWeathering(world, pos.getX(), pos.getZ());
    }


    //IBiomeReader

    // Provides the available "force" of weathering, which gets consumed by geotypes based on their hardness
    //  (or resistance to the specific weathering, in the case of carbonates like limestone in arid regions)
    // The chem to phys weathering ratio is used to decide the specific weathering cases above!
    // The basic average is 16 potential per block.
    public static WeatheringWrapper getWeathering(IBiomeReader world, int x, int z) {
        RawWeatheringWrapper rWW = EnvironmentConditionProvider.getAvgClimate(world, x, z);

        float chem = 1.4f-1.3f/(1+(float)Math.pow(2,(5*rWW.rain-3.5f))); // Based on RAINFALL
        float phys = 0.8f/(1+(float)Math.pow(2,(-100f*rWW.temp+60)))+0.2f; // Based on TEMPERATURE
        float avgBlockDepth = (float) Math.ceil(50*phys*chem*(rWW.rain/(rWW.rain+0.01))*rWW.temp) + 2f;

        int potential = Math.round(16*(avgBlockDepth + 3f * regolithDepthNoise.GetNoise(x, z)));

        // TODO NEED SLOPES AND STUFF

        return rWW.bake(avgBlockDepth, potential);
    }


    //TODO make this bi-modal. Big noise pluss small noise
    public static void initNoise(long seed) {
        regolithDepthNoise = new FastNoiseLite(((int)seed) + 436102);
        regolithDepthNoise.SetNoiseType(FastNoiseLite.NoiseType.OpenSimplex2S);
        regolithDepthNoise.SetRotationType3D(FastNoiseLite.RotationType3D.None);
        regolithDepthNoise.SetFractalType(FastNoiseLite.FractalType.None);
        regolithDepthNoise.SetFrequency(0.004f);
    }


}
