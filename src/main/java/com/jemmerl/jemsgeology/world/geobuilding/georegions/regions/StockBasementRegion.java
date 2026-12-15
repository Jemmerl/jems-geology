package com.jemmerl.jemsgeology.world.geobuilding.georegions.regions;

import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.util.RefWeightedProbPicker;
import com.jemmerl.jemsgeology.world.geobuilding.UnbakedGeo;

import java.util.HashMap;
import java.util.Random;

// Represents a weathered upper stock (of a batholith).
public class StockBasementRegion extends AbstractBasementRegion {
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

    public StockBasementRegion(int seed) {
        super(seed);
        this.baseRock = new RefWeightedProbPicker<>(buildMap(), GeoEnum.EMPTY)
                .pickRandom(new Random(seed + 816622703));
        this.age = 100;
        this.scalingPerc = .5f;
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


        return new UnbakedGeo(baseRock);
    }
}