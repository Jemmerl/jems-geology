package com.jemmerl.jemsgeology.blocks;

import com.jemmerl.jemsgeology.geology.geotypes.GeoType;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.init.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;

public class FracturedGeoBlock extends Block implements IGeoBlock {

    private final GeoType geoType;

    public FracturedGeoBlock(Properties properties, GeoType geoType) {
        super(properties);
        this.geoType = geoType;
    }

    @Override
    public OreType getOreType() {
        return OreType.NONE;
    }

    @Override
    public OreGrade getGrade() {
        return OreGrade.NONE;
    }

    @Override
    public GeoType getGeoType() {
        return geoType;
    }

    // TODO Likely always true. Empty may not need to, but should become filled if below WT. If can handle w/o
    //  random ticking, then do so, as empty blocks do not pull, only filled ones will push.
    @Override
    public boolean ticksRandomly(BlockState state) {
        return super.ticksRandomly(state);
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        super.randomTick(state, worldIn, pos, random);
    }

    @Override
    public BlockState swapGeoBlock(IGeoType target) {
        return ModBlocks.GEO_BLOCKS.get(target).getBaseState();
    }
}
