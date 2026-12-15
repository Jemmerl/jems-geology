package com.jemmerl.jemsgeology.geology.geotypes.props;

import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.GeoLoot;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.WeatheringWrapper;
import net.minecraft.block.material.MaterialColor;

import java.util.function.BiFunction;

public class GeoProp {
    // all hard or soft geotypes should have a "cobble" block.

    private final HardGroup hardGroup;
    private final MaterialColor color;
    private final GeoLoot geoLoot; // TODO rework this eventually. ugh
    private final int weatherResist;
    private final BiFunction<WeatheringWrapper, IGeoType, IGeoType> weatherFunct;
//    private final Function<MetaWrapper, GeoType> metaFunction;

    public GeoProp(HardGroup hardGroup, MaterialColor color, GeoLoot geoLoot, int weatherResist, BiFunction<WeatheringWrapper, IGeoType, IGeoType> weatherFunct/*, Function<MetaWrapper, GeoType> metaFunction*/) {
        this.hardGroup = hardGroup;
        this.color = color;
        this.geoLoot = geoLoot;
        this.weatherResist = weatherResist;
        this.weatherFunct = weatherFunct;
//        this.metaFunction = metaFunction;
    }

    public GeoProp(HardGroup hardGroup, MaterialColor color, int weatherResist, BiFunction<WeatheringWrapper, IGeoType, IGeoType> weatherFunct/*, Function<MetaWrapper, GeoType> metaFunction*/) {
        this.hardGroup = hardGroup;
        this.color = color;
        this.geoLoot = GeoLoot.BASIC_ROCKS;
        this.weatherResist = weatherResist;
        this.weatherFunct = weatherFunct;
//        this.metaFunction = metaFunction;
    }

    public HardGroup getHardness() { return hardGroup; }
    public MaterialColor getMaterialColor() { return color; }
    public GeoLoot getGeoLoot() { return geoLoot; }
    public int getWeatherResist() { return weatherResist; }
    public BiFunction<WeatheringWrapper, IGeoType, IGeoType> getWeatherFunct() { return weatherFunct; }

    public float getHardnessAdj() {
        return 0F;
    }
    public float getResistAdj() {
        return 0F;
    }

}
