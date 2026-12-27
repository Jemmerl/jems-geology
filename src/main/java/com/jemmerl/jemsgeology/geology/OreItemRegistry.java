package com.jemmerl.jemsgeology.geology;

import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.init.ModItems;
import net.minecraft.item.Item;

import java.util.function.Supplier;

public class OreItemRegistry {

    private final OreType oreType;
    private final Supplier<Item> oreItem;
    private final Supplier<Item> poorOreItem;

    public OreItemRegistry(OreType oreType) {
        this.oreType = oreType;
        this.oreItem = oreType.getGeoLoot(OreGrade.NORMAL).hasPresetDrop()
                ? oreType.getGeoLoot(OreGrade.NORMAL).getPresetDrop() : ModItems.registerOreItem(oreType);
        this.poorOreItem = (!oreType.hasPoorOre() || oreType.getGeoLoot(OreGrade.POOR).hasPresetDrop())
                ? oreType.getGeoLoot(OreGrade.POOR).getPresetDrop() : ModItems.registerPoorOreItem(oreType);
    }

    public Item getOreItem(boolean poorOre) {
        return ((poorOre && oreType.hasPoorOre()) ? poorOreItem : oreItem).get();
    }

}
