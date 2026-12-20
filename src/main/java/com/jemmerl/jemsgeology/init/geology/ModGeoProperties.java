package com.jemmerl.jemsgeology.init.geology;

import com.jemmerl.jemsgeology.geology.geotypes.props.GeoProp;
import com.jemmerl.jemsgeology.geology.geotypes.props.HardGroup;
import com.jemmerl.jemsgeology.geology.ores.GeoLoot;
import com.jemmerl.jemsgeology.init.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.loot.ConstantRange;
import net.minecraft.loot.RandomValueRange;

public class ModGeoProperties {

    // also, add a property for ore weathering? certain minerals will not survive saproite weathering, like garnet

    // Empty
    public static final GeoProp EMPTY = new GeoProp(HardGroup.FRAGILE, MaterialColor.PURPLE, GeoLoot.EMPTY, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    //About 20% to 25% of sedimentary rock is carbonate rock, and most of this is limestone.[4][3] The remaining carbonate rock is mostly dolomite
    // Sedimentary
    public static final GeoProp CHALK = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING/*, GeoProperties.CHALK_META*/);
    public static final GeoProp LIMESTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp DOLOMITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp CALCITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ROCKSALT = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, new GeoLoot(RandomValueRange.of(2,5), ModItems.ROCKSALT_ORE), GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GYPSUM = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, new GeoLoot(RandomValueRange.of(2,5), ModItems.GYPSUM_ORE), GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp MARLSTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SHALE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp LIMY_SHALE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SANDSTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp RED_SANDSTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ARKOSE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GREYWACKE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp MUDSTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp CLAYSTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SILTSTONE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp CONGLOMERATE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp LIGNITE_COAL = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, new GeoLoot(RandomValueRange.of(1,3), ModItems.LIGNITE_COAL_ORE), GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SUB$BITUMINOUS_COAL = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, new GeoLoot(RandomValueRange.of(2,4), ModItems.SUBBITUMINOUS_COAL_ORE), GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp BITUMINOUS_COAL = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, new GeoLoot(RandomValueRange.of(3,5), ModItems.BITUMINOUS_COAL_ORE), GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ANTHRACITE_COAL = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, new GeoLoot(RandomValueRange.of(3,5), ModItems.ANTHRACITE_COAL_ORE), GENERIC_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp LATERITE = new GeoProp(HardGroup.HARD, MaterialColor.DIRT, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Hydrothermal
    public static final GeoProp QUARTZ = new GeoProp(HardGroup.HARD, MaterialColor.QUARTZ, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Extrusive Igneous
    public static final GeoProp GRAY_RHYOLITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    // TODO gray rhyolite will be the "minecraft stone" analog, used in structure block replacements
    public static final GeoProp PINK_RHYOLITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp DACITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ANDESITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp TRACHYTE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp BASALT = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SCORIA = new GeoProp(HardGroup.SOFT, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp RHYOLITIC_TUFF = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp TRACHYTIC_TUFF = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ANDESITIC_TUFF = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp BASALTIC_TUFF = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ULTRAMAFIC_TUFF = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Intrusive Igneous
    public static final GeoProp DIORITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GRANODIORITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GRANITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SYENITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GABBRO = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ANORTHOSITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp DIABASE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp PERIDOTITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp KIMBERLITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Both Igneous
    public static final GeoProp CARBONATITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, IGN_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Metamorphic
    public static final GeoProp QUARTZITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SERPENTINITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GREENSCHIST = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SCHIST = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp PHYLLITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp SLATE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GNEISS = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp AMPHIBOLITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp MARBLE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp PELITIC_HORNFELS = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp CARBONATE_HORNFELS = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp MAFIC_HORNFELS = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp METACONGLOMERATE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp GREISEN = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp BLUESCHIST = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp ECLOGITE = new GeoProp(HardGroup.HARD, MaterialColor.STONE, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Stable Regolith
    public static final GeoProp DIRT = new GeoProp(HardGroup.FRAGILE, MaterialColor.DIRT,
            new GeoLoot(ConstantRange.of(1), Blocks.DIRT::asItem), META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp COARSE_DIRT = new GeoProp(HardGroup.FRAGILE, MaterialColor.DIRT,
            new GeoLoot(ConstantRange.of(1), Blocks.COARSE_DIRT::asItem), META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp CLAY = new GeoProp(HardGroup.FRAGILE, MaterialColor.DIRT,
            new GeoLoot(ConstantRange.of(1), Blocks.CLAY::asItem), META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);
    public static final GeoProp OXISOL = new GeoProp(HardGroup.FRAGILE, MaterialColor.DIRT, META_RES(), ModWeatheringFuncts.GENERIC_WEATHERING);

    // Falling Regolith
    public static final GeoProp SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND,
            new GeoLoot(ConstantRange.of(1), Blocks.SAND::asItem), META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp RED_SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND,
            new GeoLoot(ConstantRange.of(1), Blocks.RED_SAND::asItem), META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp PINK_SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND, META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp BLACK_SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND, META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp WHITE_SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND, META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp GRAVEL = new GeoProp(HardGroup.FRAGILE, MaterialColor.DIRT,
            new GeoLoot(ConstantRange.of(1), Blocks.GRAVEL::asItem), META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp DUNE_SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND, META_RES(), ModWeatheringFuncts.NO_WEATHERING);
    public static final GeoProp GYPSUM_SAND = new GeoProp(HardGroup.FRAGILE, MaterialColor.SAND, META_RES(), ModWeatheringFuncts.NO_WEATHERING);


    /*////////////////////////////////////////////////////////////////////////////////////////////////////////////*/

    // TODO what should the resistance of regoliths be? Shouldnt be needeed, as should never be used, buuut stillllllllll
    public static int GENERIC_RES() { return 16; }
    public static int IGN_RES() { return 18; }
    public static int META_RES() { return 24; }

    /*////////////////////////////////////////////////////////////////////////////////////////////////////////////*/


// this loser will always be null because loading order.
//    public static Function<MetaWrapper, IGeoType> CHALK_META = (m) -> ((MetaWrapper)m).temp > 300 ? ModGeoTypes.MARBLE : ModGeoTypes.CHALK;
}


// have different mappings for weathering types (chemical, phyical, etc), and have the dominant type (or lack of type) decide what path to use
//