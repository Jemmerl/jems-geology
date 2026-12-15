package com.jemmerl.jemsgeology.world.geobuilding;

import java.util.function.Function;

public class Metamorphism {

    // TODO do not wipe metamorphic properties when applying, as most properties are a function of PEAK values

    // regional meta temps = >150C
    // regional meta pressure = >0 MPA

    public final Function<Integer, Integer> barrovianPvT = t -> (1000*(t - 1000) / 7 ) + 200;

    // todo note lower pressures/temps needed to merge regional and contact meta
    //  Additionally, contact metamorphism that occurs at significant depth in Earth may be indistinguishable from regional metamorphism

    public enum MetaFacie {
        DIAGENESIS,
        ZEOLITE,
        HORNFELS,
        PP,
        GREENSCHIST, // 300-500C,
        AMPHIBOLITE, // 500-750C, 7-8kb
        GRANULITE,
        BLUESCHIST,
        ECLOGITE
    }

    // TODO set this aside for now, major rabbit hole/incompelte
    // TODO simulate metasomatism distance using porosity of rocks?
    // Have a noise region around the intrusion, but the metasomic noise envelope is scaled differently depending on porosity
    // IMPLEMENTATION: assign an int "value" to the metasomatism that decreases away from the ign body, but is applied
    // assuming max porosity. If less porous, then subtract by a certain factor and only apply changes if >0.
    // more extreme changes could apply at higher values?
    // ISSUE: how to deal with less porous rock next to more porous rock?
    public enum MetaSomatism {
        NONE,
        DEHYDRATE, //use?
        CARBONIC,
        SILICIC,
        SODIC,
        POTASSIC,
        PROPYLITIC,
        PHYLLIC,
        ARGILLIC, // High-Sulfidation
        ADV_ARGILLIC,
        SERICITIC, // Low-Sulfidation --> How to indicate sericite???
        GREISEN
        // alkalai metasomatisn
    }






}



/* FUTURE NOTES:
* in oceans -> "the oceanic crust probably does not get
metamorphosed beyond amphibolite facies conditions
under most circumstances."


 */