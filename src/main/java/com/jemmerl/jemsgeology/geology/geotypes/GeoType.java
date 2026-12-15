package com.jemmerl.jemsgeology.geology.geotypes;

// JEM'S NOTES:
//    * The name "dolomite" was picked over "dolostone", because the same block will be used for both widespread
//      "dolostone" rocks and hydrothermal veins of dolomite. Additionally, the term "dolostone" isn't fully adopted.
//      Hopefully, the dolostone-loving geologists can forgive this decision made in the name of optimization!
//      Let it be known that I am a personal fan of separating the terms dolostone and dolomite!
//
//      Unlike dolomite/stone, limestone is unquestionably separable from calcite.
//      While they are both mainly calcium carbonate (CO3), there is a recognized difference-- limestone being
//      both the minerals calcite and aragonite (and usually some magnesium) and frequently formed from fossils.
//      For the sake of optimization, it should be noted that aragonite is conveniently omitted in the mod.
//      I suppose such is the fate of an unstable polymorph!



// Note: Laterites are most commonly clay-soils, but can be compacted into rocks, especially after exposure.
//  Laterite is a softer rock/soil, but dries when exposed.
// TODO most laterites are, well, lateritic. But do not forget karst bauxite (also laterites kinda)
//  also maybe rename laterite regolith manually to just laterite or laterite soil?

import com.jemmerl.jemsgeology.geology.geotypes.props.GeoProp;
import com.jemmerl.jemsgeology.geology.geotypes.props.HardGroup;
import com.jemmerl.jemsgeology.geology.ores.GeoLoot;
import com.jemmerl.jemsgeology.world.geobuilding.weathering.WeatheringWrapper;
import net.minecraft.block.material.MaterialColor;

import java.util.Collections;
import java.util.List;

public class GeoType implements IGeoType {
    private final String name;
    private final String mod_id;

    private final GeoProp geoProp;
    // oh right should this be in geoprop? should geoprop be re-done? i mean, ofc it hsoudl be
    private final GeoGroup geoGroup;

    public GeoType(String name, String mod_id, GeoGroup geoGroup, GeoProp geoProp) {
        this.name = name;
        this.mod_id = mod_id;
        this.geoGroup = geoGroup;
        this.geoProp = geoProp;
    }

    @Override
    public String getName() { return name; }
    @Override
    public String getModId() { return mod_id; }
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

    public static List<IGeoType> SIDE_TEXTURE_MODELS = Collections.emptyList();
}


//
////////////////////////////////////////
////              GETTERS             //
////////////////////////////////////////
//

//
//// TODO TEMP
//public float getHardnessAdj() {
//    return 0F;
//}
//public float getResistAdj() {
//    return 0F;
//}
//
////TODO may move to its own class down the line. or maybe remove all together, if stones become API'd like ores
//////////////////////////////////////
////              LISTS             //
//////////////////////////////////////
//
//// List of blocks with a different side texture
