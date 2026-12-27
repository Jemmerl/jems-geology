package com.jemmerl.jemsgeology.geology.geotypes;

import com.jemmerl.jemsgeology.JemsGeology;
import com.jemmerl.jemsgeology.init.geology.ModGeoProperties;
import com.jemmerl.jemsgeology.geology.geotypes.props.GeoProp;
import com.jemmerl.jemsgeology.geology.geotypes.props.HardGroup;
import com.jemmerl.jemsgeology.geology.ores.GeoLoot;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.WeatheringWrapper;
import net.minecraft.block.material.MaterialColor;

import java.util.EnumSet;
import java.util.Locale;

// Contain geotypes used directly in code
public enum GeoEnum implements IGeoType {

    // Empty -- NOTE: Defaults to Gray Rhyolite when applied to world
    EMPTY(GeoGroup.EMPTY, ModGeoProperties.EMPTY),

    // Sedimentary
    LATERITE(GeoGroup.SEDIMENTARY, ModGeoProperties.LATERITE),

    // Extrusive Igneous
    GRAY_RHYOLITE(GeoGroup.IGN_EXTRUSIVE, ModGeoProperties.GRAY_RHYOLITE),
    BASALT(GeoGroup.IGN_EXTRUSIVE, ModGeoProperties.BASALT),

    // Regolith
    OXISOL(GeoGroup.REGO_SOIL, ModGeoProperties.OXISOL);

    private final GeoGroup geoGroup;
    private final GeoProp geoProp;

    GeoEnum(GeoGroup geoGroup, GeoProp geoProp) {
        this.geoGroup = geoGroup;
        this.geoProp = geoProp;
    }

    @Override
    public String getModId() { return JemsGeology.MOD_ID; }
    @Override
    public String getName() { return toString().toLowerCase(Locale.ENGLISH).replace('$', '-'); }
    @Override
    public GeoProp getGeoProp() { return geoProp; }

    @Override
    public GeoGroup getGeoGroup() { return geoGroup; }
    @Override
    public GeoGroup.GeoGroupType getGeoGroupType() { return geoGroup.getGeoGroupType(); }
    @Override
    public HardGroup getHardGroup() { return geoProp.getHardness(); }
    @Override
    public MaterialColor getMaterialColor() { return geoProp.getMaterialColor(); }
    @Override
    public GeoLoot getGeoLoot() { return geoProp.getGeoLoot(); }
    @Override
    public IGeoType applyWeatheringFunct(WeatheringWrapper weathering) {
        return geoProp.getWeatherFunct().apply(weathering, this);
    }

    public static IGeoType fromString(String name) {
        return valueOf(name.toUpperCase(Locale.ENGLISH).replace('-', '$'));
    }

    public static EnumSet<GeoEnum> getNonEmpty() {
        return EnumSet.complementOf(EnumSet.of(EMPTY));
    }

}
