package com.jemmerl.jemsgeology.geology.geotypes;

import com.jemmerl.jemsgeology.geology.geotypes.props.GeoProp;
import com.jemmerl.jemsgeology.geology.geotypes.props.HardGroup;
import com.jemmerl.jemsgeology.geology.ores.GeoLoot;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.WeatheringWrapper;
import net.minecraft.block.BlockState;
import net.minecraft.block.material.MaterialColor;

public interface IGeoType {

    String getName();
    String getModId();

    GeoProp getGeoProp();
    GeoGroup getGeoGroup();
    GeoGroup.GeoGroupType getGeoGroupType();
    MaterialColor getMaterialColor();
    HardGroup getHardGroup();
    GeoLoot getGeoLoot();

    IGeoType applyWeatheringFunct(WeatheringWrapper weathering);

}
