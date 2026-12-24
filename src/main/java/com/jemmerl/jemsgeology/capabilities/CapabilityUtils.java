package com.jemmerl.jemsgeology.capabilities;

import com.jemmerl.jemsgeology.capabilities.world.watertable.IWaterTableCap;
import com.jemmerl.jemsgeology.capabilities.world.watertable.WaterTableCapability;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.util.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IWorld;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.util.LazyOptional;

import java.util.Optional;


public class CapabilityUtils {
    private static final Reference2ObjectOpenHashMap<RegistryKey<World>, Optional<IWaterTableCap>> CACHED_WT_CAPS = new Reference2ObjectOpenHashMap<>();
    public static void initWT_Cache() {
        CACHED_WT_CAPS.clear();
    }

    public static Optional<IWaterTableCap> getWorldWTCap(ServerWorld world) {
        Optional<IWaterTableCap> wtCapOptCached = CACHED_WT_CAPS.getOrDefault(world.getDimensionKey(), Optional.empty());
        if (wtCapOptCached.isPresent()) {
            return wtCapOptCached;
        }

        LazyOptional<IWaterTableCap> lzWt = world.getCapability(WaterTableCapability.WATER_TABLE_CAPABILITY);
        if (lzWt.isPresent()) {
            Optional<IWaterTableCap> wtCapOpt = Optional.of(lzWt.orElseThrow(()
                    -> new RuntimeException("JemsGeo water table capability is null in " + world.getDimensionKey().getLocation() + " at WT caching despite claiming present..")));
            CACHED_WT_CAPS.put(world.getDimensionKey(), wtCapOpt);
            return wtCapOpt;
        }

        return Optional.empty();
    }



    //ach overworld is unique in name anyway
    //no two dimension can have the same resourcelocation/resourcekey. The game will not allow it
    //level.dimension() gives Resourcekey<Level>. can do level.dimension().location() for resourcelocation
    //use the above instead of id as that can be fed to the level.getServer().getLevel(<ResourceKey>) to get a
    // dimension's level anywhere in code if you have a different level


    // Methods below used with permission from Geolosys (oitsjustjose)
    public static String toString(BlockPos pos) {
        return "[" + pos.getX() + "," + pos.getY() + "," + pos.getZ() + "]";
    }

    public static BlockPos fromString(String s) {
        String[] parts = s.replace("[", "").replace("]", "").split(",");
        return new BlockPos(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }
}
