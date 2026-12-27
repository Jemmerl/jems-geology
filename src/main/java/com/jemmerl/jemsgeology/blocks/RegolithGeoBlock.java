package com.jemmerl.jemsgeology.blocks;

import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.geology.geotypes.GeoType;
import com.jemmerl.jemsgeology.init.ModBlocks;
import com.jemmerl.jemsgeology.init.ServerConfig;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.common.ToolType;

import javax.annotation.Nullable;

// Reminder to self to replicate anything done here in falling regolith... I'm sure there is a better way to do that
public class RegolithGeoBlock extends BaseGeoBlock {
    public RegolithGeoBlock(Properties properties, IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        super(properties, geoType, oreType, oreGrade);
    }

    @Nullable
    @Override
    public BlockState getToolModifiedState(BlockState state, World world, BlockPos pos, PlayerEntity player, ItemStack stack, ToolType toolType) {
        // todo optimise this logic :)
        if (ServerConfig.ALLOW_ORE_TILL.get() && getOreType().isTillable(getGrade()) && player.isSneaking() &&
                ((toolType == ToolType.HOE) || (toolType == ToolType.SHOVEL))) {
            if (ServerConfig.ORE_TILL_COOLDOWN.get() > 0) {
                if (player.getCooldownTracker().hasCooldown(stack.getItem())) return null;
                player.getCooldownTracker().setCooldown(stack.getItem(), ServerConfig.ORE_TILL_COOLDOWN.get());
            }

            Item oreItem = getOreType().getOreItem(getGrade());
            int amount = getOreType().getGeoLoot(getGrade()).getItemRange().generateInt(world.getRandom());
            ItemStack tilledOreStack = new ItemStack(oreItem, amount);

            //todo this is more of a toss, do a light drop inteadd

            double d0 = pos.getX() + 0.5;
            double d1 = pos.getY() + 1.1;
            double d2 = pos.getZ() + 0.5;

            double degree = Math.toRadians(world.rand.nextInt(360));
            double sin = Math.sin(degree);
            double cos = Math.cos(degree);

            ItemEntity itementity = new ItemEntity(world, d0, d1, d2, tilledOreStack);
            itementity.addVelocity(sin * 0.025D, 0.005, cos * 0.025D);
            world.playSound(player, pos, SoundEvents.ITEM_HOE_TILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
            world.addEntity(itementity);

            return ModBlocks.GEO_BLOCKS.get(getGeoType()).getBaseState();
        }

//        if (!getOreType().hasOre()) {
//            // path making and farm tilling
//            /*
//            if(toolType == ToolType.HOE) return HoeItem.getHoeTillingState(state);
//        else return toolType == ToolType.SHOVEL ? ShovelItem.getShovelPathingState(state) : null;
//             */
//        }

        return null;
    }

    // TODO have a map of ore types to hardness modifiers, used for calcrete, etc
}
