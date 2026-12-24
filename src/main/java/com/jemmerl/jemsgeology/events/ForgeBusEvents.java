package com.jemmerl.jemsgeology.events;

import com.jemmerl.jemsgeology.JemsGeology;
import com.jemmerl.jemsgeology.capabilities.CapabilityUtils;
import com.jemmerl.jemsgeology.capabilities.world.watertable.IWaterTableCap;
import com.jemmerl.jemsgeology.capabilities.world.watertable.WaterTableCapability;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import javax.annotation.Nonnull;
import java.util.Optional;

@Mod.EventBusSubscriber(modid = JemsGeology.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeBusEvents {

    @SubscribeEvent
    public static void updateWTDelta(@Nonnull final TickEvent.WorldTickEvent event) {
        //TODO TEMP to disable
        if (true) return;

        World world = event.world;
        if (event.side.isClient() || !(world instanceof ServerWorld)) return;

        if (world.getDimensionKey().getLocation().toString().equals("minecraft:overworld") && (event.phase == TickEvent.Phase.END)) {
            // Every 2.5 minutes
            if ((world.getGameTime() % 600) == 0) {
                long TS = System.currentTimeMillis();

                Optional<IWaterTableCap> optionalWTCap = CapabilityUtils.getWorldWTCap((ServerWorld) world);
                if (!optionalWTCap.isPresent()) {
                    JemsGeology.LOGGER.error("JemsGeo Water Table capability is null in \"updateWTDelta\" tick event...");
                    return;
                }
                IWaterTableCap wtCap = optionalWTCap.get();

                wtCap.updateWTMap(world);
                long TE = System.currentTimeMillis();
                System.out.println("Ran for: " + (TE-TS) + " ms");

                if (world.getGameTime() > 0) {
                    wtCap.reqPumpWater(new ChunkPos(0, 0), world, 40, true);
//                    cap.reqPumpWater(new ChunkPos(2, 0), world, 10, false);
//                    cap.reqPumpWater(new ChunkPos(0, 0), world, 13, false);
//                    cap.reqPumpWater(new ChunkPos(-2, -1), world, 10, false);
                }
            }
        }
    }
}
