package com.jemmerl.jemsgeology.world.geobuilding;

import com.jemmerl.jemsgeology.geology.geotypes.GeoEnum;
import com.jemmerl.jemsgeology.geology.geotypes.IGeoType;
import com.jemmerl.jemsgeology.geology.ores.OreGrade;
import com.jemmerl.jemsgeology.geology.ores.OreType;
import com.jemmerl.jemsgeology.init.ModBlocks;
import com.jemmerl.jemsgeology.init.geology.ModGeoTypes;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraftforge.fml.RegistryObject;

public class UnbakedGeo {
    private IGeoType geoType = GeoEnum.EMPTY;
    private OreType oreType = OreType.NONE;
    private OreGrade oreGrade = OreGrade.NONE;
    private int metaTemp = 0;
    private int metaPressure = 0;
    private Metamorphism.MetaSomatism metaSomatism = Metamorphism.MetaSomatism.NONE;
    private boolean pegmatite = false;

    //private IGeoType protolithGeoType = null;
    //private boolean isRegolith;

    // Used for default init
    public UnbakedGeo() {}

    public UnbakedGeo(IGeoType geoType) {
        this.geoType = geoType;
    }

    public UnbakedGeo(IGeoType geoType, OreType oreType, OreGrade oreGrade) {
        this.geoType = geoType;
        this.oreType = oreType;
        this.oreGrade = oreGrade;
    }

    public void setGeoType(IGeoType geologyType) { this.geoType = geologyType; }
    public void setOreType(OreType oreType) { this.oreType = oreType; }
    public void setGrade(OreGrade oreGrade) { this.oreGrade = oreGrade; }
    public void setMetaTemp(int metaTemp) { this.metaTemp = metaTemp; }
    public void setMetaPressure(int metaPressure) { this.metaPressure = metaPressure; }
    public void setMetaSomatism(Metamorphism.MetaSomatism metaSomatism) { this.metaSomatism = metaSomatism; }
    public void setPegmatite(boolean pegmatite) { this.pegmatite = pegmatite; }
    //public void setProtolithGeoType(IGeoType protolithGeoType) { this.protolithGeoType = protolithGeoType; }
    //public void setRegolith(boolean isRegolith) { this.isRegolith = isRegolith; }

    public IGeoType getGeoType() { return geoType; }
    public OreType getOreType() { return oreType; }
    public OreGrade getGrade() { return oreGrade; }
    public int getMetaTemp() { return metaTemp; }
    public int getMetaPressure() { return metaPressure; }
    public Metamorphism.MetaSomatism getMetaSomatism() { return metaSomatism; }
    public boolean getPegmatite() { return pegmatite; }
    //public IGeoType getProtolithGeoType() { return protolithGeoType; }
    //public Grade isRegolith() { return isRegolith; }

    public boolean isEmpty() { return geoType == GeoEnum.EMPTY; }

    public boolean apply(IGeoType geoType) {
        this.geoType = geoType;
        return this.halfBake();
    }

    public boolean merge(UnbakedGeo merging) {
        this.geoType = merging.geoType;
        this.metaTemp = Math.max(metaTemp, merging.metaTemp);
        this.metaPressure = Math.max(metaPressure, merging.metaPressure);
        this.metaSomatism = merging.metaSomatism; // TODO idk what to do here
        return this.halfBake();
    }


    // Applies metamorphism, but remains a GeoWrapper. Returns "false" if failed to process
    // TODO how to handle ores? ez for pre-placement ores, but not post. may have to recalc just like deformation
    public boolean halfBake() {
        if (geoType == GeoEnum.EMPTY) return false; // TODO also do this for regolith??

        // Process here

        // TODO do not wipe metamorphic properties when applying, as most properties are a function of PEAK values
        //  how to handle metasomatism is still up for debate
        return true;
    }

    private static final Reference2ReferenceOpenHashMap<IGeoType, Block> REGO_MAP = new Reference2ReferenceOpenHashMap<>(
            new IGeoType[]{ModGeoTypes.LOAM_SOIL, ModGeoTypes.COARSE_DIRT, ModGeoTypes.CLAY, ModGeoTypes.SAND, ModGeoTypes.RED_SAND, ModGeoTypes.GRAVEL},
            new Block[]{Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.CLAY, Blocks.SAND, Blocks.RED_SAND, Blocks.GRAVEL}
    );

    public BlockState bake() {
        if (geoType == GeoEnum.EMPTY) return ModBlocks.GEO_BLOCKS.get(GeoEnum.GRAY_RHYOLITE).getOreVariant(oreType, oreGrade).getDefaultState();
        if (oreType == OreType.NONE) return REGO_MAP.getOrDefault(geoType, ModBlocks.GEO_BLOCKS.get(geoType).getBaseGeoBlock()).getDefaultState();
        return ModBlocks.GEO_BLOCKS.get(geoType).getOreVariant(oreType, oreGrade).getDefaultState();
    }
}
