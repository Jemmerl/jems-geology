package com.jemmerl.jemsgeology.init;

import com.jemmerl.jemsgeology.JemsGeology;
import com.jemmerl.jemsgeology.api.GeoTypeAPI;
import com.jemmerl.jemsgeology.blocks.*;
import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.geotypes.props.HardGroup;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.geology.geotypes.georegistries.BaseGeoRegistry;
import com.jemmerl.jemsgeology.geology.geotypes.georegistries.HardStoneGeoRegistry;
import com.jemmerl.jemsgeology.geology.geotypes.georegistries.SoftStoneGeoRegistry;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.LinkedHashMap;
import java.util.function.Supplier;

@SuppressWarnings("unchecked")
public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, JemsGeology.MOD_ID);

    private static final Block.Properties DIRT_PROP = AbstractBlock.Properties.create(Material.EARTH)
            .harvestLevel(0).harvestTool(ToolType.SHOVEL).sound(SoundType.GROUND).hardnessAndResistance(0.5f);

    private static final Block.Properties CLAY_PROP = AbstractBlock.Properties.create(Material.CLAY)
            .harvestLevel(0).harvestTool(ToolType.SHOVEL).sound(SoundType.GROUND).hardnessAndResistance(0.6f);

    private static final Block.Properties SAND_PROP = AbstractBlock.Properties.create(Material.SAND)
            .harvestLevel(0).harvestTool(ToolType.SHOVEL).sound(SoundType.SAND).hardnessAndResistance(0.5f);

    private static final Block.Properties GRAVEL_PROP = AbstractBlock.Properties.create(Material.SAND)
            .harvestLevel(0).harvestTool(ToolType.SHOVEL).sound(SoundType.GROUND).hardnessAndResistance(0.6f);


    //////////////////////////////////
    //      BLOCK REGISTRATION      //
    //////////////////////////////////




    public static final LinkedHashMap<IGeoType, BaseGeoRegistry> GEO_BLOCKS = buildGeoBlocks();
    private static LinkedHashMap<IGeoType, BaseGeoRegistry> buildGeoBlocks() {
        LinkedHashMap<IGeoType, BaseGeoRegistry> geoBlocks = new LinkedHashMap<>();
        for (IGeoType geoType : GeoTypeAPI.getAllGeoTypes()) {
            if (geoType == GeoEnum.EMPTY) continue;

            HardGroup hardGroup = geoType.getHardGroup();
            if (hardGroup == HardGroup.HARD) {
                geoBlocks.put(geoType, new HardStoneGeoRegistry(geoType));
                continue;
            } else if (hardGroup == HardGroup.SOFT) {
                if (geoType.getGeoLoot().hasPresetDrop()) {
                    geoBlocks.put(geoType, new SoftStoneGeoRegistry(geoType, geoType.getGeoLoot().getPresetDrop()));
                } else {
                    geoBlocks.put(geoType, new SoftStoneGeoRegistry(geoType));
                }
                continue;
            }
            geoBlocks.put(geoType, new BaseGeoRegistry(geoType)); // HardGroup.FRAGILE
        }
        return geoBlocks;
    }

    public static final RegistryObject<Block> LICHEN_BLOCK = registerBlock("lichen_block", () -> new LichenBlock(
            AbstractBlock.Properties.create(Material.TALL_PLANTS).hardnessAndResistance(0.2F).sound(SoundType.VINE).doesNotBlockMovement()
    ), ModItemGroups.JEMSGEO_MISC_GROUP);

    // TODO FIX MATERIAL AND PROPS
    public static final RegistryObject<Block> DESERT_VARNISH_BLOCK = registerBlock("desert_varnish", () -> new DesertVarnishBlock(
            AbstractBlock.Properties.create(Material.TALL_PLANTS).hardnessAndResistance(0.2F).sound(SoundType.VINE).doesNotBlockMovement()
    ), ModItemGroups.JEMSGEO_MISC_GROUP);

    // TODO pick better material? What does does not block movememnt mean? Carpet material as example.
    // Solid evaporite blocks will be used for thick salt crusts. These are the partials.
    public static final RegistryObject<Block> THICK_SALT_CRUST_BLOCK = registerBlock("thick_salt_crust", () -> new ThickSaltCrustBlock(
            AbstractBlock.Properties.create(Material.EARTH).harvestLevel(0).sound(SoundType.GROUND).hardnessAndResistance(0.20f)
    ), ModItemGroups.JEMSGEO_MISC_GROUP);

    public static final RegistryObject<Block> THIN_SALT_CRUST_BLOCK = registerBlock("thin_salt_crust", () -> new ThinSaltCrustBlock(
            AbstractBlock.Properties.create(Material.EARTH).harvestLevel(0).sound(SoundType.GROUND).hardnessAndResistance(0.15f)
    ), ModItemGroups.JEMSGEO_MISC_GROUP);

    ///////////////////////////////
    //      NATURAL BLOCKS       //
    ///////////////////////////////

    // For base stone blocks
    public static <T extends Block>RegistryObject<T> registerStoneGeoBlock(IGeoType geoType) {
        String name = geoType.getName() + "_stone";
        Supplier<T> blockSupplier = () -> (T) new StoneGeoBlock(getStoneProp(geoType), geoType, OreType.NONE, OreGrade.NONE);
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_BASE_STONE_GROUP);
    }

    // For ore-bearing stone blocks
    public static <T extends Block>RegistryObject<T> registerStoneOreBlock(IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        String name = geoType.getName() + "_stone/" + oreType.getName() + "/" + oreGrade.getName();
        Supplier<T> blockSupplier = () -> (T) new StoneGeoBlock(getStoneProp(geoType), geoType, oreType, oreGrade);
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_ORE_BLOCK_GROUP);
    }

