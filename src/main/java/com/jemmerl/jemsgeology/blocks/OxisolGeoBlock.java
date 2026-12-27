package com.jemmerl.jemsgeology.blocks;

import com.jemmerl.jemsgeology.capabilities.CapabilityUtils;
import com.jemmerl.jemsgeology.capabilities.world.watertable.IWaterTableCap;
import com.jemmerl.jemsgeology.capabilities.world.watertable.WaterTableCapability;
import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.LightType;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.util.LazyOptional;

import java.util.Optional;
import java.util.Random;

// Represents the oxisols, namely ferralsols ("laterite") and plinthosol
// For the sake of the number of blocks, these are combined.
// These oxisols harden, generally irreversibly, when dried and exposed to air.
// This happens naturally at the surface creating a form of ironstone--which is another poorly / widely defined term like "laterite"
// I use "laterite" for that hardened form due to its association with laterite bricks for construction
public class OxisolGeoBlock extends RegolithGeoBlock {
    public OxisolGeoBlock(Properties properties, IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        super(properties, geoType, oreType, oreGrade);
    }

    private static final float HARDEN_CHANCE = 0.3f; //30% chance to harden

    @Override
    public boolean ticksRandomly(BlockState state) { return true; }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        if ((random.nextFloat() > HARDEN_CHANCE)
                || (!isSurfaceExposed(worldIn, pos))
                || isTouchingWater(worldIn, pos)) return;
        worldIn.setBlockState(pos, swapGeoBlock(GeoEnum.LATERITE), 2);
    }

    private static boolean isSurfaceExposed(ServerWorld world, BlockPos blockPosIn) {
        return world.getLightFor(LightType.SKY, blockPosIn.up()) >= (world.getMaxLightLevel() - 1);
    }

    // This is a more expensive check, but should only happen after the very rare surface exposed AND random chance
    // conditions are cleared-- so the large amount of underground blocks will not run it.
    private static boolean isTouchingWater(ServerWorld world, BlockPos pos) {
        BlockPos.Mutable blockpos$mutable = pos.toMutable();
        for(Direction direction : Direction.values()) {
            BlockState blockstate = world.getBlockState(blockpos$mutable);
            if (direction != Direction.DOWN || isWater(blockstate)) {
                blockpos$mutable.setAndMove(pos, direction);
                blockstate = world.getBlockState(blockpos$mutable);
                if (isWater(blockstate) && !blockstate.isSolidSide(world, pos, direction.getOpposite())) {
                    return true;
                }
            }
        }

        return isBelowWT(world, pos);
    }

    private static boolean isWater(BlockState state) {
        return state.getFluidState().isTagged(FluidTags.WATER);
    }

    private static boolean isBelowWT(ServerWorld world, BlockPos pos) {
        Optional<IWaterTableCap> optionalWTCap = CapabilityUtils.getWorldWTCap(world);
        if (optionalWTCap.isPresent()) {
            IWaterTableCap wtCap = optionalWTCap.get();
            return (pos.getY() <= wtCap.getWTHeight(pos.getX(), pos.getZ(), world));
        }
        return false;
    }

//    @Override
//    public float getPlayerRelativeBlockHardness(BlockState state, PlayerEntity player, IBlockReader worldIn, BlockPos pos) {
//        return super.getPlayerRelativeBlockHardness(state, player, worldIn, pos) * (isBelowWT(worldIn, pos) ? 1f : 2f);
//    }
}
