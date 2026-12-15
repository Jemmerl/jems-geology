package com.jemmerl.jemsgeology.world.geobuilding.georegions.regions;

import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.util.RefWeightedProbPicker;
import com.jemmerl.jemsgeology.world.geobuilding.UnbakedGeo;

import java.util.HashMap;
import java.util.Random;

// Represents a weathered batholith.
public class BatholithBasementRegion extends AbstractBasementRegion {
    // TODO ore placement options
    // TODO this will eventually be data-created, including map / ores

    private static HashMap<IGeoType, Integer> buildMap() {
        HashMap<IGeoType, Integer> map = new HashMap<>();
        map.put(ModGeoTypes.DIORITE, 5);
        map.put(ModGeoTypes.GRANODIORITE, 8);
        map.put(ModGeoTypes.PINK_GRANITE, 23);
        map.put(ModGeoTypes.GRAY_GRANITE, 23);
        map.put(ModGeoTypes.WHITE_GRANITE, 23);
        map.put(ModGeoTypes.SYENITE, 7);
        map.put(ModGeoTypes.GABBRO, 1);
        map.put(ModGeoTypes.ANORTHOSITE, 10);
        return map;
    }

    private final IGeoType baseRock;
    private final int age;
    private final float scalingPerc;

    public BatholithBasementRegion(int seed) {
        super(seed);
        Random random = new Random(seed + 816622703);
        this.baseRock = new RefWeightedProbPicker<>(buildMap(), GeoEnum.EMPTY)
                .pickRandom(random);
        this.age = 100;
        this.scalingPerc = 1f - (0.55f + random.nextFloat() * (0.85f - 0.55f));

        float metaBound = (scalingPerc - 0.1f); // todo need multiple bounds for each metamorophism range

        // TODO random pick, age is all the same. Will be configurable with json built later,
        // but now and this use-case, should be older than the first ign intrusive step
    }

    @Override
    public int buildDeformColumn(int x, int z, short[] deformArrayColumn) {
        return 0;
    }

    @Override
    public UnbakedGeo getUnbakedGeo(int x, int y, int z) {
        //if within bound, baserock
        //if out bound but within contact, contact meta but empty,
        // else empty;

        //                float noise = Math.max(-getBasementRegionDistAVG(x, z, 10), 0f);
        //                noise *= noise;
        //
        //                float bathBound = 1f - (0.6f);
        //                float metaBound = (bathBound - 0.1f);
        //                int color = UtilMethods.remapColor(true, noise).getRGB();
        //
        //                if (noise > bathBound) {
        //                    color = Color.RED.getRGB();
        //                } else if (noise > metaBound) {
        //                    color = Color.PINK.getRGB();
        //                }

        //todo implement same system as prebious batholtihs

        return new UnbakedGeo(baseRock);
    }
}