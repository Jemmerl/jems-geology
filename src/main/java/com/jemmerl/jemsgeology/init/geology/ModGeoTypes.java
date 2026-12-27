package com.jemmerl.jemsgeology.init.geology;

import com.jemmerl.jemsgeology.JemsGeology;
import com.jemmerl.jemsgeology.geology.geotypes.GeoGroup;
import com.jemmerl.jemsgeology.geology.geotypes.GeoType;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.geotypes.props.GeoProp;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;

import java.util.Set;
import java.util.stream.Collectors;

public class ModGeoTypes {

    private static final ObjectOpenHashSet<IGeoType> DEFERRED_REGISTRY = new ObjectOpenHashSet<>();

//    // Sedimentary
    public static final IGeoType CHALK = makeGeoType("chalk", GeoGroup.SEDIMENTARY, ModGeoProperties.CHALK);
    public static final IGeoType LIMESTONE = makeGeoType("limestone", GeoGroup.SED_EVAPORITE, ModGeoProperties.LIMESTONE);
//    //todo ^ gray limestone
//    //todo black limestone
//    //todo brown/tan limestone
    public static final IGeoType DOLOMITE = makeGeoType("dolomite", GeoGroup.SED_EVAP_HYDRO, ModGeoProperties.DOLOMITE);
    public static final IGeoType CALCITE = makeGeoType("calcite", GeoGroup.SED_EVAP_HYDRO, ModGeoProperties.CALCITE);
    public static final IGeoType ROCKSALT = makeGeoType("rocksalt", GeoGroup.SED_EVAPORITE, ModGeoProperties.ROCKSALT);
    public static final IGeoType GYPSUM = makeGeoType("gypsum", GeoGroup.SED_EVAPORITE, ModGeoProperties.GYPSUM);
    public static final IGeoType MARLSTONE = makeGeoType("marlstone", GeoGroup.SEDIMENTARY, ModGeoProperties.MARLSTONE);
    public static final IGeoType SHALE = makeGeoType("shale", GeoGroup.SEDIMENTARY, ModGeoProperties.SHALE);
    public static final IGeoType LIMY_SHALE = makeGeoType("limy_shale", GeoGroup.SEDIMENTARY, ModGeoProperties.LIMY_SHALE);
    public static final IGeoType SANDSTONE = makeGeoType("sandstone", GeoGroup.SEDIMENTARY, ModGeoProperties.SANDSTONE);
    public static final IGeoType RED_SANDSTONE = makeGeoType("red_sandstone", GeoGroup.SEDIMENTARY, ModGeoProperties.RED_SANDSTONE);
    public static final IGeoType ARKOSE = makeGeoType("arkose", GeoGroup.SEDIMENTARY, ModGeoProperties.ARKOSE);
    public static final IGeoType GREYWACKE = makeGeoType("greywacke", GeoGroup.SEDIMENTARY, ModGeoProperties.GREYWACKE);
//    //todo orthoquartzite? -> ssimilar in properties to quartzite due to being very pure quartz THEN silicified
    public static final IGeoType MUDSTONE = makeGeoType("mudstone", GeoGroup.SEDIMENTARY, ModGeoProperties.MUDSTONE);
    public static final IGeoType CLAYSTONE = makeGeoType("claystone", GeoGroup.SEDIMENTARY, ModGeoProperties.CLAYSTONE);
    public static final IGeoType SILTSTONE = makeGeoType("siltstone", GeoGroup.SEDIMENTARY, ModGeoProperties.SILTSTONE);
    public static final IGeoType CONGLOMERATE = makeGeoType("conglomerate", GeoGroup.SEDIMENTARY, ModGeoProperties.CONGLOMERATE);
    public static final IGeoType LIGNITE_COAL = makeGeoType("lignite_coal", GeoGroup.SEDIMENTARY, ModGeoProperties.LIGNITE_COAL);
    public static final IGeoType SUBBITUMINOUS_COAL = makeGeoType("sub-bituminous_coal", GeoGroup.SEDIMENTARY, ModGeoProperties.SUB$BITUMINOUS_COAL);
    public static final IGeoType BITUMINOUS_COAL = makeGeoType("bituminous_coal", GeoGroup.SEDIMENTARY, ModGeoProperties.BITUMINOUS_COAL);
    public static final IGeoType ANTHRACITE_COAL = makeGeoType("anthracite_coal", GeoGroup.SEDIMENTARY, ModGeoProperties.ANTHRACITE_COAL);
    /*LATERITE ENUM*/

//
//    // Hydrothermal
    public static final IGeoType QUARTZ = makeGeoType("quartz", GeoGroup.HYDROTHERMAL, ModGeoProperties.QUARTZ);
//
//    // Extrusive Igneous
    /*GREY_RHYOLITE ENUM*/ // TODO gray rhyolite will be the "minecraft stone" analog, used in structure block replacements
    public static final IGeoType PINK_RHYOLITE = makeGeoType("pink_rhyolite", GeoGroup.IGN_EXTRUSIVE, ModGeoProperties.PINK_RHYOLITE);
    public static final IGeoType DACITE = makeGeoType("dacite", GeoGroup.IGN_EXTRUSIVE, ModGeoProperties.DACITE);
    public static final IGeoType ANDESITE = makeGeoType("andesite", GeoGroup.IGN_EXTRUSIVE, ModGeoProperties.ANDESITE);
    public static final IGeoType TRACHYTE = makeGeoType("trachyte", GeoGroup.IGN_EXTRUSIVE, ModGeoProperties.TRACHYTE);
    /*BASALT ENUM*/
    public static final IGeoType SCORIA = makeGeoType("scoria", GeoGroup.IGN_EJECTA, ModGeoProperties.SCORIA);
    public static final IGeoType RHYOLITIC_TUFF = makeGeoType("rhyolitic_tuff", GeoGroup.IGN_EJECTA, ModGeoProperties.RHYOLITIC_TUFF);
    public static final IGeoType TRACHYTIC_TUFF = makeGeoType("trachytic_tuff", GeoGroup.IGN_EJECTA, ModGeoProperties.TRACHYTIC_TUFF);
    public static final IGeoType ANDESITIC_TUFF = makeGeoType("andesitic_tuff", GeoGroup.IGN_EJECTA, ModGeoProperties.ANDESITIC_TUFF);
    public static final IGeoType BASALTIC_TUFF = makeGeoType("basaltic_tuff", GeoGroup.IGN_EJECTA, ModGeoProperties.BASALTIC_TUFF);
    public static final IGeoType ULTRAMAFIC_TUFF = makeGeoType("ultramafic_tuff", GeoGroup.IGN_EJECTA, ModGeoProperties.ULTRAMAFIC_TUFF);
    // TODO maybe reduce to felsic, mafic, and ultramafic tuff...?
    //  At least, remove a lot of ores from these? maybe?

//
//    // Intrusive Igneous
    public static final IGeoType DIORITE = makeGeoType("diorite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.DIORITE);
    public static final IGeoType GRANODIORITE = makeGeoType("granodiorite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.GRANODIORITE);
    public static final IGeoType PINK_GRANITE = makeGeoType("pink_granite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.GRANITE);
    public static final IGeoType GRAY_GRANITE = makeGeoType("gray_granite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.GRANITE);
    public static final IGeoType WHITE_GRANITE = makeGeoType("white_granite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.GRANITE);
    public static final IGeoType SYENITE = makeGeoType("syenite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.SYENITE);
    public static final IGeoType GABBRO = makeGeoType("gabbro", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.GABBRO);
    public static final IGeoType ANORTHOSITE = makeGeoType("anorthosite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.ANORTHOSITE);
    public static final IGeoType DIABASE = makeGeoType("diabase", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.DIABASE);
    public static final IGeoType PERIDOTITE = makeGeoType("peridotite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.PERIDOTITE);
    public static final IGeoType KIMBERLITE = makeGeoType("kimberlite", GeoGroup.IGN_INTRUSIVE, ModGeoProperties.KIMBERLITE);
//
//    // Igneous Extrusive AND Intrusive
    public static final IGeoType CARBONATITE = makeGeoType("carbonatite", GeoGroup.IGN_BOTH, ModGeoProperties.CARBONATITE);
//
//    //TODO when there are multiple kinds of meta. rock that can form from a source (marl can be hornfel or amphibolite)
//    //  then use regional values to pick
//
//    // Metamorphic
    public static final IGeoType QUARTZITE = makeGeoType("quartzite", GeoGroup.METAMORPHIC, ModGeoProperties.QUARTZITE);
    public static final IGeoType SERPENTINITE = makeGeoType("serpentinite", GeoGroup.METAMORPHIC, ModGeoProperties.SERPENTINITE);
//    //todo soapstone
//    //todo greenstone??
    public static final IGeoType GREENSCHIST = makeGeoType("greenschist", GeoGroup.METAMORPHIC, ModGeoProperties.GREENSCHIST);
    public static final IGeoType SCHIST = makeGeoType("schist", GeoGroup.METAMORPHIC, ModGeoProperties.SCHIST);
    public static final IGeoType PHYLLITE = makeGeoType("phyllite", GeoGroup.METAMORPHIC, ModGeoProperties.PHYLLITE);
    public static final IGeoType SLATE = makeGeoType("slate", GeoGroup.METAMORPHIC, ModGeoProperties.SLATE);
    public static final IGeoType GNEISS = makeGeoType("gneiss", GeoGroup.METAMORPHIC, ModGeoProperties.GNEISS);
    public static final IGeoType AMPHIBOLITE = makeGeoType("amphibolite", GeoGroup.METAMORPHIC, ModGeoProperties.AMPHIBOLITE); // NOTE: Metamorphosed basaltic (diabase, gabbro)
    public static final IGeoType MARBLE = makeGeoType("marble", GeoGroup.METAMORPHIC, ModGeoProperties.MARBLE); //todo white marble
//    // todo gray marble (TO BE USED FOR DOLOMITE)
    public static final IGeoType PELITIC_HORNFELS = makeGeoType("pelitic_hornfels", GeoGroup.METAMORPHIC, ModGeoProperties.PELITIC_HORNFELS);
    public static final IGeoType CARBONATE_HORNFELS = makeGeoType("carbonate_hornfels", GeoGroup.METAMORPHIC, ModGeoProperties.CARBONATE_HORNFELS);
    public static final IGeoType MAFIC_HORNFELS = makeGeoType("mafic_hornfels", GeoGroup.METAMORPHIC, ModGeoProperties.MAFIC_HORNFELS);
    public static final IGeoType METACONGLOMERATE = makeGeoType("metaconglomerate", GeoGroup.METAMORPHIC, ModGeoProperties.METACONGLOMERATE);
    public static final IGeoType GREISEN = makeGeoType("greisen", GeoGroup.METAMORPHIC, ModGeoProperties.GREISEN);
//    public static final IGeoType BLUESCHIST = makeGeoType("blueschist", GeoGroup.METAMORPHIC, ModGeoProperties.BLUESCHIST);
//    public static final IGeoType ECLOGITE = makeGeoType("eclogite", GeoGroup.METAMORPHIC, ModGeoProperties.ECLOGITE);
    // migmatite??
    // TODO not sure if I really want these extreme metamorphics. uncommon and not exciting gameplay wise


    // TODO how to handle the topsoils of grassy, podzol, and mycelium?
//
//    // Stable Regolith
    public static final IGeoType LOAM_SOIL = makeGeoType("loam_soil", GeoGroup.REGO_SOIL, ModGeoProperties.DIRT);
    public static final IGeoType SANDY_SOIL = makeGeoType("sandy_soil", GeoGroup.REGO_SOIL, ModGeoProperties.DIRT);
    public static final IGeoType CLAYEY_SOIL = makeGeoType("clayey_soil", GeoGroup.REGO_SOIL, ModGeoProperties.DIRT);
    public static final IGeoType LIMY_SOIL = makeGeoType("limy_soil", GeoGroup.REGO_SOIL, ModGeoProperties.DIRT);
    public static final IGeoType PEAT = makeGeoType("peat", GeoGroup.REGO_SOIL, ModGeoProperties.DIRT);
    public static final IGeoType COARSE_DIRT = makeGeoType("coarse_dirt", GeoGroup.REGO_SOIL, ModGeoProperties.COARSE_DIRT);
    public static final IGeoType CLAY = makeGeoType("clay", GeoGroup.REGO_CLAY, ModGeoProperties.CLAY);
    /*OXISOL ENUM*/

//
//    // Falling Regolith
    public static final IGeoType SAND = makeGeoType("sand", GeoGroup.REGO_SANDY, ModGeoProperties.SAND);
    public static final IGeoType RED_SAND = makeGeoType("red_sand", GeoGroup.REGO_SANDY, ModGeoProperties.RED_SAND);
    public static final IGeoType PINK_SAND = makeGeoType("pink_sand", GeoGroup.REGO_SANDY, ModGeoProperties.PINK_SAND);
    public static final IGeoType BLACK_SAND = makeGeoType("black_sand", GeoGroup.REGO_SANDY, ModGeoProperties.BLACK_SAND);
    public static final IGeoType WHITE_SAND = makeGeoType("white_sand", GeoGroup.REGO_SANDY, ModGeoProperties.WHITE_SAND);
    public static final IGeoType GRAVEL = makeGeoType("gravel", GeoGroup.REGO_GRAVEL, ModGeoProperties.GRAVEL);
    public static final IGeoType DUNE_SAND = makeGeoType("dune_sand", GeoGroup.DESERT_SAND, ModGeoProperties.DUNE_SAND);
    public static final IGeoType GYPSUM_SAND = makeGeoType("gypsum_sand", GeoGroup.DESERT_SAND, ModGeoProperties.GYPSUM_SAND);





    //////////////////////////////////////
    //          REGISTRY METHODS        //
    //////////////////////////////////////

    private static IGeoType makeGeoType(String name, GeoGroup geoGroup, GeoProp geoProp) {
        GeoType geoType = new GeoType(name, JemsGeology.MOD_ID, geoGroup, geoProp);
        DEFERRED_REGISTRY.add(geoType);
        return geoType;
    }

    // Needed because SOMEONE *glares at the entire language of Java* doesn't want to class load when I grab this set.
    // How dare it try to be optimized and stuff. Ugh.
    // Oh, also, it needs to be down here for static init order. UUGH.
    public static Set<IGeoType> getModGeoTypes() {
        return DEFERRED_REGISTRY;
    }

    // If i eveer EVER find a use for  thi that cant b done with "if (geoType.getGeoGroup().isRegolith()) continue;"
    // thn thi can stay. otherwise, delete this later
    @Deprecated
    public static Set<IGeoType> getModGeoTypesOnlyStone() {
        return DEFERRED_REGISTRY.stream().filter(igt -> (igt.getGeoGroupType() == GeoGroup.GeoGroupType.STONE)).collect(Collectors.toSet());
    }

    public static void init() {}

//
//    /*
//o
//•	Bright white sand (calcite/aragonite) + limey gravels
//•	Yellow sand (Quartz) + Sandy gravels
//o
//
//     */
//
/// / Use this instead of values to avoid EMPTY
//public static final Set<GeoType> ALL_GEOTYPES = Sets.immutableEnumSet(EnumSet.complementOf(EnumSet.of(GeoType.EMPTY)));
//public static final Set<GeoType> ALL_STONE_GEOTYPES = Sets.immutableEnumSet(GeoGroup.getAllGeoTypesIn(GeoGroup.STONES));
//

}
