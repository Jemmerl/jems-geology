package com.jemmerl.jemsgeology.geology.ores;

import com.jemmerl.jemsgeology.JemsGeology;
import com.jemmerl.jemsgeology.init.ModItems;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.Locale;
import java.util.Objects;

/* TODO
    - Rework ore to use a predicate system for drops. Or something more flexible.
    - Implement restriction modes, such as "regolith only". Base usage should be as minimal as possible, such as for
        duricretes and stone rock "ores". But addons could be more specific if they wanted.
    - Some ores are weathering byproducts only. Should it be manually restricted?
        - So far, unable to find an example. Limonite discredited.
    - Since we are reducing block amount with the regolith changes, can add chert as a rock (slightly red so it works as layers and as BIF?) and flint as an ore

 */

public class OreType /*implements IStringSerializable*/ {

    public static final OreType NONE = new OreType("none", JemsGeology.MOD_ID) {
        @Override
        public Item getOreItem(OreGrade grade) { return Items.AIR; }

        @Override
        public boolean hasOre() { return false; }
    };

    private final String name;
    private final String mod_id;

    private final boolean hasPoorOre;
    private final GeoLoot geoLoot;
    private final GeoLoot poorGeoLoot;
    private final OreTill tillable; // Can it be removed with a shovel or hoe?

    private final GeoPredicate geoPredicate;

    private OreType(String name, String mod_id) {
        this(name, mod_id, false, GeoLoot.EMPTY, GeoLoot.EMPTY, GeoPredicate.ALL, OreTill.NEVER);
    }

    // Simplify commonly used (by me ofc) code, but also easy to see on the registration page if it has poor ore or not
    public static OreType of(String name, String source, boolean hasPoorOre, GeoLoot geoLootBoth, GeoPredicate geoPredicate, OreTill tillable) {
        if (hasPoorOre) {
            return new OreType(name, source, true, geoLootBoth, geoLootBoth, geoPredicate, tillable);
        } else {
            return new OreType(name, source, false, geoLootBoth, GeoLoot.EMPTY, geoPredicate, tillable);
        }
    }

    public OreType(String name, String mod_id, boolean hasPoorOre, GeoLoot geoLoot, GeoLoot poorGeoLoot, GeoPredicate geoPredicate, OreTill tillable) {
        this.name = name.toLowerCase(Locale.ENGLISH);
        this.mod_id = mod_id;

        this.hasPoorOre = hasPoorOre;
        this.geoLoot = geoLoot;
        this.poorGeoLoot = poorGeoLoot;
        this.geoPredicate = geoPredicate;
        this.tillable = tillable;

        if (!hasPoorOre && poorGeoLoot.hasPresetDrop()) {
            JemsGeology.LOGGER.warn("OreType \"" + name + "\" from source \"" + mod_id + "\" has a pre-set poor ore item without enabling poor ore.");
        }
    }

    public String getName() { return name; }
    public String getModId() { return mod_id; }
    public boolean hasPoorOre() { return hasPoorOre; }
    public GeoPredicate getGeoPredicate() { return geoPredicate; }

    public boolean hasOre() {
        return true;
        //return !(this == OreType.NONE);
        //Objects.equals(name, "none")
    }

    // Assumes check has been done regarding poor grade availability, returns normal ore if poor is requested
    // but unavailable. Also assumes check for no ore has been done.
    public Item getOreItem(OreGrade grade) {
        return ModItems.ORE_ITEMS.get(this).getOreItem(grade == OreGrade.POOR).asItem();
    }

    public GeoLoot getGeoLoot(OreGrade grade) {
        return ((grade == OreGrade.POOR) && hasPoorOre) ? poorGeoLoot : geoLoot;
    }

    public boolean isTillable(OreGrade grade) {
        if (!hasOre()) return false;
        if (tillable == OreTill.ALWAYS) return true;
        return  ((tillable == OreTill.NOT_POOR) && (grade == OreGrade.NORMAL));
    }
}
