package com.jemmerl.jemsgeology.world.geobuilding.weathering;

import com.jemmerl.jemsgeology.util.RefWeightedProbPicker;
import net.minecraft.util.math.BlockPos;

public class WeatheringWrapper {


// eg. limestone weathers slower in arid regions, but sandstone weathers faster due to being weak to
    // so, functions need to reflect that somehow

    ////////////////// use ratio and total potential you moron it works perfectly and is the best solution you dingus

    public float chem2physRatio;
    public float potentPercent = 1f; // Remaining % strength for weathering - represents physical weathering bolstered by chemical
//    public final WeatheringClimateType climateType;
    public final RefWeightedProbPicker<WeatheringClimateType> weightedClimates;
    public final float blockDepth;
    public int potential;

//    public WeatheringWrapper(float chem2physRatio, WeatheringClimateType climateType) {
//        this.chem2physRatio = chem2physRatio;
//        this.climateType = climateType;
//    }

    public WeatheringWrapper(float chem2physRatio, RefWeightedProbPicker<WeatheringClimateType> weightedClimates, float blockDepth, int potential) {
        this.chem2physRatio = chem2physRatio; // TODO is this obsolete? NOT FOR TESTING IT ISNT LFG
        this.weightedClimates = weightedClimates;
        this.blockDepth = blockDepth;
        this.potential = potential;
    }

    // Various clay minerals as ore in saprolite/soil? Myabe have a general "clay" sediment, with purer clays as ores.
    //      Illite, bentonite (smectite, Montmorillonite), and kaolin


    //https://www.tumblr.com/the-gneiss-blog/124965547769/strakhovs-model


    //https://etda.libraries.psu.edu/catalog/22514
    // climate conditions affect regolith depth less on slopes, at least in temperate
    // "Across these sites, ridgetop regolith depth increases with temperature from north to south (35 – 632 cm).
    // Regolith depth on slopes, however, vary less than ridgetop sites and range from 52–86 cm across the Appalachian sites.
    // Thus, climate appears to have a larger effect on the thickness and residence time of regolith on the ridgetop than on the slope.

    // Using Na as a proxy for plagioclase feldspar weathering, the extent of Na depletion at the soil surface
    // (estimated using the mass transfer coefficient) increases from 20% in Wales and Pennsylvania to 100% Na depletion
    // at the surface in Puerto Rico. These observations are consistent with a transition from kinetically-limited
    // weathering in the north, where weathering rates are limited by mineral dissolution kinetics, to transport-limited
    // weathering in Puerto Rico, where weathering rates are limited by the removal of weathered material"

    //https://www.researchgate.net/publication/235239812_Where_fast_weathering_creates_thin_regolith_and_slow_weathering_creates_thick_regolith
    //A priori, we predicted that the regolith on diabase would be thicker than on granite because the dominant
    // mineral (feldspar) in the diabase weathers faster than its granitic counterpart. However, weathering advanced
    // 20Â deeper into the granite than the diabase. Such porosity allows pervasive advection and deep oxidation in the granite.
    // These observations may explain why regolith worldwide is thicker on felsic compared to mafic rock under similar conditions.

    //https://www.sciencedirect.com/science/article/abs/pii/S0016706113001122
    // Older areas (paleo-surfaces) have thicker regolith in hills and less towards valleys
    //  - they are being weathered away, versus actively created, and already have regolith
    // The opposite is true in newer surfaces
    //  - They have more regolith in valleys, as hills are being weathered away and the sediment is being deposited
    // down the slope.


    //https://www.physicalgeography.co.uk/rocks-weathering
    /*
    Steeper slopes allow the removal of talus and therefore further weathering to continue. This cannot happen on
    shallower slopes. However, if the slope is too steep, water will runoff and therefore medium slope angles are
    the most susceptible to weathering. Aspect (the direction the slope faces) is also important. South-facing slopes
     are usually warmer than north-facing slopes and this results in more freeze-thaw weathering on the north-facing
     slopes and greater rates of physical weathering.
     */


    /*
    Diagram representing the Strakhov Model that correlates the type of alteration (allitization, monosialittization,
    bisiallitization and podzolization) with the climate and the type of vegetation. Mean annual temperatures,
    pluviometry rates and relative thickness of profile soils are indicated. Modified after Strakhov (1967) and
    Huston and Wolverton (2009). Allitization, which is relative to the kaolinite and gibbsite formation, occurs
    mainly in tropical and equatorial regions where precipitations (> 1500 mm/yr) and the temperatures
    (average > 20°C) are high to very high. Also, in these regions, the vegetation is dense and well developed.
    The presence of rainforests implies high evapo-transpiration rates and very high litter fall, thus high organic matter
     content in soils. Weathering rates are elevated and dissolution of minerals is forced. All cations are leached,
     as well as silica. Only iron (III) and aluminum remain in the top soil horizons, participating in the
     formation of iron oxides, gibbsite and kaolinite. The typical soils formed are oxisols and ferralsols,
     characterized by a red color and a significant thickness; these are also classified as bauxitic laterites
     */


    //https://doc.esri.com/en/arcgis-pro/latest/tool-reference/spatial-analyst/how-curvature-works.html



}
