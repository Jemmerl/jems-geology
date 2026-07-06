package com.jemmerl.jemsgeology.world.geobuilding.georegions;

import com.jemmerl.jemsgeology.world.geobuilding.UnbakedGeo;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.noise.BasementRegionNoise;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.noise.BasementStrataRegionNoise;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.regions.AbstractBasementRegion;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.regions.BasementStrataRegion;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.regions.OrogenicBasementRegion;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.regions.StrataRegion;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import net.minecraft.util.math.BlockPos;

// Fills the basement with older igneous bodies and metamorphism. Default metamorphism is low-grade regional, but
// "empty" basement ign. regions may set the default grade to be higher. This represents older orogen or subduction
//  areas that have been eroded down and/or moved elsewhere.
public class BasementGenerator {

    public static final int AVG_BASEMENT_Y = 25;

    private static final int CACHE_SIZE = 5; // TODO size? 3 - 5 entries? more for concurrent use?? HANDLE CONCURRENTCY
    private static final Int2ObjectLinkedOpenHashMap<AbstractBasementRegion> basementRegionLRU = initRegionCache();
    private static final Int2ObjectLinkedOpenHashMap<StrataRegion> basementStrataLRU = initStrataCache();

    // TODO make the strata for basement regions independent of the basement region noise. aka, its own noise
    //  gen. that way adjacent orogeny regions can influence each-other. ALSO ALSO make basement regions a bit larger?

    public static void buildBasement(UnbakedGeo[][][] wrapperArray, short[][][] deformArray, BlockPos cornerPos) {
        boolean newXZA = true; // Gets set to false if X, Z, or the strata region (thus the angles, A) are changed.
        double uX = 0;
        double uZ = 0;
        int currStrataSeed = Integer.MIN_VALUE; // I do not believe this should ever equal the strata seed.
        StrataRegion currStrataRegion = new BasementStrataRegion(0, 1500, 1000);

        for (int x = 0; x < wrapperArray.length; x++) {
            for (int z = 0; z < wrapperArray[0].length; z++) {
                final int xP = cornerPos.getX() + x;
                final int zP = cornerPos.getZ() + z;
                newXZA = true;

                AbstractBasementRegion basementRegion = getCachedBasementRegion(xP, zP);

                // Deformation of strata upwards of the basement region
                basementRegion.buildDeformColumn(xP, zP, deformArray[x][z]);

                int basementLimit = Math.min(100, wrapperArray[0][0].length);

                //BasementRegionNoise.getBasementDepth(xP, zP)

                for (int y = 0; y < basementLimit; y++) {
                    UnbakedGeo unbakedGeo = basementRegion.getUnbakedGeo(xP, y, zP);

                    if (unbakedGeo.isEmpty()) {
                        int strataSeed = BasementStrataRegionNoise.getBasementStrataSeed(xP, y, zP);
                        if (strataSeed != currStrataSeed) {
                            newXZA = true;
                            currStrataRegion = basementStrataLRU.getAndMoveToFirst(strataSeed);
                            if (currStrataRegion == null) {
                                // TODO this age/dev will depend on the type of strata region, especially for basement regions
                                currStrataRegion = new BasementStrataRegion(strataSeed, 1500, 1000);
                                // get the region from the seed, since  not in LRU
                                putStrata(strataSeed, currStrataRegion);
                            }
                        }

                        if (newXZA) {
                            uX = xP*Math.cos(currStrataRegion.aAngle)*Math.cos(currStrataRegion.bAngle);
                            uZ = zP*Math.sin(currStrataRegion.aAngle)*Math.cos(currStrataRegion.bAngle);
                            newXZA = false;
                        }
                        double uy = y*Math.sin(currStrataRegion.bAngle);
                        int W = (int)Math.round(uX+uZ+uy);

                        unbakedGeo.merge(currStrataRegion.getUnbakedGeo(W)); //todo handle here or in strata region?
                    }

                    wrapperArray[x][z][y] = unbakedGeo;
                }
            }

        }
    }

    public static void buildBasementDeformOnly(short[][][] deformArray, BlockPos cornerPos) {
        for (int x = 0; x < deformArray.length; x++) {
            for (int z = 0; z < deformArray[0].length; z++) {
                final int xP = cornerPos.getX() + x;
                final int zP = cornerPos.getZ() + z;

                AbstractBasementRegion basementRegion = getCachedBasementRegion(xP, zP);
                basementRegion.buildDeformColumn(xP, zP, deformArray[x][z]);
            }
        }

    }


    private static AbstractBasementRegion getCachedBasementRegion(int xP, int zP) {
        int regionSeed = BasementRegionNoise.getBasementRegionSeed(xP, zP); // TODO regions are flat, fix??
        AbstractBasementRegion basementRegion = basementRegionLRU.getAndMoveToFirst(regionSeed);
        if (basementRegion == null) {
            basementRegion = basementRegionSelector(regionSeed);
            // get the region from the seed, since  not in LRU
            putBasement(regionSeed, basementRegion);
        }
        return basementRegion;
    }

    private static AbstractBasementRegion basementRegionSelector(int regionSeed) {
        return new OrogenicBasementRegion(regionSeed);
    }

    //////////////////////////////////
    //          CACHE STUFF         //
    //////////////////////////////////

    private static void putBasement(int regionSeed, AbstractBasementRegion region) {
        if (basementRegionLRU.size() >= CACHE_SIZE) {
            basementRegionLRU.removeLast();
        }
        basementRegionLRU.putAndMoveToFirst(regionSeed, region);
    }

    private static void putStrata(int strataSeed, StrataRegion strataRegion) {
        if (basementStrataLRU.size() >= CACHE_SIZE) {
            basementStrataLRU.removeLast();
        }
        basementStrataLRU.putAndMoveToFirst(strataSeed, strataRegion);
    }

//    private static void invalidateCache() {
//        regionLRU.clear(); // Always the same size, can reuse object :)
//        reloadCache = true;
//    }
//
//    private static void reloadCacheMap() {
//        reloadCache = false;
//    }

    private static Int2ObjectLinkedOpenHashMap<AbstractBasementRegion> initRegionCache() {
        Int2ObjectLinkedOpenHashMap<AbstractBasementRegion> c = new Int2ObjectLinkedOpenHashMap<>(CACHE_SIZE);
//        c.defaultReturnValue(-1);
        return c;
    }

    private static Int2ObjectLinkedOpenHashMap<StrataRegion> initStrataCache() {
        Int2ObjectLinkedOpenHashMap<StrataRegion> c = new Int2ObjectLinkedOpenHashMap<>(CACHE_SIZE);
//        c.defaultReturnValue(-1);
        return c;
    }

}
