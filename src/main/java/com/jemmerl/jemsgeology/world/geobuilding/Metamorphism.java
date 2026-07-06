package com.jemmerl.jemsgeology.world.geobuilding;

import com.google.common.collect.Sets;
import com.jemmerl.jemsgeology.init.geology.geotypes.GeoType;
import com.jemmerl.jemsgeology.util.Pair;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Function;

public class Metamorphism {

    // regional meta temps = >100C
    // regional meta pressure = >0 MPA

    public final Function<Integer, Integer> barrovianPvT = t -> (1000*(t - 1000) / 7 ) + 200;

    // todo note lower pressures/temps needed to merge regional and contact meta


    // todo is this useful?
    public enum MetaGrade {
        VERYLOW,
        LOW,
        INTERMEDIATE,
        HIGH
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



