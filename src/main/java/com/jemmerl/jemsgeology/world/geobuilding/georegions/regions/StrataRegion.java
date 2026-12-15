package com.jemmerl.jemsgeology.world.geobuilding.georegions.regions;

import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.world.geobuilding.UnbakedGeo;
import com.jemmerl.jemsgeology.world.geobuilding.georegions.noise.InstStrataNoise;

import java.util.Random;

public class StrataRegion {

    // TODO this age/dev will depend on the type of strata region, especially for basement regions
    private final InstStrataNoise strataInstNoise;
    private final int baseAge;
    public final float aAngle;
    public final float bAngle;

    public StrataRegion(int seed, int avgBaseAge, int baseAgeDeviate) {
        Random random = new Random(seed);

        this.baseAge = avgBaseAge + (random.nextInt(baseAgeDeviate * 2) - baseAgeDeviate);
        strataInstNoise = new InstStrataNoise(seed - 113874636, 1, 100);

        // todo Make this configurable for regions to be usually crazy or flatter or whatever.
        this.aAngle = (float) Math.toRadians(random.nextInt(360)); // ROTATION ANGLE
        this.bAngle = (float) Math.toRadians(random.nextInt(90)+90); // ANGLE "UP" OFF PLANE
    }

    // This should always be implemented in a loop where uX/uZ can be calculated once per new x/z, instead of
    // every block.
    @Deprecated
    public UnbakedGeo getUnbakedGeo(int x, int y, int z) {
        double uX = x*Math.cos(aAngle)*Math.cos(bAngle);
        double uZ = z*Math.sin(aAngle)*Math.cos(bAngle);
        double uY = y*Math.sin(bAngle);
        int W = (int)Math.round(uX+uY+uZ);
        return getUnbakedGeo(W);
    }

    // TODO obviously.
    public UnbakedGeo getUnbakedGeo(int W) {
        IGeoType geoType = GeoEnum.BASALT;
        int ww = (Math.abs(W) / 15) % 3;
        if (ww == 0) {
            geoType = ModGeoTypes.ANORTHOSITE;
        } else if (ww == 1) {
            geoType = GeoEnum.GRAY_RHYOLITE;
        } else if (ww == 2) {
            geoType = ModGeoTypes.MARBLE;
        }

        return new UnbakedGeo(geoType);
    }
}
