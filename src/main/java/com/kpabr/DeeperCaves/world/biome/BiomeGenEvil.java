package com.kpabr.DeeperCaves.world.biome;


import com.kpabr.DeeperCaves.DeeperBlocks;
import com.kpabr.DeeperCore.world.biome.DeeperBaseDecorator;
import com.kpabr.DeeperCore.world.biome.LayerOregen;
import net.minecraft.world.World;

import java.util.Random;

public class BiomeGenEvil extends BiomeGenDeeperCavesBase
{

    public BiomeGenEvil(int biomeID)
    {
        super(biomeID);
        this.spawnableMonsterList.clear();
        this.spawnableCreatureList.clear();
        this.spawnableWaterCreatureList.clear();
        this.spawnableCaveCreatureList.clear();
    	this.biomeName = "Evil";
        this.fillerBlock = DeeperBlocks.forgottenStone;
        this.theBiomeDecorator = new EvilDecorator();
        this.theBiomeDecorator.generateLakes = false;
        ((DeeperBaseDecorator)this.theBiomeDecorator).generateLava = false;
        ((DeeperBaseDecorator)this.theBiomeDecorator).generateWater = false;

    }

    public void generateOres(World world, Random random, int x, int z) {
        LayerOregen.addOre(DeeperBlocks.sculk, world, random, x, z, 16, 16, 32, 180, 0, 235, DeeperBlocks.forgottenStone);
        LayerOregen.addOre(DeeperBlocks.soulStone, world, random, x, z, 16, 16, 25, 180, 0, 255, DeeperBlocks.forgottenStone);
        LayerOregen.addOre(DeeperBlocks.corruptedSoulStone, world, random, x, z, 16, 16, 16, 120, 0, 255, DeeperBlocks.forgottenStone);
        LayerOregen.addOre(DeeperBlocks.cryingObsidian, world, random, x, z, 16, 16, 14, 92, 0, 255, DeeperBlocks.forgottenStone);
        LayerOregen.addOre(DeeperBlocks.profundiumOre, world, random, x, z, 16, 16, 3, 50, 0, 255, DeeperBlocks.forgottenStone);
    }
}