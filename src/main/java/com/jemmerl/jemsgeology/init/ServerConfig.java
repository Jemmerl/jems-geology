package com.jemmerl.jemsgeology.init;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.common.ForgeConfigSpec;

import java.nio.file.Path;

public class ServerConfig {
    public static ForgeConfigSpec SERVER_SPEC;

    // Interaction Options
    private static final boolean allowOreTilling = true; // Default true
    private static final int oreTillingCooldown = 20; // Default 20 ticks

    // Stone Property Options
    private static final int stoneHardnessMultiplier = 1;
    private static final int stoneDepthMultiplier = 1;
    private static final int stoneDepthMultiplierStart = 50;

    // Quarrying and Mining Options
    private static final boolean disableSilktouch = true;
    private static final boolean disableFortune = false;

    // Vanilla World-gen Options
    private static final boolean disableWaterLakes = true;
    private static final boolean disableLavaLakes = true;
    private static final boolean disableWaterSprings = true;
    private static final boolean disableLavaSprings = true;
    private static final boolean disableMineshafts = true;
    private static final boolean disableFossils = true;

    // Debug Options
    private static final boolean debugOreRegistry = true; // Debug ore-type registration methods/API - Default false
    private static final boolean debugFeatureRemover = false; // Debug the biome vanilla feature remover - Default false
    private static final boolean debugBoulderFeature = true; // Debug the boulder feature when placing - Default false


    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Interaction Options
    public static ForgeConfigSpec.BooleanValue ALLOW_ORE_TILL;
    public static ForgeConfigSpec.IntValue ORE_TILL_COOLDOWN;

    // Stone Property Options
    public static ForgeConfigSpec.IntValue STONE_HARD_MULT;
    public static ForgeConfigSpec.IntValue STONE_DEPTH_MULT;
    public static ForgeConfigSpec.IntValue STONE_DEPTH_MULT_START;

    // Quarrying and Mining Options
    public static ForgeConfigSpec.BooleanValue DISABLE_SILK;
    public static ForgeConfigSpec.BooleanValue DISABLE_FORTUNE;

    // Vanilla World-gen Options
    public static ForgeConfigSpec.BooleanValue DISABLE_WATER_LAKES;
    public static ForgeConfigSpec.BooleanValue DISABLE_LAVA_LAKES;
    public static ForgeConfigSpec.BooleanValue DISABLE_WATER_SPRINGS;
    public static ForgeConfigSpec.BooleanValue DISABLE_LAVA_SPRINGS;
    public static ForgeConfigSpec.BooleanValue DISABLE_MINESHAFTS;
    public static ForgeConfigSpec.BooleanValue DISABLE_FOSSILS;

    // Debug Options
    public static ForgeConfigSpec.BooleanValue DEBUG_ORE_REGISTRY;
    public static ForgeConfigSpec.BooleanValue DEBUG_FEATURE_REMOVER;
    public static ForgeConfigSpec.BooleanValue DEBUG_BOULDER_FEATURE;


    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////


    static {
        final ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        //////////////////////////////////
        //      INTERACTION OPTIONS     //
        //////////////////////////////////

        builder.push("Gameplay Interaction Options");
        ALLOW_ORE_TILL = builder.comment("Allow shovels and hoes to till some ores out of regolith? - Default true")
                .define("allowOreTilling", allowOreTilling);
        ORE_TILL_COOLDOWN = builder.comment("Tool cooldown time in ticks when tilling ore out of regolith - Default 0 ticks")
                .defineInRange("oreTillingCooldown", oreTillingCooldown, 0, 100);
        builder.pop();


        /////////////////////////////////////
        //      STONE PROPERTY OPTIONS     //
        /////////////////////////////////////

        builder.push("Stone Property Options");
        STONE_HARD_MULT = builder.comment("hardness multiplier, set to 1 to disable")
                .defineInRange("stoneHardnessMultiplier", stoneHardnessMultiplier, 1, 2);
        STONE_DEPTH_MULT = builder.comment("depth multiplier, recommended 20, 1 to disable")
                .defineInRange("stoneDepthMultiplier", stoneDepthMultiplier, 1, 2);
        STONE_DEPTH_MULT_START = builder.comment("depth multiplier start, recommended y=50")
                .defineInRange("stoneDepthMultiplierStart", stoneDepthMultiplierStart, 0, 65535);
        builder.pop();


        ///////////////////////////////////////
        //      QUARRYING/MINING OPTIONS     //
        ///////////////////////////////////////

        builder.push("Quarrying and Mining Options");
        DISABLE_SILK = builder.comment("Disable silktouch enchantment on geo-stone blocks? Forces needing a quarrying tool - Default true")
                .define("disableSilktouch", disableSilktouch);
        DISABLE_FORTUNE = builder.comment("Disable fortune enchantment on geo-stone blocks? Default - false")
                .define("disableFortune", disableFortune);
        builder.pop();


        ////////////////////////////////////////
        //      VANILLA WORLD-GEN OPTIONS     //
        ////////////////////////////////////////

        // TODO Null comment for config option Vanilla World-Gen Options, this is invalid and may be disallowed in the future
        builder.push("Vanilla World-Gen Options");
        DISABLE_WATER_LAKES = builder.comment().define("disableWaterLakes", disableWaterLakes);
        DISABLE_LAVA_LAKES = builder.comment().define("disableLavaLakes", disableLavaLakes);
        DISABLE_WATER_SPRINGS = builder.comment().define("disableWaterSprings", disableWaterSprings);
        DISABLE_LAVA_SPRINGS = builder.comment().define("disableLavaSprings", disableLavaSprings);
        DISABLE_MINESHAFTS = builder.comment().define("disableMineshafts", disableMineshafts);
        DISABLE_FOSSILS = builder.comment().define("disableFossils", disableFossils);
        builder.pop();


        ////////////////////////////////
        //      DEBUGGING OPTIONS     //
        ////////////////////////////////

        builder.push("Debug Options");
        DEBUG_ORE_REGISTRY = builder.comment("Debug ore-type registration methods/API - Default false")
                        .define("debugOreRegistry", debugOreRegistry);
        DEBUG_FEATURE_REMOVER = builder.comment("Debug the biome vanilla feature remover - Default false")
                .define("debugFeatureRemover", debugFeatureRemover);
        DEBUG_BOULDER_FEATURE = builder.comment("Debug the boulder feature when placing - Default false")
                        .define("debugBoulderFeature", debugBoulderFeature);
        builder.pop();


        SERVER_SPEC = builder.build();
    }


    public static void loadConfig(ForgeConfigSpec serverSpec, Path configPath) {
        final CommentedFileConfig configData = CommentedFileConfig.builder(configPath).sync()
                .autosave().writingMode(WritingMode.REPLACE).build();
        configData.load();
        serverSpec.setConfig(configData);
    }

}
