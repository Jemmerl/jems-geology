package com.jemmerl.jemsgeology.blocks;

import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import net.minecraft.block.BlockState;
import net.minecraftforge.common.extensions.IForgeBlock;

public interface IGeoBlock extends IForgeBlock {

    // Return ore state of block
    OreType getOreType();

    // Return grade state of block
    OreGrade getGrade();

    // Return the stone type of the block
    IGeoType getGeoType();

    // Converts one geoblock to another, preserving as much as possible
    BlockState swapGeoBlock(IGeoType target);

}
