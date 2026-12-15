package com.jemmerl.jemsgeology.api;

import com.jemmerl.jemsgeology.JemsGeology;
import com.jemmerl.jemsgeology.init.ServerConfig;
import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ReferenceLinkedOpenHashMap;

import java.util.*;

public class GeoTypeAPI {

    private static boolean registered = false;

    // Used during runtime.
    private static final Object2ReferenceLinkedOpenHashMap<String, IGeoType> REGISTERED = new Object2ReferenceLinkedOpenHashMap<>();
    private static final Map<String, IGeoType> GEO_TYPES = Collections.unmodifiableMap(REGISTERED);

    public static final Codec<IGeoType> CODEC = Codec.STRING.xmap(
            GEO_TYPES::get,
            IGeoType::getName
    );

    public static Map<String, IGeoType> getAllRegistryGeoTypes() {
        if (!registered) registered = registerGeoTypes();
        return GEO_TYPES;
    }

    public static Collection<IGeoType> getAllGeoTypes() {
        if (!registered) registered = registerGeoTypes();
        return GEO_TYPES.values();
    }

    private static boolean registerGeoTypes() {
        registerAll(Arrays.asList(GeoEnum.values()));
        registerAll(ModGeoTypes.getModOreTypes());
        return true;
    }

    // Should only be called inside this class, in "registerGeoTypes" via mixin injection.
    // Method is public for ease of mixin-ing.
    public static void registerAll(Collection<IGeoType> geoTypes) {
        geoTypes.forEach(GeoTypeAPI::register);
    }

    // Should only be called inside this class, in "registerGeoTypes" via mixin injection.
    // Method is public for ease of mixin-ing.
    // TODO need to do modid:name else mods could just break by another mod being present.
    //  or find a system better than returning null
    public static boolean register(IGeoType geoType) {
        String name = geoType.getName().toLowerCase(Locale.ENGLISH);
        if ((!Objects.equals(geoType.getModId(), JemsGeology.MOD_ID)) && Arrays.stream(GeoEnum.values()).anyMatch(e -> e.name().equals(name))) {
            JemsGeology.LOGGER.error("Stone add attempt named \"" + name + "\" from source: \"" + geoType.getModId()
                    + "\" attempted to override a protected JemGeology default stone. Naughty naughty!");
            return false;
        }
        // TODO what is the point of having protected stones if overriding is banished. Maybe redo system, discussed abv
        if (REGISTERED.containsKey(name)) {
            IGeoType conflictGeo = REGISTERED.get(name);
            JemsGeology.LOGGER.error("Stone add attempt named \"" + name + "\" from source: \"" + geoType.getModId()
                    + "\" is conflicting with stone \"" + name + "\" from source: \"" + conflictGeo.getModId() + "\"");
            return false;
        }
        REGISTERED.put(name, geoType);

        // DEBUG
        if (ServerConfig.DEBUG_ORE_REGISTRY.get()) {
            JemsGeology.LOGGER.info("Registered Stone named \"" + name + "\" from source: \"" + geoType.getModId() + "\"");
        }
        return true;
    }

    

}
