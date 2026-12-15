package com.jemmerl.jemsgeology.world.geobuilding.weathering;

import com.jemmerl.jemsgeology.util.Pair;
import com.jemmerl.jemsgeology.util.UtilMethods;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.IWorld;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public class WeatheringConditionProvider {

    // Jem's Note: Vanilla biomes' temp/rainfall values do not necessarily track with real life. This method
    //              is used as a trade-off of realism and compatibility with custom biomes.
    //              (Except savannas. That needs fixed. 0 rainfall? Nah.)
    //              (AND SWAMPS. WAY TOO MUCH. THEY ARE NOT RAINFORESTS.)

    private static final int BIOME_RAD = 5;

    // get slope/gradient here

    // Returns 0f to 1f for both temp and rainfall
    public static Pair<Float, Float> getAvgClimate(IWorld world, ChunkPos cPos) {
        return getAvgClimate(world, cPos.asBlockPos().add(7, 0, 7));
    }

    public static Pair<Float, Float> getAvgClimate(IWorld world, int x, int z) {
        return getAvgClimate(world, new BlockPos(x, 60, z));
    }

    public static Pair<Float, Float> getAvgClimate(IWorld world, BlockPos pos) {
        float tempAvg = 0f;
        float rainAvg = 0f;
        //5x5
        for (int ix = -2; ix < 3; ix++) {
            for (int iz = -2; iz < 3; iz++) {
                Biome biome = world.getBiome(pos.add((ix*16), 0, (iz*16)));
                float gaussKernel = UtilMethods.gaussKernel5[(ix+2)][(iz+2)];
                tempAvg += (getBiomeTemp(biome) * gaussKernel);
                rainAvg += (getBiomeDownfall(biome) * gaussKernel);
            }
        }

        // 3x3
        /*
        for (int ix = -BIOME_RAD; ix <= BIOME_RAD; ix+=BIOME_RAD) {
            for (int iz = -BIOME_RAD; iz <= BIOME_RAD; iz+=BIOME_RAD) {
                Biome biome = world.getBiome(pos.add((ix*16), 0, (iz*16)));
                float gaussKernel = UtilMethods.gaussKernel3[(ix+BIOME_RAD)/BIOME_RAD][(iz+BIOME_RAD)/BIOME_RAD];
                tempAvg += (getBiomeTemp(biome) * gaussKernel);
                rainAvg += (getBiomeDownfall(biome) * gaussKernel);
            }
        }
         */

        return new Pair<>(tempAvg, rainAvg);
    }

    // 0 for least rainfall, 1 for most --> does not need remapping, vanilla returns 0 to 1
    // Savannas having 0 rainfall is a problem though, needs manually adjusted. Swamps have way too much, too.
    // If other mods add biomes that break this pattern, we will have an ISSUE.
    private static float getBiomeDownfall(Biome biome) {
        if (biome.getCategory() == Biome.Category.SAVANNA) return 0.15f;
        if (biome.getCategory() == Biome.Category.SWAMP) return 0.60f;
        return biome.getDownfall();
    }

    // 0 for lowest temp (-1), 1 for highest (2) --> needs remapping, vanilla returns -1 to 2
    // If other mods add biomes that break this pattern, we will have a PROBLEM.
    private static float getBiomeTemp(Biome biome) {
        return (biome.getTemperature() + 1) / 3f;
    }
}