//    // For base regolith blocks
//    public static <T extends Block>RegistryObject<T> registerRegolithGeoBlock(IGeoType geoType) {
//        String name = geoType.getName() + "_regolith";
//        Supplier<T> blockSupplier = () -> (T) new RegolithGeoBlock(getRegolithProp(geoType), geoType, ModGeoOres.NONE, Grade.NONE);
//        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_BASE_STONE_GROUP);
//    }
//
//    // For ore-bearing regolith blocks
//    public static <T extends Block>RegistryObject<T> registerRegolithOreBlock(IGeoType geoType, OreType oreType, Grade grade) {
//        String name = geoType.getName() + "_regolith/" + oreType.getName() + "/" + grade.getName();
//        Supplier<T> blockSupplier = () -> (T) new RegolithGeoBlock(getRegolithProp(geoType), geoType, oreType, grade);
//        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_ORE_BLOCK_GROUP);
//    }

    // For base detritus blocks
    public static <T extends Block>RegistryObject<T> registerRegolithGeoBlock(IGeoType geoType) {
        String name = geoType.getName() + "_rego";
        return registerBlock(name, buildRegolithBlock(geoType, OreType.NONE, OreGrade.NONE), ModItemGroups.JEMSGEO_BASE_STONE_GROUP);
    }

    // For ore-bearing detritus blocks
    public static <T extends Block>RegistryObject<T> registerRegolithOreBlock(IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        String name = geoType.getName() + "_rego/" + oreType.getName() + "/" + oreGrade.getName();
        return registerBlock(name, buildRegolithBlock(geoType, oreType, oreGrade), ModItemGroups.JEMSGEO_ORE_BLOCK_GROUP);
    }

    // TODO needs to be more dynamic if I ever want GeoTypes to be API'd as well.
    // Build the correct detritus block given its geology type
    private static <T extends Block>Supplier<T> buildRegolithBlock(IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        if (geoType.equals(ModGeoTypes.LOAM_SOIL) || geoType.equals(ModGeoTypes.COARSE_DIRT) || geoType.equals(ModGeoTypes.LIMY_SOIL)
                || geoType.equals(ModGeoTypes.CLAYEY_SOIL) || geoType.equals(ModGeoTypes.SANDY_SOIL) || geoType.equals(ModGeoTypes.PEAT)) {
            return () -> (T) new RegolithGeoBlock(DIRT_PROP, geoType, oreType, oreGrade);
        } else if (geoType.equals(ModGeoTypes.CLAY)) {
            return () -> (T) new RegolithGeoBlock(CLAY_PROP, geoType, oreType, oreGrade);
        } else if (geoType.equals(ModGeoTypes.SAND) || geoType.equals(ModGeoTypes.RED_SAND) || geoType.equals(ModGeoTypes.PINK_SAND) || geoType.equals(ModGeoTypes.BLACK_SAND) || geoType.equals(ModGeoTypes.WHITE_SAND) || geoType.equals(ModGeoTypes.DUNE_SAND) || geoType.equals(ModGeoTypes.GYPSUM_SAND)) {
            return () -> (T) new FallingRegolithGeoBlock(SAND_PROP, geoType, oreType, oreGrade);
        } else if (geoType.equals(ModGeoTypes.GRAVEL)) {
            return () -> (T) new FallingRegolithGeoBlock(GRAVEL_PROP, geoType, oreType, oreGrade);
        } else if (geoType.equals(GeoEnum.OXISOL)) {
            return () -> (T) new OxisolGeoBlock(GRAVEL_PROP, geoType, oreType, oreGrade);
        }
        JemsGeology.LOGGER.error("Missing regolith block: {} registration case!", geoType.getName());
        return null;
    }

    public static <T extends Block>RegistryObject<T> registerCobblesBlock(IGeoType geoType) {
        String name = geoType.getName() + "_cobbles";
        Supplier<T> blockSupplier = () -> (T) new FallingCobbleBlock(getCobblesProp(geoType), geoType);
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_COBBLE_GROUP, 16);
    }


    //////////////////////////////////
    //      DECORATIVE BLOCKS       //
    //////////////////////////////////

    public static <T extends Block>RegistryObject<T> registerCobblestoneBlock(IGeoType geoType) {
        String name = geoType.getName() + "_cobblestone";
        Supplier<T> blockSupplier = () -> (T) new Block(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_COBBLE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyCobblestoneBlock(IGeoType geoType) {
        String name = "mossy_" + geoType.getName() + "_cobblestone";
        Supplier<T> blockSupplier = () -> (T) new Block(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_COBBLE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerPolishedStoneBlock(IGeoType geoType) {
        String name = "polished_" + geoType.getName() + "_stone";
        Supplier<T> blockSupplier = () -> (T) new Block(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerBricksBlock(IGeoType geoType) {
        String name = geoType.getName() + "_bricks";
        Supplier<T> blockSupplier = () -> (T) new Block(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyBricksBlock(IGeoType geoType) {
        String name = "mossy_" + geoType.getName() + "_bricks";
        Supplier<T> blockSupplier = () -> (T) new Block(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerChiseledBlock(IGeoType geoType) {
        String name = "chiseled_" + geoType.getName();
        Supplier<T> blockSupplier = () -> (T) new Block(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerCrackedBlock(IGeoType geoType) {
        String name = "cracked_" + geoType.getName() + "_bricks";
        Supplier<T> blockSupplier = () -> (T) new Block(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerPillarBlock(IGeoType geoType) {
        String name = geoType.getName() + "_pillar";
        Supplier<T> blockSupplier = () -> (T) new RotatedPillarBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerButtonBlock(IGeoType geoType) {
        String name = geoType.getName() + "_button";
        Supplier<T> blockSupplier = () -> (T) new StoneButtonBlock(
                AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                        .doesNotBlockMovement().hardnessAndResistance(0.5F));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerPressurePlateBlock(IGeoType geoType) {
        String name = geoType.getName() + "_pressure_plate";
        Supplier<T> blockSupplier = () -> (T) new PressurePlateBlock(PressurePlateBlock.Sensitivity.MOBS,
                AbstractBlock.Properties.create(Material.ROCK, geoType.getMaterialColor())
                        .setRequiresTool().doesNotBlockMovement().hardnessAndResistance(0.5F));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }


    /////////////////
    //    SLABS    //
    /////////////////

    public static <T extends Block>RegistryObject<T> registerCobbleSlab(IGeoType geoType) {
        String name = geoType.getName() + "_cobble_slab";
        Supplier<T> blockSupplier = () -> (T) new SlabBlock(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyCobbleSlab(IGeoType geoType) {
        String name = "mossy_" + geoType.getName() + "_cobble_slab";
        Supplier<T> blockSupplier = () -> (T) new SlabBlock(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerRawStoneSlab(IGeoType geoType) {
        String name = geoType.getName() + "_slab";
        Supplier<T> blockSupplier = () -> (T) new SlabBlock(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerPolishedSlab(IGeoType geoType) {
        String name = "polished_" + geoType.getName() + "_slab";
        Supplier<T> blockSupplier = () -> (T) new SlabBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerBrickSlab(IGeoType geoType) {
        String name = geoType.getName() + "_brick_slab";
        Supplier<T> blockSupplier = () -> (T) new SlabBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyBrickSlab(IGeoType geoType) {
        String name = "mossy_" + geoType.getName() + "_brick_slab";
        Supplier<T> blockSupplier = () -> (T) new SlabBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }


    //////////////////
    //    STAIRS    //
    //////////////////

    public static <T extends Block>RegistryObject<T> registerCobbleStairs(IGeoType geoType, java.util.function.Supplier<BlockState> state) {
        String name = geoType.getName() + "_cobble_stairs";
        Supplier<T> blockSupplier = () -> (T) new StairsBlock(state, getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyCobbleStairs(IGeoType geoType, java.util.function.Supplier<BlockState> state) {
        String name = "mossy_" + geoType.getName() + "_cobble_stairs";
        Supplier<T> blockSupplier = () -> (T) new StairsBlock(state, getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerRawStoneStairs(IGeoType geoType, java.util.function.Supplier<BlockState> state) {
        String name = geoType.getName() + "_stairs";
        Supplier<T> blockSupplier = () -> (T) new StairsBlock(state, getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerPolishedStairs(IGeoType geoType, java.util.function.Supplier<BlockState> state) {
        String name = "polished_" + geoType.getName() + "_stairs";
        Supplier<T> blockSupplier = () -> (T) new StairsBlock(state, getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerBrickStairs(IGeoType geoType, java.util.function.Supplier<BlockState> state) {
        String name = geoType.getName() + "_brick_stairs";
        Supplier<T> blockSupplier = () -> (T) new StairsBlock(state, getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyBrickStairs(IGeoType geoType, java.util.function.Supplier<BlockState> state) {
        String name = "mossy_" + geoType.getName() + "_brick_stairs";
        Supplier<T> blockSupplier = () -> (T) new StairsBlock(state, getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }


    /////////////////
    //    WALLS    //
    /////////////////

    public static <T extends Block>RegistryObject<T> registerCobbleWall(IGeoType geoType) {
        String name = geoType.getName() + "_cobble_wall";
        Supplier<T> blockSupplier = () -> (T) new WallBlock(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyCobbleWall(IGeoType geoType) {
        String name = "mossy_" + geoType.getName() + "_cobble_wall";
        Supplier<T> blockSupplier = () -> (T) new WallBlock(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerRawStoneWall(IGeoType geoType) {
        String name = geoType.getName() + "_wall";
        Supplier<T> blockSupplier = () -> (T) new WallBlock(getDecorCobbleProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerPolishedStoneWall(IGeoType geoType) {
        String name = "polished_" + geoType.getName() + "_wall";
        Supplier<T> blockSupplier = () -> (T) new WallBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerBrickWall(IGeoType geoType) {
        String name = geoType.getName() + "_brick_wall";
        Supplier<T> blockSupplier = () -> (T) new WallBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    public static <T extends Block>RegistryObject<T> registerMossyBrickWall(IGeoType geoType) {
        String name = "mossy_" + geoType.getName() + "_brick_wall";
        Supplier<T> blockSupplier = () -> (T) new WallBlock(getBrickPolishedStoneProp(geoType));
        return registerBlock(name, blockSupplier, ModItemGroups.JEMSGEO_DECOR_STONE_GROUP);
    }

    /////////////////////////////////
    //      PROPERTY BUILDERS      //
    /////////////////////////////////

    private static AbstractBlock.Properties getGeneralStoneProp(IGeoType geoType) {
        return AbstractBlock.Properties.create(Material.ROCK, geoType.getMaterialColor()).sound(SoundType.STONE)
                .setRequiresTool().harvestTool(ToolType.PICKAXE).harvestLevel(0);
    }

    private static AbstractBlock.Properties getRegolithProp(IGeoType geoType) {
        return AbstractBlock.Properties.create(Material.EARTH, geoType.getMaterialColor()).sound(SoundType.GROUND)
                .harvestTool(ToolType.PICKAXE).harvestLevel(0).hardnessAndResistance(2.5f);
    }

    private static AbstractBlock.Properties getStoneProp(IGeoType geoType) {
//        return getGeneralStoneProp(geoType).hardnessAndResistance((1.5F + geoType.getHardnessAdj()), (6.0F + geoType.getResistAdj()));
        return getGeneralStoneProp(geoType).hardnessAndResistance((1.5F + 0), (6.0F + 0)); //TODO
    }

    // Loose cobbles are harder to mine than mortared-cobblestone, as they are meant to be a Problem.
    // BUT they can be harvested with bare hands, like a pile of cobbles, potentially lifesaving in a mine collapse!
    private static AbstractBlock.Properties getCobblesProp(IGeoType geoType) {
        return AbstractBlock.Properties.create(Material.ROCK, geoType.getMaterialColor()).sound(SoundType.STONE)
                .harvestLevel(0).hardnessAndResistance(5.5F, 7F);
    }

    private static AbstractBlock.Properties getDecorCobbleProp(IGeoType geoType) {
        return getGeneralStoneProp(geoType).hardnessAndResistance(2.0F, 6.0F);
    }

    private static AbstractBlock.Properties getBrickPolishedStoneProp(IGeoType geoType) {
        return getGeneralStoneProp(geoType).hardnessAndResistance(1.5F, 6.0F);
    }



    ////////////////////////////////////
    //      BASIC BLOCK REGISTRY      //
    ////////////////////////////////////

    public static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block, ItemGroup itemGroup) {
        return registerBlock(name, block, itemGroup, 64);
    }

    public static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block, ItemGroup itemGroup, int stackSize) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        registerBlockItem(name, registeredBlock, stackSize, itemGroup);
        return registeredBlock;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block, int stackSize, ItemGroup itemGroup) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(itemGroup).maxStackSize(stackSize)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
