package com.kpabr.DeeperCaves;

import com.kpabr.DeeperCaves.block.*;

import com.kpabr.DeeperCaves.entity.TileEntitySculkSensor;
import com.kpabr.DeeperCaves.entity.TileEntitySculkShrieker;
import com.kpabr.DeeperCaves.entity.TileEntitySculkTendril;
import com.kpabr.DeeperCaves.item.*;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;

public class DeeperBlocks {


    /*Block declarations*/

    public static Block ddsilverOre;
    public static Block silverOre;
    public static Block dropPortal;
    public static Block returnPortal;
    public static Block mazePortal;
    public static Block crystalPortal;
    public static Block compressedPortal;
    public static Block bedrockPlainsPortal;
    
    public static Block nearNetherPortal;
    public static Block lavaPortal;
    public static Block nearVoidPortal;
    
    public static Block deepWorldPortal;
    public static Block darknessPortal;
    public static Block abandonedCavesPortal;
    
    public static Block mutationPortal;
    
    public static Block farVoidPortal;
    
    public static Block forgottenPortal;
    
    public static Block evilPortal;
    public static Block finalLabyrinthPortal;
    
    public static Block sapphireOre;
    public static Block aquamarineOre;
    public static Block ametrineOre;
    
    public static Block ccoalOre;
    public static Block cironOre;
    public static Block cgoldOre;
    public static Block clapisOre;
    public static Block credstoneOre;
    public static Block credstoneOre_glowing;
    public static Block cdiamondOre;
    public static Block cemeraldOre;

    public static Block ncoalOre;
    public static Block nironOre;
    public static Block ngoldOre;
    public static Block nlapisOre;
    public static Block nredstoneOre;
    public static Block nredstoneOre_glowing;
    public static Block ndiamondOre;
    public static Block nemeraldOre;
    
    public static Block dccoalOre;
    public static Block dcironOre;
    public static Block dcgoldOre;
    public static Block dclapisOre;
    public static Block dcredstoneOre;
    public static Block dcredstoneOre_glowing;
    public static Block dcdiamondOre;
    public static Block dcemeraldOre;
    
    public static Block dcsilverOre;
    public static Block dcsapphireOre;
    public static Block dcaquamarineOre;
    public static Block dcrubyOre;
    
    public static Block csilverOre;
    public static Block csapphireOre;
    public static Block caquamarineOre;
    public static Block crubyOre;
    
    public static Block dcoalOre;
    public static Block dironOre;
    public static Block dgoldOre;
    public static Block dlapisOre;
    public static Block dredstoneOre;
    public static Block dredstoneOre_glowing;
    public static Block ddiamondOre;
    public static Block demeraldOre;
    
    public static Block ddcoalOre;
    public static Block ddironOre;
    public static Block ddgoldOre;
    public static Block ddlapisOre;
    public static Block ddredstoneOre;
    public static Block ddredstoneOre_glowing;
    public static Block dddiamondOre;
    public static Block ddemeraldOre;
    
    public static Block fragmentedBedrock;
    
    public static Block silverBlock;
    
    public static Block sapphireBlock;
    
    public static Block aquamarineBlock;
    
    public static Block ametrineBlock;

    public static Block dtenebriumOre;
    public static Block tenebriumOre;
    public static Block tenebriumBlock;
    
    public static Block forgottenGemstoneOre;
    
    public static Block fakeBedrock;
    
    public static Block forgottenGemstoneBlock;
    
    public static Block barrierLayer;
    
    public static Block darkStone;
    public static Block darkCobblestone;

    public static Block dvesperiteOre;
    public static Block vesperiteOre;
    
    public static Block abandonedStone;
    public static Block abandonedCobblestone;
    
    public static Block abandonedStoneBrick;
    public static Block abandonedCobblestoneStairs;
    public static Block abandonedStoneStairs;
    public static Block abandonedStoneBrickStairs;

    public static Block deepStone;
    public static Block deepStoneBrick;
    public static Block deepCobblestoneStairs;
    public static Block deepStoneStairs;
    public static Block deepStoneBrickStairs;
    
    public static Block darkStoneBrick;
    public static Block darkCobblestoneStairs;
    public static Block darkStoneStairs;
    public static Block darkStoneBrickStairs;
    
    public static Block forgottenStoneBrick;
    public static Block forgottenCobblestoneStairs;
    public static Block forgottenStoneStairs;
    public static Block forgottenStoneBrickStairs;
    
    public static Block forgottenStone;


    public static Block deepCobblestone;
    
    public static Block forgottenCobble;
    
    public static Block cooledObsidian;
    
    public static Block heatedObsidian;
    
    public static Block vesperiteBlock;
    
    public static Block cryingObsidian;
    
    public static Block fragmentedCobble;
    
    public static Block soulStone;
    
    public static Block corruptedSoulStone;

    public static Block dprisciumOre;
    public static Block prisciumOre;
    
    public static Block prisciumBlock;

    public static Block ddevanesciteOre;
	public static Block evanesciteOre;
	
    public static Block evanesciteBlock;
    
    public static Block dpcoalOre;
    public static Block dpironOre;
    public static Block dpgoldOre;
    public static Block dplapisOre;
    public static Block dpredstoneOre;
    public static Block dpredstoneOre_glowing;
    public static Block dpdiamondOre;
    public static Block dpemeraldOre;
    
    public static Block crystal;
    
    public static Block rubyOre;
    
    public static Block rubyBlock;
    
    public static Block magmaStone;
    
    public static Block rottenPlanks;
    public static Block rottenDoor;
    public static Block rottenTrapdoor;
    public static Block rottenLadder;

    public static Block rottenFence;
    public static Block rottenPressurePlate;
    
    public static Block rustedBars;

    public static Block incenditeOre;

    public static Block profundiumOre;

    public static Block robustiumRaw;

    public static Block sculk;
    public static Block sculkSensor;
    public static Block sculkShrieker;
    public static Block sculkFlesh;
    public static Block sculkVein;
    public static Block sculkVines;
    public static Block sculkKelp;
    public static Block sculkKelpRoot;
    public static Block sculkCatalyst;
    public static Block sculkGrass;
    public static Block sculkBone;
    public static Block sculkBigBone;
    public static Block sculkMarrow;

    public static Block granite;
    public static Block graniteBrick;
    public static Block graniteStairs;
    public static Block polishedGraniteStairs;
    public static Block graniteBrickStairs;

    public static Block diorite;
    public static Block dioriteBrick;
    public static Block dioriteStairs;
    public static Block polishedDioriteStairs;
    public static Block dioriteBrickStairs;

    public static Block andesite;
    public static Block andesiteBrick;
    public static Block andesiteStairs;
    public static Block polishedAndesiteStairs;
    public static Block andesiteBrickStairs;

    public static Block basalt;
    public static Block deepslate;

    public static Block deepslateBricks;
    public static Block deepslateTiles;
    public static Block polishedDeepslate;

    public static Block basaltBricks;
    public static Block smoothBasalt;

    public static Block lirilvenBrick;
    public static Block lirilvenPillar;
    public static Block lirilvenBrickChiseled;
    public static Block lirilvenPillarReinforced;
    public static Block lirilvenStonePolished;

    public static Block prisciumBulb;
    public static Block prisciumBulbLit;
    public static Block prisciumGrate;

    public static Block prisciumTrapdoor;

    public void registerTileEntities() {
        GameRegistry.registerTileEntity(TileEntitySculkSensor.class, "sculkSensor");
        GameRegistry.registerTileEntity(TileEntitySculkShrieker.class, "sculkShrieker");
        GameRegistry.registerTileEntity(TileEntitySculkTendril.class, "sculkTendril");
    }

    public void registerPortals()
    {
        GameRegistry.registerBlock(DeeperBlocks.dropPortal, "drop_portal");
        GameRegistry.registerBlock(DeeperBlocks.returnPortal, "return_portal");
        GameRegistry.registerBlock(DeeperBlocks.mazePortal, "maze_portal");
        GameRegistry.registerBlock(DeeperBlocks.crystalPortal, "crystal_portal");
        GameRegistry.registerBlock(DeeperBlocks.compressedPortal, "compressed_portal");
        GameRegistry.registerBlock(DeeperBlocks.bedrockPlainsPortal, "bedrock_plains_portal");

        GameRegistry.registerBlock(DeeperBlocks.nearNetherPortal, "near_nether_portal");
        GameRegistry.registerBlock(DeeperBlocks.lavaPortal, "lava_portal");
        GameRegistry.registerBlock(DeeperBlocks.nearVoidPortal, "near_void_portal");

        GameRegistry.registerBlock(DeeperBlocks.deepWorldPortal, "deep_world_portal");
        GameRegistry.registerBlock(DeeperBlocks.darknessPortal, "darkness_portal");
        GameRegistry.registerBlock(DeeperBlocks.abandonedCavesPortal, "abandoned_caves_portal");

        GameRegistry.registerBlock(DeeperBlocks.mutationPortal, "mutation_portal");

        GameRegistry.registerBlock(DeeperBlocks.farVoidPortal, "far_void_portal");

        GameRegistry.registerBlock(DeeperBlocks.forgottenPortal, "forgotten_portal");

        GameRegistry.registerBlock(DeeperBlocks.evilPortal, "evil_portal");
        GameRegistry.registerBlock(DeeperBlocks.finalLabyrinthPortal, "final_labyrinth_portal");
    }
    
    public void registerBlocks()
    {
        GameRegistry.registerBlock(DeeperBlocks.silverOre, "silver_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddsilverOre, "dark_silver_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.sapphireOre, "sapphire_ore");
        GameRegistry.registerBlock(DeeperBlocks.aquamarineOre, "aquamarine_ore");
        GameRegistry.registerBlock(DeeperBlocks.ametrineOre, "ametrine_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.ccoalOre, "compressed_coal_ore");
        GameRegistry.registerBlock(DeeperBlocks.cironOre, "compressed_iron_ore");
        GameRegistry.registerBlock(DeeperBlocks.cgoldOre, "compressed_gold_ore");
        GameRegistry.registerBlock(DeeperBlocks.clapisOre, "compressed_lapis_ore");
        GameRegistry.registerBlock(DeeperBlocks.credstoneOre, "compressed_redstone_ore");
        GameRegistry.registerBlock(DeeperBlocks.credstoneOre_glowing, "compressed_redstone_ore_glowing");
        GameRegistry.registerBlock(DeeperBlocks.cdiamondOre, "compressed_diamond_ore");
        GameRegistry.registerBlock(DeeperBlocks.cemeraldOre, "compressed_emerald_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.dccoalOre, "deep_compressed_coal_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcironOre, "deep_compressed_iron_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcgoldOre, "deep_compressed_gold_ore");
        GameRegistry.registerBlock(DeeperBlocks.dclapisOre, "deep_compressed_lapis_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcredstoneOre, "deep_compressed_redstone_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcredstoneOre_glowing, "deep_compressed_redstone_ore_glowing");
        GameRegistry.registerBlock(DeeperBlocks.dcdiamondOre, "deep_compressed_diamond_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcemeraldOre, "deep_compressed_emerald_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.ddcoalOre, "dark_coal_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddironOre, "dark_iron_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddgoldOre, "dark_gold_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddlapisOre, "dark_lapis_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddredstoneOre, "dark_redstone_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddredstoneOre_glowing, "dark_redstone_ore_glowing");
        GameRegistry.registerBlock(DeeperBlocks.dddiamondOre, "dark_diamond_ore");
        GameRegistry.registerBlock(DeeperBlocks.ddemeraldOre, "dark_emerald_ore");

        GameRegistry.registerBlock(DeeperBlocks.ncoalOre, "near_nether_coal_ore");
        GameRegistry.registerBlock(DeeperBlocks.nironOre, "near_nether_iron_ore");
        GameRegistry.registerBlock(DeeperBlocks.ngoldOre, "near_nether_gold_ore");
        GameRegistry.registerBlock(DeeperBlocks.nlapisOre, "near_nether_lapis_ore");
        GameRegistry.registerBlock(DeeperBlocks.nredstoneOre, "near_nether_redstone_ore");
        GameRegistry.registerBlock(DeeperBlocks.nredstoneOre_glowing, "near_nether_redstone_ore_glowing");
        GameRegistry.registerBlock(DeeperBlocks.ndiamondOre, "near_nether_diamond_ore");
        GameRegistry.registerBlock(DeeperBlocks.nemeraldOre, "near_nether_emerald_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.dcoalOre, "abandoned_caves_coal_ore");
        GameRegistry.registerBlock(DeeperBlocks.dironOre, "abandoned_caves_iron_ore");
        GameRegistry.registerBlock(DeeperBlocks.dgoldOre, "abandoned_caves_gold_ore");
        GameRegistry.registerBlock(DeeperBlocks.dlapisOre, "abandoned_caves_lapis_ore");
        GameRegistry.registerBlock(DeeperBlocks.dredstoneOre, "abandoned_caves_redstone_ore");
        GameRegistry.registerBlock(DeeperBlocks.dredstoneOre_glowing, "abandoned_caves_redstone_ore_glowing");
        GameRegistry.registerBlock(DeeperBlocks.ddiamondOre, "abandoned_caves_diamond_ore");
        GameRegistry.registerBlock(DeeperBlocks.demeraldOre, "abandoned_caves_emerald_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.fragmentedBedrock, "fragmented_bedrock");
        
        GameRegistry.registerBlock(DeeperBlocks.silverBlock, "silver_block");
        
        GameRegistry.registerBlock(DeeperBlocks.sapphireBlock, "sapphire_block");
        GameRegistry.registerBlock(DeeperBlocks.aquamarineBlock, "aquamarine_block");
        GameRegistry.registerBlock(DeeperBlocks.ametrineBlock, "ametrine_block");

        GameRegistry.registerBlock(DeeperBlocks.dtenebriumOre, "abandoned_caves_tenebrium_ore");
        GameRegistry.registerBlock(DeeperBlocks.tenebriumOre, "tenebrium_ore"); 
        GameRegistry.registerBlock(DeeperBlocks.tenebriumBlock, "tenebrium_block");
        
        GameRegistry.registerBlock(DeeperBlocks.forgottenGemstoneOre, "forgotten_gemstone_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.fakeBedrock, "fake_bedrock");
        
        GameRegistry.registerBlock(DeeperBlocks.forgottenGemstoneBlock, "forgotten_gemstone_block");
        
        GameRegistry.registerBlock(DeeperBlocks.barrierLayer, "barrier_layer");
        
        GameRegistry.registerBlock(DeeperBlocks.darkStone, "dark_stone");
        GameRegistry.registerBlock(DeeperBlocks.darkCobblestone, "dark_cobblestone");

        GameRegistry.registerBlock(DeeperBlocks.dvesperiteOre, "vesperite_ore");
        GameRegistry.registerBlock(DeeperBlocks.vesperiteOre, "dark_vesperite_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.abandonedStone, "abandoned_stone");
        GameRegistry.registerBlock(DeeperBlocks.abandonedCobblestone, "abandoned_cobblestone");
        
        GameRegistry.registerBlock(DeeperBlocks.abandonedStoneBrick, "abandoned_stone_brick");
        GameRegistry.registerBlock(DeeperBlocks.abandonedCobblestoneStairs, "abandoned_cobblestone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.abandonedStoneStairs, "abandoned_stone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.abandonedStoneBrickStairs, "abandoned_stone_brick_stairs");

        GameRegistry.registerBlock(DeeperBlocks.deepStoneBrick, "deep_stone_brick");
        GameRegistry.registerBlock(DeeperBlocks.deepCobblestoneStairs, "deep_cobblestone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.deepStoneStairs, "deep_stone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.deepStoneBrickStairs, "deep_stone_brick_stairs");

        GameRegistry.registerBlock(DeeperBlocks.darkStoneBrick, "dark_stone_brick");
        GameRegistry.registerBlock(DeeperBlocks.darkCobblestoneStairs, "dark_cobblestone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.darkStoneStairs, "dark_stone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.darkStoneBrickStairs, "dark_stone_brick_stairs");

        GameRegistry.registerBlock(DeeperBlocks.forgottenStoneBrick, "forgotten_stone_brick");
        GameRegistry.registerBlock(DeeperBlocks.forgottenCobblestoneStairs, "forgotten_cobblestone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.forgottenStoneStairs, "forgotten_stone_stairs");
        GameRegistry.registerBlock(DeeperBlocks.forgottenStoneBrickStairs, "forgotten_stone_brick_stairs");
        
        GameRegistry.registerBlock(DeeperBlocks.forgottenStone, "forgotten_stone");

        GameRegistry.registerBlock(DeeperBlocks.deepStone, "deep_stone");
        GameRegistry.registerBlock(DeeperBlocks.deepCobblestone, "deep_cobblestone");
        
        GameRegistry.registerBlock(DeeperBlocks.cooledObsidian, "supercooled_obsidian");
        GameRegistry.registerBlock(DeeperBlocks.heatedObsidian, "heated_obsidian");
        
        GameRegistry.registerBlock(DeeperBlocks.vesperiteBlock, "vesperite_block");
        
        GameRegistry.registerBlock(DeeperBlocks.forgottenCobble, "forgotten_cobblestone");
        
        GameRegistry.registerBlock(DeeperBlocks.fragmentedCobble, "fragmented_cobblestone");
        
        GameRegistry.registerBlock(DeeperBlocks.cryingObsidian, "crying_obsidian");
        
        GameRegistry.registerBlock(DeeperBlocks.soulStone, "soul_stone");
        
        GameRegistry.registerBlock(DeeperBlocks.corruptedSoulStone, "corrupted_soul_stone");

        GameRegistry.registerBlock(DeeperBlocks.dprisciumOre, "priscium_ore");
        GameRegistry.registerBlock(DeeperBlocks.prisciumOre, "forgotten_priscium_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.prisciumBlock, "priscium_block");

        GameRegistry.registerBlock(DeeperBlocks.ddevanesciteOre, "evanescite_ore");
        GameRegistry.registerBlock(DeeperBlocks.evanesciteOre, "forgotten_evanescite_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.evanesciteBlock, "evanescite_block");
        
        GameRegistry.registerBlock(DeeperBlocks.dpcoalOre, "deep_coal_ore");
        GameRegistry.registerBlock(DeeperBlocks.dpironOre, "deep_iron_ore");
        GameRegistry.registerBlock(DeeperBlocks.dpgoldOre, "deep_gold_ore");
        GameRegistry.registerBlock(DeeperBlocks.dplapisOre, "deep_lapis_ore");
        GameRegistry.registerBlock(DeeperBlocks.dpredstoneOre, "deep_redstone_ore");
        GameRegistry.registerBlock(DeeperBlocks.dpredstoneOre_glowing, "deep_redstone_ore_glowing");
        GameRegistry.registerBlock(DeeperBlocks.dpdiamondOre, "deep_diamond_ore");
        GameRegistry.registerBlock(DeeperBlocks.dpemeraldOre, "deep_emerald_ore");
     
        GameRegistry.registerBlock(DeeperBlocks.crystal, ItemBlockCrystal.class, "crystal");
        
        GameRegistry.registerBlock(DeeperBlocks.rubyOre, "ruby_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.rubyBlock, "ruby_block");
        
        GameRegistry.registerBlock(DeeperBlocks.magmaStone, "magma_stone");
        
        GameRegistry.registerBlock(DeeperBlocks.dcsilverOre, "deep_compressed_silver_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcsapphireOre, "deep_compressed_sapphire_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcaquamarineOre, "deep_compressed_aquamarine_ore");
        GameRegistry.registerBlock(DeeperBlocks.dcrubyOre, "deep_compressed_ruby_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.csilverOre, "compressed_silver_ore");
        GameRegistry.registerBlock(DeeperBlocks.csapphireOre, "compressed_sapphire_ore");
        GameRegistry.registerBlock(DeeperBlocks.caquamarineOre, "compressed_aquamarine_ore");
        GameRegistry.registerBlock(DeeperBlocks.crubyOre, "compressed_ruby_ore");
        
        GameRegistry.registerBlock(DeeperBlocks.rottenPlanks, "rotten_planks");
        GameRegistry.registerBlock(DeeperBlocks.rottenDoor, "rotten_door");
        GameRegistry.registerBlock(DeeperBlocks.rottenTrapdoor, "rotten_trapdoor");
        GameRegistry.registerBlock(DeeperBlocks.rottenLadder, "rotten_ladder");

        GameRegistry.registerBlock(DeeperBlocks.rottenFence, "rotten_fence");
        GameRegistry.registerBlock(DeeperBlocks.rottenPressurePlate, "rotten_pressure_plate");


        GameRegistry.registerBlock(DeeperBlocks.rustedBars, "rusted_iron_bars");

        GameRegistry.registerBlock(DeeperBlocks.incenditeOre, "incendite_ore");
        GameRegistry.registerBlock(DeeperBlocks.profundiumOre, "profundium_ore");

        GameRegistry.registerBlock(DeeperBlocks.robustiumRaw, "raw_robustium");

        GameRegistry.registerBlock(DeeperBlocks.sculk, "sculk");
        GameRegistry.registerBlock(DeeperBlocks.sculkSensor, "sculk_sensor");
        GameRegistry.registerBlock(DeeperBlocks.sculkShrieker, "sculk_shrieker");
        GameRegistry.registerBlock(DeeperBlocks.sculkFlesh, "sculk_flesh");
        GameRegistry.registerBlock(DeeperBlocks.sculkVein, "sculk_vein");
        GameRegistry.registerBlock(DeeperBlocks.sculkVines, "sculk_vines");
        GameRegistry.registerBlock(DeeperBlocks.sculkKelp, ItemBlockSculkKelp.class, "sculk_kelp");
        GameRegistry.registerBlock(DeeperBlocks.sculkKelpRoot, ItemBlockSculkKelp.class, "sculk_kelp_root");
        GameRegistry.registerBlock(DeeperBlocks.sculkCatalyst, "sculk_catalyst");
        GameRegistry.registerBlock(DeeperBlocks.sculkGrass, "sculk_grass");
        GameRegistry.registerBlock(DeeperBlocks.sculkBone, ItemBlockSculkBone.class, "sculk_bone");
        GameRegistry.registerBlock(DeeperBlocks.sculkBigBone, ItemBlockSculkBone.class, "sculk_big_bone");
        GameRegistry.registerBlock(DeeperBlocks.sculkMarrow, "sculk_marrow");


        GameRegistry.registerBlock(DeeperBlocks.granite, ItemBlockVanillaStone.class, "granite");
        GameRegistry.registerBlock(DeeperBlocks.graniteBrick, "granite_brick");
        GameRegistry.registerBlock(DeeperBlocks.polishedGraniteStairs, "polished_granite_stairs");
        GameRegistry.registerBlock(DeeperBlocks.graniteStairs, "granite_stairs");
        GameRegistry.registerBlock(DeeperBlocks.graniteBrickStairs, "granite_brick_stairs");
        
        GameRegistry.registerBlock(DeeperBlocks.andesite, ItemBlockVanillaStone.class, "andesite");
        GameRegistry.registerBlock(DeeperBlocks.andesiteBrick, "andesite_brick");
        GameRegistry.registerBlock(DeeperBlocks.polishedAndesiteStairs, "polished_andesite_stairs");
        GameRegistry.registerBlock(DeeperBlocks.andesiteStairs, "andesite_stairs");
        GameRegistry.registerBlock(DeeperBlocks.andesiteBrickStairs, "andesite_brick_stairs");

        GameRegistry.registerBlock(DeeperBlocks.diorite, ItemBlockVanillaStone.class, "diorite");
        GameRegistry.registerBlock(DeeperBlocks.dioriteBrick, "diorite_brick");
        GameRegistry.registerBlock(DeeperBlocks.polishedDioriteStairs, "polished_diorite_stairs");
        GameRegistry.registerBlock(DeeperBlocks.dioriteStairs, "diorite_stairs");
        GameRegistry.registerBlock(DeeperBlocks.dioriteBrickStairs, "diorite_brick_stairs");

        GameRegistry.registerBlock(DeeperBlocks.basalt, ItemBlockBasalt.class, "basalt");

        GameRegistry.registerBlock(DeeperBlocks.deepslate, "deepslate");
        GameRegistry.registerBlock(DeeperBlocks.deepslateBricks, "deepslate_bricks");
        GameRegistry.registerBlock(DeeperBlocks.deepslateTiles, "deepslate_tiles");
        GameRegistry.registerBlock(DeeperBlocks.polishedDeepslate, "polished_deepslate");

        GameRegistry.registerBlock(DeeperBlocks.smoothBasalt, "smooth_basalt");
        GameRegistry.registerBlock(DeeperBlocks.basaltBricks, "basalt_bricks");

        GameRegistry.registerBlock(DeeperBlocks.lirilvenBrick, "lirilven_brick");
        GameRegistry.registerBlock(DeeperBlocks.lirilvenPillar, "lirilven_pillar");
        GameRegistry.registerBlock(DeeperBlocks.lirilvenBrickChiseled, "lirilven_brick_chiseled");
        GameRegistry.registerBlock(DeeperBlocks.lirilvenPillarReinforced, "lirilven_pillar_reinforced");
        GameRegistry.registerBlock(DeeperBlocks.lirilvenStonePolished, "lirilven_stone_polished");

        GameRegistry.registerBlock(DeeperBlocks.prisciumBulb, "priscium_bulb");
        GameRegistry.registerBlock(DeeperBlocks.prisciumBulbLit, "priscium_bulb_lit");
        GameRegistry.registerBlock(DeeperBlocks.prisciumGrate, "priscium_grate");
        GameRegistry.registerBlock(DeeperBlocks.prisciumTrapdoor, "priscium_trapdoor");
    }

    public void registerBlocksOreDict()
    {
    	OreDictionary.registerOre("oreSilver", DeeperBlocks.silverOre);
        OreDictionary.registerOre("oreSilver", DeeperBlocks.ddsilverOre);
    	
    	OreDictionary.registerOre("oreSapphire", DeeperBlocks.sapphireOre);
    	OreDictionary.registerOre("oreAquamarine", DeeperBlocks.aquamarineOre);
    	OreDictionary.registerOre("oreAmetrine", DeeperBlocks.ametrineOre);
    	
    	OreDictionary.registerOre("oreCompressedCoal", DeeperBlocks.ccoalOre);
    	OreDictionary.registerOre("oreCompressedIron", DeeperBlocks.cironOre);
    	OreDictionary.registerOre("oreCompressedGold", DeeperBlocks.cgoldOre);
    	OreDictionary.registerOre("oreCompressedLapis", DeeperBlocks.clapisOre);
    	OreDictionary.registerOre("oreCompressedRedstone", DeeperBlocks.credstoneOre);
    	OreDictionary.registerOre("oreCompressedRedstone_glowing", DeeperBlocks.credstoneOre_glowing);
    	OreDictionary.registerOre("oreCompressedDiamond", DeeperBlocks.cdiamondOre);
    	OreDictionary.registerOre("oreCompressedEmerald", DeeperBlocks.cemeraldOre);
    	
    	OreDictionary.registerOre("oreCompressedCoal", DeeperBlocks.dccoalOre);
    	OreDictionary.registerOre("oreCompressedIron", DeeperBlocks.dcironOre);
    	OreDictionary.registerOre("oreCompressedGold", DeeperBlocks.dcgoldOre);
    	OreDictionary.registerOre("oreCompressedLapis", DeeperBlocks.dclapisOre);
    	OreDictionary.registerOre("oreCompressedRedstone", DeeperBlocks.dcredstoneOre);
    	OreDictionary.registerOre("oreCompressedRedstone_glowing", DeeperBlocks.dcredstoneOre_glowing);
    	OreDictionary.registerOre("oreCompressedDiamond", DeeperBlocks.dcdiamondOre);
    	OreDictionary.registerOre("oreCompressedEmerald", DeeperBlocks.dcemeraldOre);
    	
    	OreDictionary.registerOre("oreCoal", DeeperBlocks.dcoalOre);
    	OreDictionary.registerOre("oreIron", DeeperBlocks.dironOre);
    	OreDictionary.registerOre("oreGold", DeeperBlocks.dgoldOre);
    	OreDictionary.registerOre("oreLapis", DeeperBlocks.dlapisOre);
    	OreDictionary.registerOre("oreRedstone", DeeperBlocks.dredstoneOre);
    	OreDictionary.registerOre("oreRedstone_glowing", DeeperBlocks.dredstoneOre_glowing);
    	OreDictionary.registerOre("oreDiamond", DeeperBlocks.ddiamondOre);
    	OreDictionary.registerOre("oreEmerald", DeeperBlocks.demeraldOre);
    	
    	OreDictionary.registerOre("oreCoal", DeeperBlocks.ddcoalOre);
    	OreDictionary.registerOre("oreIron", DeeperBlocks.ddironOre);
    	OreDictionary.registerOre("oreGold", DeeperBlocks.ddgoldOre);
    	OreDictionary.registerOre("oreLapis", DeeperBlocks.ddlapisOre);
    	OreDictionary.registerOre("oreRedstone", DeeperBlocks.ddredstoneOre);
    	OreDictionary.registerOre("oreRedstone_glowing", DeeperBlocks.ddredstoneOre_glowing);
    	OreDictionary.registerOre("oreDiamond", DeeperBlocks.dddiamondOre);
    	OreDictionary.registerOre("oreEmerald", DeeperBlocks.ddemeraldOre);
        
    	OreDictionary.registerOre("blockFragmentedBedrock", DeeperBlocks.fragmentedBedrock);
    	
    	OreDictionary.registerOre("blockSilver", DeeperBlocks.silverBlock);
    	
    	OreDictionary.registerOre("blockSapphire", DeeperBlocks.sapphireBlock);
    	OreDictionary.registerOre("blockAquamarine", DeeperBlocks.aquamarineBlock);
    	OreDictionary.registerOre("blockAmetrine", DeeperBlocks.ametrineBlock);

        OreDictionary.registerOre("oreTenebrium", DeeperBlocks.dtenebriumOre);
    	OreDictionary.registerOre("oreTenebrium", DeeperBlocks.tenebriumOre);
    	OreDictionary.registerOre("blockTenebrium", DeeperBlocks.tenebriumBlock);
    	
    	OreDictionary.registerOre("oreForgottenGemstone", DeeperBlocks.forgottenGemstoneOre);
    	
    	OreDictionary.registerOre("blockForgottenGemstone", DeeperBlocks.forgottenGemstoneBlock);
    	
    	OreDictionary.registerOre("stone", DeeperBlocks.forgottenStone);

        OreDictionary.registerOre("stone", DeeperBlocks.deepStone);
        OreDictionary.registerOre("cobblestone", DeeperBlocks.deepCobblestone);
    	
    	OreDictionary.registerOre("cobblestone", DeeperBlocks.forgottenCobble);
    	
    	OreDictionary.registerOre("stone", DeeperBlocks.darkStone);
    	
    	OreDictionary.registerOre("cobblestone", DeeperBlocks.darkStone);
    	
    	OreDictionary.registerOre("stone", DeeperBlocks.abandonedStone);
    	
    	OreDictionary.registerOre("cobblestone", DeeperBlocks.abandonedCobblestone);

        OreDictionary.registerOre("orePriscium", DeeperBlocks.dprisciumOre);
    	OreDictionary.registerOre("orePriscium", DeeperBlocks.prisciumOre);
    	OreDictionary.registerOre("blockPriscium", DeeperBlocks.prisciumBlock);

        OreDictionary.registerOre("oreVesperite", DeeperBlocks.dvesperiteOre);
    	OreDictionary.registerOre("oreVesperite", DeeperBlocks.vesperiteOre);
    	OreDictionary.registerOre("blockVesperite", DeeperBlocks.vesperiteBlock);

        OreDictionary.registerOre("oreEvanescite", DeeperBlocks.ddevanesciteOre);
    	OreDictionary.registerOre("oreEvanescite", DeeperBlocks.evanesciteOre);
    	OreDictionary.registerOre("blockEvanescite", DeeperBlocks.evanesciteBlock);
    	
    	OreDictionary.registerOre("oreCoal", DeeperBlocks.dpcoalOre);
    	OreDictionary.registerOre("oreIron", DeeperBlocks.dpironOre);
    	OreDictionary.registerOre("oreGold", DeeperBlocks.dpgoldOre);
    	OreDictionary.registerOre("oreLapis", DeeperBlocks.dplapisOre);
    	OreDictionary.registerOre("oreRedstone", DeeperBlocks.dpredstoneOre);
    	OreDictionary.registerOre("oreRedstone_glowing", DeeperBlocks.dpredstoneOre_glowing);
    	OreDictionary.registerOre("oreDiamond", DeeperBlocks.dpdiamondOre);
    	OreDictionary.registerOre("oreEmerald", DeeperBlocks.dpemeraldOre);
    	
    	OreDictionary.registerOre("oreRuby", DeeperBlocks.rubyOre);
    	
    	OreDictionary.registerOre("blockRuby", DeeperBlocks.rubyBlock);

        OreDictionary.registerOre("oreIncendite", DeeperBlocks.incenditeOre);
        OreDictionary.registerOre("oreProfundium", DeeperBlocks.profundiumOre);

        OreDictionary.registerOre("blockRawRobustium", DeeperBlocks.robustiumRaw);

        OreDictionary.registerOre("granite", DeeperBlocks.granite);
        OreDictionary.registerOre("andesite", DeeperBlocks.andesite);
        OreDictionary.registerOre("diorite", DeeperBlocks.diorite);

        OreDictionary.registerOre("deepslate", DeeperBlocks.deepslate);
        OreDictionary.registerOre("basalt", DeeperBlocks.basalt);
        OreDictionary.registerOre("basalt", DeeperBlocks.smoothBasalt);
    }

    public void setupPortals()
    {
        DeeperBlocks.dropPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.drop.dimID).setBlockName("dropPortal").setHardness(3.5F).setResistance(10000000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.returnPortal = new BlockReturnPortal(Material.rock).setBlockName("returnPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.mazePortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.maze.dimID).setBlockName("mazePortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.crystalPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.crystal.dimID).setBlockName("crystalPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.compressedPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.compressed.dimID).setBlockName("compressedPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.bedrockPlainsPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.bedrockPlains.dimID).setBlockName("bedrockPlainsPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();

        DeeperBlocks.nearNetherPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.nearNether.dimID).setBlockName("nearNetherPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.lavaPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.lava.dimID).setBlockName("lavaPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.nearVoidPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.nearVoid.dimID).setBlockName("nearVoidPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();

        DeeperBlocks.deepWorldPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.deepWorld.dimID).setBlockName("deepWorldPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.darknessPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.darkness.dimID).setBlockName("darknessPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.abandonedCavesPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.abandonedCaves.dimID).setBlockName("abandonedCavesPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();

        DeeperBlocks.mutationPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.mutation.dimID).setBlockName("mutationPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();

        DeeperBlocks.farVoidPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.farVoid.dimID).setBlockName("farVoidPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();

        DeeperBlocks.forgottenPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.forgotten.dimID).setBlockName("forgottenPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();

        DeeperBlocks.evilPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.evil.dimID).setBlockName("evilPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();
        DeeperBlocks.finalLabyrinthPortal = new BlockDeeperPortal(Material.rock, DeeperCaves.worldgen.finalLabyrinth.dimID).setBlockName("finalLabyrinthPortal").setHardness(3.5F).setResistance(10000000.0F).setBlockUnbreakable();


    }

    public void setupBlocks()
    {
        DeeperBlocks.ddsilverOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:ddsilver_ore").setBlockName("ddsilverOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.silverOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:silver_ore").setBlockName("silverOre").setHardness(3.0F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.rubyOre = new BlockOreBase(Material.rock, DeeperItems.ruby, 1, 1, true, 5, 8).setBlockTextureName("deepercaves:ruby_ore").setBlockName("ruby_ore").setHardness(3.0F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.sapphireOre = new BlockOreBase(Material.rock, DeeperItems.sapphireGem, 1, 1, true, 3, 6).setBlockTextureName("deepercaves:sapphire_ore").setBlockName("sapphireOre").setHardness(3.0F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.aquamarineOre = new BlockOreBase(Material.rock, DeeperItems.aquamarine, 3, 3, true, 3, 6).setBlockTextureName("deepercaves:aquamarineOre").setBlockName("aquamarineOre").setHardness(3.0F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ametrineOre = new BlockOreBase(Material.rock, DeeperItems.ametrineGem, 1, 1, true, 5, 8).setBlockTextureName("deepercaves:ametrine").setBlockName("ametrineOre").setHardness(4.5F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.ccoalOre = new BlockCompressedOre(Material.rock, Blocks.coal_ore).setBlockTextureName("deepercaves:ccoal_ore").setBlockName("ccoalOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.cironOre = new BlockCompressedOre(Material.rock, Blocks.iron_ore).setBlockTextureName("deepercaves:ciron_ore").setBlockName("cironOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.cgoldOre = new BlockCompressedOre(Material.rock, Blocks.gold_ore).setBlockTextureName("deepercaves:cgold_ore").setBlockName("cgoldOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.clapisOre = new BlockCompressedOre(Material.rock, Blocks.lapis_ore).setBlockTextureName("deepercaves:clapis_ore").setBlockName("clapisOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.credstoneOre = new BlockCompressedRedstoneOre(false).setBlockTextureName("deepercaves:credstone_ore").setBlockName("credstoneOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.credstoneOre_glowing = new BlockCompressedRedstoneOre(true).setBlockTextureName("deepercaves:credstone_ore").setBlockName("credstoneOre").setHardness(6.0F).setResistance(10.0F).setLightLevel(0.625F);
        DeeperBlocks.cdiamondOre = new BlockCompressedOre(Material.rock, Blocks.diamond_ore).setBlockTextureName("deepercaves:cdiamond_ore").setBlockName("cdiamondOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.cemeraldOre = new BlockCompressedOre(Material.rock, Blocks.emerald_ore).setBlockTextureName("deepercaves:cemerald_ore").setBlockName("cemeraldOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.dccoalOre = new BlockCompressedOre(Material.rock, Blocks.coal_ore).setBlockTextureName("deepercaves:dccoal_ore").setBlockName("dccoalOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcironOre = new BlockCompressedOre(Material.rock, Blocks.iron_ore).setBlockTextureName("deepercaves:dciron_ore").setBlockName("dcironOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcgoldOre = new BlockCompressedOre(Material.rock, Blocks.gold_ore).setBlockTextureName("deepercaves:dcgold_ore").setBlockName("dcgoldOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dclapisOre = new BlockCompressedOre(Material.rock, Blocks.lapis_ore).setBlockTextureName("deepercaves:dclapis_ore").setBlockName("dclapisOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcredstoneOre = new BlockCompressedRedstoneOre(false).setBlockTextureName("deepercaves:dcredstone_ore").setBlockName("dcredstoneOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcredstoneOre_glowing = new BlockCompressedRedstoneOre(true).setBlockTextureName("deepercaves:dcredstone_ore").setBlockName("dcredstoneOre").setHardness(14.0F).setResistance(14.0F).setLightLevel(0.625F);
        DeeperBlocks.dcdiamondOre = new BlockCompressedOre(Material.rock, Blocks.diamond_ore).setBlockTextureName("deepercaves:dcdiamond_ore").setBlockName("dcdiamondOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcemeraldOre = new BlockCompressedOre(Material.rock, Blocks.emerald_ore).setBlockTextureName("deepercaves:dcemerald_ore").setBlockName("dcemeraldOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.dcsilverOre = new BlockCompressedOre(Material.rock, DeeperBlocks.silverOre).setBlockTextureName("deepercaves:dcsilver_ore").setBlockName("dcsilverOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcsapphireOre = new BlockCompressedOre(Material.rock, DeeperBlocks.sapphireOre).setBlockTextureName("deepercaves:dcsapphire_ore").setBlockName("dcsapphireOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcaquamarineOre = new BlockCompressedOre(Material.rock, DeeperBlocks.aquamarineOre).setBlockTextureName("deepercaves:dcaquamarine_ore").setBlockName("dcaquamarineOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dcrubyOre = new BlockCompressedOre(Material.rock, DeeperBlocks.rubyOre).setBlockTextureName("deepercaves:dcruby_ore").setBlockName("dcrubyOre").setHardness(14.0F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.csilverOre = new BlockCompressedOre(Material.rock, DeeperBlocks.silverOre).setBlockTextureName("deepercaves:csilver_ore").setBlockName("csilverOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.csapphireOre = new BlockCompressedOre(Material.rock, DeeperBlocks.sapphireOre).setBlockTextureName("deepercaves:csapphire_ore").setBlockName("csapphireOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.caquamarineOre = new BlockCompressedOre(Material.rock, DeeperBlocks.aquamarineOre).setBlockTextureName("deepercaves:caquamarine_ore").setBlockName("caquamarineOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.crubyOre = new BlockCompressedOre(Material.rock, DeeperBlocks.rubyOre).setBlockTextureName("deepercaves:cruby_ore").setBlockName("crubyOre").setHardness(6.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.dcoalOre = new BlockVanillaOre(Material.rock, Blocks.coal_ore).setBlockTextureName("deepercaves:dcoal_ore").setBlockName("dcoalOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dironOre = new BlockVanillaOre(Material.rock, Blocks.iron_ore).setBlockTextureName("deepercaves:diron_ore").setBlockName("dironOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dgoldOre = new BlockVanillaOre(Material.rock, Blocks.gold_ore).setBlockTextureName("deepercaves:dgold_ore").setBlockName("dgoldOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dlapisOre = new BlockVanillaOre(Material.rock, Blocks.lapis_ore).setBlockTextureName("deepercaves:dlapis_ore").setBlockName("dlapisOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dredstoneOre = new BlockVanillaRedstoneOre(false).setBlockTextureName("deepercaves:dredstone_ore").setBlockName("dredstoneOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dredstoneOre_glowing = new BlockVanillaRedstoneOre(true).setBlockTextureName("deepercaves:dredstone_ore").setBlockName("dredstoneOre").setHardness(5.0F).setResistance(6.0F).setLightLevel(0.625F);
        DeeperBlocks.ddiamondOre = new BlockVanillaOre(Material.rock, Blocks.diamond_ore).setBlockTextureName("deepercaves:ddiamond_ore").setBlockName("ddiamondOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.demeraldOre = new BlockVanillaOre(Material.rock, Blocks.emerald_ore).setBlockTextureName("deepercaves:demerald_ore").setBlockName("demeraldOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);

        DeeperBlocks.ncoalOre = new BlockVanillaOre(Material.rock, Blocks.coal_ore).setBlockTextureName("deepercaves:ncoal_ore").setBlockName("ncoalOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.nironOre = new BlockVanillaOre(Material.rock, Blocks.iron_ore).setBlockTextureName("deepercaves:niron_ore").setBlockName("nironOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ngoldOre = new BlockVanillaOre(Material.rock, Blocks.gold_ore).setBlockTextureName("deepercaves:ngold_ore").setBlockName("ngoldOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.nlapisOre = new BlockVanillaOre(Material.rock, Blocks.lapis_ore).setBlockTextureName("deepercaves:nlapis_ore").setBlockName("nlapisOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.nredstoneOre = new BlockVanillaRedstoneOre(false).setBlockTextureName("deepercaves:nredstone_ore").setBlockName("nredstoneOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.nredstoneOre_glowing = new BlockVanillaRedstoneOre(true).setBlockTextureName("deepercaves:nredstone_ore").setBlockName("nredstoneOre").setHardness(5.0F).setResistance(6.0F).setLightLevel(0.625F);
        DeeperBlocks.ndiamondOre = new BlockVanillaOre(Material.rock, Blocks.diamond_ore).setBlockTextureName("deepercaves:ndiamond_ore").setBlockName("ndiamondOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.nemeraldOre = new BlockVanillaOre(Material.rock, Blocks.emerald_ore).setBlockTextureName("deepercaves:nemerald_ore").setBlockName("nemeraldOre").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);

        DeeperBlocks.ddcoalOre = new BlockVanillaOre(Material.rock, Blocks.coal_ore).setBlockTextureName("deepercaves:ddcoal_ore").setBlockName("ddcoalOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ddironOre = new BlockVanillaOre(Material.rock, Blocks.iron_ore).setBlockTextureName("deepercaves:ddiron_ore").setBlockName("ddironOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ddgoldOre = new BlockVanillaOre(Material.rock, Blocks.gold_ore).setBlockTextureName("deepercaves:ddgold_ore").setBlockName("ddgoldOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ddlapisOre = new BlockVanillaOre(Material.rock, Blocks.lapis_ore).setBlockTextureName("deepercaves:ddlapis_ore").setBlockName("ddlapisOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ddredstoneOre = new BlockVanillaRedstoneOre(false).setBlockTextureName("deepercaves:ddredstone_ore").setBlockName("ddredstoneOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ddredstoneOre_glowing = new BlockVanillaRedstoneOre(true).setBlockTextureName("deepercaves:ddredstone_ore").setBlockName("ddredstoneOre").setHardness(9.0F).setResistance(7.5F).setLightLevel(0.625F);
        DeeperBlocks.dddiamondOre = new BlockVanillaOre(Material.rock, Blocks.diamond_ore).setBlockTextureName("deepercaves:dddiamond_ore").setBlockName("dddiamondOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.ddemeraldOre = new BlockVanillaOre(Material.rock, Blocks.emerald_ore).setBlockTextureName("deepercaves:ddemerald_ore").setBlockName("ddemeraldOre").setHardness(9.0F).setResistance(7.5F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.fragmentedBedrock = new BlockFragmentedBedrock(Material.rock).setBlockTextureName("deepercaves:fragmented_bedrock").setBlockName("fragmentedBedrock").setHardness(45.5F).setResistance(1500000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.silverBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:silver_block").setBlockName("silverBlock").setHardness(5.0F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.sapphireBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:sapphireBlock").setBlockName("sapphire_block").setHardness(5.0F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.aquamarineBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:aquamarine_block").setBlockName("aquamarine_block").setHardness(4.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.ametrineBlock = new BlockAmetrine(Material.rock).setStepSound(Block.soundTypeMetal).setBlockName("ametrineBlock").setHardness(7.0F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.dtenebriumOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:dtenebrium_ore").setBlockName("dtenebriumOre").setHardness(8.5F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.tenebriumOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:tenebrium").setBlockName("tenebrium_ore").setHardness(8.5F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.tenebriumBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:tenebriumBlock").setBlockName("tenebrium_block").setHardness(10.5F).setResistance(20.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.forgottenGemstoneOre = new BlockFragmentedBedrockOre(Material.rock, DeeperItems.forgottenGemstone, 1, 1, true, 7, 10).setBlockTextureName("deepercaves:forgotten_gemstone_ore").setBlockName("forgottenGemstoneOre").setHardness(45.5F).setResistance(1500000.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.fakeBedrock = new BlockFakeBedrock(Material.rock).setBlockTextureName("minecraft:bedrock").setBlockName("fakeBedrock").setHardness(45.5F).setResistance(1500000.0F).setBlockUnbreakable().setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.forgottenGemstoneBlock = new BlockFakeBedrock(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:forgotten_gemstone_block").setBlockName("forgottenGemstoneBlock").setHardness(45.5F).setResistance(1500000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.barrierLayer = new BlockBarrier(Material.rock).setBlockTextureName("deepercaves:barrier_layer").setBlockName("barrierLayer").setHardness(45.5F).setResistance(1500000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves).setBlockUnbreakable();

        DeeperBlocks.darkCobblestone = new BlockBase(Material.rock).setBlockTextureName("deepercaves:dark_cobblestone").setBlockName("darkCobblestone").setHardness(6.0F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //dark cobblestone
        DeeperBlocks.darkStone = new BlockNewStone(DeeperBlocks.darkCobblestone).setBlockTextureName("deepercaves:dark_stone").setBlockName("darkStone").setHardness(4.5F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //dark stone

        DeeperBlocks.dvesperiteOre = new BlockOreBase(Material.rock, DeeperItems.vesperiteGem, 1, 1, true, 5, 8).setBlockTextureName("deepercaves:dvesperite_ore").setBlockName("vesperiteOre").setHardness(5.0F).setResistance(8.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.vesperiteOre = new BlockOreBase(Material.rock, DeeperItems.vesperiteGem, 1, 1, true, 5, 8).setBlockTextureName("deepercaves:vesperite_ore").setBlockName("ddvesperiteOre").setHardness(9.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);

        DeeperBlocks.abandonedCobblestone = new BlockBase(Material.rock).setBlockTextureName("deepercaves:abandoned_cobblestone").setBlockName("abandonedCavesCobblestone").setHardness(3.3F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //abandoned cobblestone
        DeeperBlocks.abandonedStone = new BlockNewStone(DeeperBlocks.abandonedCobblestone).setBlockTextureName("deepercaves:abandoned_stone").setBlockName("abandonedCavesStone").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //abandoned stone
        
        DeeperBlocks.forgottenCobble = new BlockBase(Material.rock).setBlockTextureName("deepercaves:forgotten_cobblestone").setBlockName("forgottenCobble").setHardness(4.7F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.forgottenStone = new BlockNewStone(DeeperBlocks.forgottenCobble).setBlockTextureName("deepercaves:forgotten_stone").setBlockName("forgottenStone").setHardness(3.5F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //deep stone

        DeeperBlocks.deepCobblestone = new BlockBase(Material.rock).setBlockTextureName("deepercaves:deep_cobblestone").setBlockName("deepCobblestone").setHardness(4.7F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //deep cobblestone
        DeeperBlocks.deepStone = new BlockNewStone(DeeperBlocks.deepCobblestone).setBlockTextureName("deepercaves:deep_stone").setBlockName("deepStone").setHardness(3.5F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //deep stone

        DeeperBlocks.cooledObsidian = new BlockBase(Material.rock).setBlockTextureName("deepercaves:cooled_obsidian").setBlockName("cooledObsidian").setHardness(85.0F).setResistance(8000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.heatedObsidian = new BlockBase(Material.rock).setBlockTextureName("deepercaves:heated_obsidian").setBlockName("heatedObsidian").setHardness(30.0F).setResistance(4000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.vesperiteBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:vesperite_block").setBlockName("vesperiteBlock").setHardness(5.0F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        

        DeeperBlocks.fragmentedCobble = new BlockBase(Material.rock).setBlockTextureName("deepercaves:fragmented_cobblestone").setBlockName("fragmentedCobble").setHardness(1.0F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //!!!
        
        DeeperBlocks.soulStone = new BlockBase(Material.rock).setBlockTextureName("deepercaves:soul_stone").setBlockName("soulStone").setHardness(4.0F).setResistance(13.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.corruptedSoulStone = new BlockBase(Material.rock).setBlockTextureName("deepercaves:corrupted_soul_stone").setBlockName("corruptedSoulStone").setHardness(3.0F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.cryingObsidian = new BlockCryingObsidian(Material.rock).setBlockTextureName("deepercaves:crying_obsidian").setBlockName("cryingObsidian").setHardness(60.0F).setResistance(6000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.dprisciumOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:dpriscium_ore").setBlockName("prisciumOre").setHardness(5.0F).setResistance(8.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.prisciumOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:priscium_ore").setBlockName("dpprisciumOre").setHardness(8.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.prisciumBlock = new BlockPriscium(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:priscium_block").setBlockName("prisciumBlock").setHardness(6.0F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.ddevanesciteOre = new BlockOreBase(Material.rock, DeeperItems.evanesciteGem, 1, 1, true, 3, 6).setBlockTextureName("deepercaves:ddevanescite_ore").setBlockName("evanesciteOre").setHardness(9.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);

        DeeperBlocks.evanesciteOre = new BlockOreBase(Material.rock, DeeperItems.evanesciteGem, 1, 1, true, 3, 6).setBlockTextureName("deepercaves:evanescite_ore").setBlockName("dpevanesciteOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.evanesciteBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:evanescite_block").setBlockName("evanesciteBlock").setHardness(6.0F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.dpcoalOre = new BlockVanillaOre(Material.rock, Blocks.coal_ore).setBlockTextureName("deepercaves:dpcoal_ore").setBlockName("dpcoalOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dpironOre = new BlockVanillaOre(Material.rock, Blocks.iron_ore).setBlockTextureName("deepercaves:dpiron_ore").setBlockName("dpironOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dpgoldOre = new BlockVanillaOre(Material.rock, Blocks.gold_ore).setBlockTextureName("deepercaves:dpgold_ore").setBlockName("dpgoldOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dplapisOre = new BlockVanillaOre(Material.rock, Blocks.lapis_ore).setBlockTextureName("deepercaves:dplapis_ore").setBlockName("dplapisOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dpredstoneOre = new BlockVanillaRedstoneOre(false).setBlockTextureName("deepercaves:dpredstone_ore").setBlockName("dpredstoneOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dpredstoneOre_glowing = new BlockVanillaRedstoneOre(true).setBlockTextureName("deepercaves:dpredstone_ore").setBlockName("dpredstoneOre").setHardness(7.0F).setResistance(7.0F).setLightLevel(0.625F);
        DeeperBlocks.dpdiamondOre = new BlockVanillaOre(Material.rock, Blocks.diamond_ore).setBlockTextureName("deepercaves:dpdiamond_ore").setBlockName("dpdiamondOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        DeeperBlocks.dpemeraldOre = new BlockVanillaOre(Material.rock, Blocks.emerald_ore).setBlockTextureName("deepercaves:dpemerald_ore").setBlockName("dpemeraldOre").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);
        
        DeeperBlocks.crystal = new BlockCrystal(Material.glass).setBlockName("crystal").setLightOpacity(0).setHardness(1.0F).setResistance(2.0F).setStepSound(Block.soundTypeGlass).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.rubyBlock = new BlockBase(Material.rock).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:rubyBlock").setBlockName("ruby_block").setHardness(3.0F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.magmaStone = new BlockMagmaStone(Material.rock).setBlockTextureName("deepercaves:magma_stone").setBlockName("magma_stone").setHardness(2.2F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        
        DeeperBlocks.rottenPlanks = new BlockBase(Material.wood).setStepSound(Block.soundTypeWood).setBlockTextureName("deepercaves:rotting_planks").setBlockName("rotten_planks").setHardness(1.2F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.rottenDoor = new BlockDoorBase(Material.wood, DeeperItems.rottenDoor).setStepSound(Block.soundTypeWood).setBlockTextureName("deepercaves:rotting_door").setBlockName("rotten_door").setLightOpacity(0).setHardness(1.2F).setResistance(5.0F);
        DeeperBlocks.rottenTrapdoor = new BlockTrapdoorBase(Material.wood).setStepSound(Block.soundTypeWood).setBlockTextureName("deepercaves:rotting_trapdoor").setBlockName("rotten_trapdoor").setLightOpacity(0).setHardness(1.2F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.rottenLadder = new BlockLadderBase(Material.wood).setStepSound(Block.soundTypeWood).setBlockTextureName("deepercaves:rotting_ladder").setBlockName("rotten_ladder").setLightOpacity(0).setHardness(1.2F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.rottenFence = new BlockFenceBase("deepercaves:rotting_planks", Material.wood).setStepSound(Block.soundTypeWood).setBlockName("rotten_fence").setLightOpacity(0).setHardness(1.2F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.rottenPressurePlate = new BlockPressurePlateBase("deepercaves:rotting_planks", Material.wood, BlockPressurePlate.Sensitivity.everything).setStepSound(Block.soundTypeWood).setBlockName("rotten_pressure_plate").setLightOpacity(0).setHardness(1.2F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);


        DeeperBlocks.rustedBars = new BlockRustedBars("deepercaves:rusty_bars", "deepercaves:rusty_bars", Material.iron, true).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:rusty_bars").setBlockName("rusted_iron_bars").setLightOpacity(0).setHardness(1.2F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.incenditeOre = new BlockOreBase(Material.rock, DeeperItems.incenditeGem, 1, 0, true, 3, 6).setBlockTextureName("deepercaves:incendite_ore").setBlockName("incendite_ore").setHardness(5.0F).setResistance(6.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);

        DeeperBlocks.profundiumOre = new BlockBase(Material.rock).setBlockTextureName("deepercaves:profundium_ore").setBlockName("profundium_ore").setHardness(7.0F).setResistance(7.0F).setCreativeTab(DeeperCaves.tabDeeperCavesOres);

        DeeperBlocks.robustiumRaw = new BlockBase(Material.rock).setBlockTextureName("deepercaves:raw_robustium").setBlockName("robustiumRaw").setHardness(5.0F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.deepStoneBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:deep_stone_brick").setBlockName("deepStoneBrick").setHardness(3.5F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //deep stone
        DeeperBlocks.deepStoneStairs = new BlockStairsBase(DeeperBlocks.deepStone, 0).setBlockName("deepStoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //deep stone
        DeeperBlocks.deepCobblestoneStairs = new BlockStairsBase(DeeperBlocks.deepCobblestone, 0).setBlockName("deepCobblestoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //deep stone
        DeeperBlocks.deepStoneBrickStairs = new BlockStairsBase(DeeperBlocks.deepStoneBrick, 0).setBlockName("deepStoneBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.abandonedStoneBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:abandoned_stone_brick").setBlockName("abandonedStoneBrick").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //abandoned stone
        DeeperBlocks.abandonedStoneStairs = new BlockStairsBase(DeeperBlocks.abandonedStone, 0).setBlockName("abandonedCavesStoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //abandoned stone
        DeeperBlocks.abandonedCobblestoneStairs = new BlockStairsBase(DeeperBlocks.abandonedCobblestone, 0).setBlockName("abandonedCavesCobblestoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //abandoned stone
        DeeperBlocks.abandonedStoneBrickStairs = new BlockStairsBase(DeeperBlocks.abandonedStoneBrick, 0).setBlockName("abandonedStoneBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.darkStoneBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:dark_stone_brick").setBlockName("darkStoneBrick").setHardness(4.5F).setResistance(15.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //dark stone
        DeeperBlocks.darkStoneStairs = new BlockStairsBase(DeeperBlocks.darkStone, 0).setBlockName("darkStoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //dark stone
        DeeperBlocks.darkCobblestoneStairs = new BlockStairsBase(DeeperBlocks.darkCobblestone, 0).setBlockName("darkCobblestoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //dark stone
        DeeperBlocks.darkStoneBrickStairs = new BlockStairsBase(DeeperBlocks.darkStoneBrick, 0).setBlockName("darkBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.forgottenStoneBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:forgotten_stone_brick").setBlockName("forgottenStoneBrick").setHardness(3.5F).setResistance(14.0F).setCreativeTab(DeeperCaves.tabDeeperCaves); //forgotten stone
        DeeperBlocks.forgottenStoneStairs = new BlockStairsBase(DeeperBlocks.forgottenStone, 0).setBlockName("forgottenStoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //forgotten stone
        DeeperBlocks.forgottenCobblestoneStairs = new BlockStairsBase(DeeperBlocks.forgottenCobble, 0).setBlockName("forgottenCobblestoneStairs").setCreativeTab(DeeperCaves.tabDeeperCaves); //forgotten stone
        DeeperBlocks.forgottenStoneBrickStairs = new BlockStairsBase(DeeperBlocks.forgottenStoneBrick, 0).setBlockName("forgottenStoneBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.sculk = new BlockSculkBase(DeeperMaterials.sculk, true, 1).setStepSound(DeeperMaterials.sculkSound).setBlockTextureName("deepercaves:sculk").setBlockName("sculkBlock").setHardness(0.2F).setResistance(0.33F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkSensor = new BlockSculkSensor(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkSensorSound).setBlockName("sculkSensor").setHardness(1.5F).setResistance(2.5F).setLightLevel(0.067F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkVein = new BlockSculkVein(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkVeinSound).setBlockTextureName("deepercaves:sculk_vein").setBlockName("sculkVein").setHardness(0.2F).setResistance(0.33F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkVines = new BlockSculkVine(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkVeinSound).setLightLevel(0.4F).setBlockTextureName("deepercaves:sculk_vines").setBlockName("sculkVines").setHardness(0.2F).setResistance(0.2F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkKelp = new BlockSculkTendril(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkVeinSound).setLightLevel(0.27F).setBlockTextureName("deepercaves:sculk_kelp").setBlockName("sculkKelp").setHardness(0.2F).setResistance(0.2F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkKelpRoot = new BlockSculkTendrilRoot(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkVeinSound).setLightLevel(0.27F).setBlockTextureName("deepercaves:sculk_kelp").setBlockName("sculkKelpRoot").setHardness(0.2F).setResistance(0.2F);

        DeeperBlocks.sculkFlesh = new BlockSculkBase(DeeperMaterials.sculk, false, 2).setStepSound(DeeperMaterials.sculkSound).setBlockTextureName("deepercaves:sculk_flesh").setBlockName("sculkFlesh").setHardness(0.5F).setResistance(0.5F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkCatalyst = new BlockSculkCatalyst(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkCatalystSound).setBlockTextureName("deepercaves:sculk_catalyst").setHardness(3.0F).setResistance(5.0F).setLightLevel(0.4F).setBlockName("sculkCatalyst").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkShrieker = new BlockSculkShrieker(DeeperMaterials.sculk).setStepSound(DeeperMaterials.sculkShriekerSound).setBlockName("sculkShrieker").setHardness(3.0F).setResistance(5.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkBone = new BlockSculkBone(DeeperMaterials.sculkBone, false).setStepSound(DeeperMaterials.sculkSound).setBlockName("sculkBone").setHardness(50.0F).setResistance(1000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkBigBone = new BlockSculkBigBone(DeeperMaterials.sculkBone, false).setStepSound(DeeperMaterials.sculkSound).setBlockName("sculkBigBone").setHardness(50.0F).setResistance(1000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.sculkMarrow = new BlockSculkBase(DeeperMaterials.sculkBone, false, 3).setStepSound(DeeperMaterials.sculkSound).setBlockTextureName("deepercaves:sculk_marrow").setBlockName("sculkMarrow").setHardness(50.0F).setResistance(1000.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);


        DeeperBlocks.sculkGrass = new BlockSculkGrass(Material.plants).setStepSound(DeeperMaterials.sculkVeinSound).setBlockName("sculkGrass").setHardness(0.05F).setResistance(0.1F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.granite = new BlockVanillaStone("granite").setBlockName("granite").setHardness(1.5F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.graniteBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:granite_brick").setBlockName("graniteBrick").setHardness(1.5F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.graniteStairs = new BlockStairsBase(DeeperBlocks.granite, 0).setBlockName("graniteStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.polishedGraniteStairs = new BlockStairsBase(DeeperBlocks.granite, 1).setBlockName("polishedGraniteStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.graniteBrickStairs = new BlockStairsBase(DeeperBlocks.graniteBrick, 0).setBlockName("graniteBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.andesite = new BlockVanillaStone("andesite").setBlockName("andesite").setHardness(1.5F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.andesiteBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:andesite_brick").setBlockName("andesiteBrick").setHardness(1.5F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.andesiteStairs = new BlockStairsBase(DeeperBlocks.andesite, 0).setBlockName("andesiteStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.polishedAndesiteStairs = new BlockStairsBase(DeeperBlocks.andesite, 1).setBlockName("polishedAndesiteStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.andesiteBrickStairs = new BlockStairsBase(DeeperBlocks.andesiteBrick, 0).setBlockName("andesiteBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.diorite = new BlockVanillaStone("diorite").setBlockName("diorite").setHardness(1.5F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.dioriteBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:diorite_brick").setBlockName("dioriteBrick").setHardness(1.5F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.dioriteStairs = new BlockStairsBase(DeeperBlocks.diorite, 0).setBlockName("dioriteStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.polishedDioriteStairs = new BlockStairsBase(DeeperBlocks.diorite, 1).setBlockName("polishedDioriteStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.dioriteBrickStairs = new BlockStairsBase(DeeperBlocks.dioriteBrick, 0).setBlockName("dioriteBrickStairs").setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.basalt = new BlockBasaltColumn(Material.rock, false).setBlockName("basalt").setHardness(4.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.deepslate = new BlockDeepslate(Material.rock, false).setBlockName("deepslate").setHardness(4.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.deepslateBricks = new BlockBase(Material.rock).setBlockTextureName("deepercaves:deepslate_bricks").setBlockName("deepslateBricks").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.deepslateTiles = new BlockBase(Material.rock).setBlockTextureName("deepercaves:deepslate_tiles").setBlockName("deepslateTiles").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.polishedDeepslate = new BlockBase(Material.rock).setBlockTextureName("deepercaves:polished_deepslate").setBlockName("polishedDeepslate").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.smoothBasalt = new BlockBase(Material.rock).setBlockTextureName("deepercaves:smooth_basalt").setBlockName("smoothBasalt").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.basaltBricks = new BlockBase(Material.rock).setBlockTextureName("deepercaves:basalt_bricks").setBlockName("basaltBricks").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.lirilvenBrick = new BlockBase(Material.rock).setBlockTextureName("deepercaves:lirilven_brick").setBlockName("lirilvenBrick").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.lirilvenPillar = new BlockColumn(Material.rock, "lirilven_pillar").setBlockName("lirilvenPillar").setHardness(4.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.lirilvenBrickChiseled = new BlockColumn(Material.rock, "chiseled_lirilven_brick").setBlockName("lirilvenBrickChiseled").setHardness(4.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.lirilvenPillarReinforced = new BlockColumn(Material.rock, "reinforced_lirilven_pillar").setBlockName("lirilvenPillarReinforced").setHardness(4.0F).setResistance(10.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.lirilvenStonePolished = new BlockBase(Material.rock).setBlockTextureName("deepercaves:polished_lirilven_stone").setBlockName("lirilvenStonePolished").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.prisciumBulb = new BlockPrisciumBulb(Material.iron, false).setStepSound(Block.soundTypeMetal).setBlockName("prisciumBulb").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);
        DeeperBlocks.prisciumBulbLit = new BlockPrisciumBulb(Material.iron, true).setStepSound(Block.soundTypeMetal).setLightLevel(1.0F).setBlockName("prisciumBulbLit").setHardness(2.5F).setResistance(12.0F);
        DeeperBlocks.prisciumGrate = new BlockTransparentBase(Material.iron).setStepSound(Block.soundTypeMetal).setBlockTextureName("deepercaves:priscium_grate").setBlockName("prisciumGrate").setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);

        DeeperBlocks.prisciumTrapdoor = new BlockTrapdoorBase(Material.iron).setBlockTextureName("deepercaves:priscium_trapdoor").setStepSound(Block.soundTypeMetal).setBlockName("priscium_trapdoor").setLightOpacity(0).setHardness(2.5F).setResistance(12.0F).setCreativeTab(DeeperCaves.tabDeeperCaves);


    }
    public void setupHarvestLevels()
    {
        /*Setting up block harvest levels*/
        DeeperBlocks.silverOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ddsilverOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.silverBlock.setHarvestLevel("pickaxe", 2);
        
        DeeperBlocks.sapphireOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.sapphireBlock.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.aquamarineOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.aquamarineBlock.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ametrineOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.ametrineBlock.setHarvestLevel("pickaxe", 3);
        
        
        DeeperBlocks.ccoalOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.cironOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.cgoldOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.clapisOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.credstoneOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.credstoneOre_glowing.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.cdiamondOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.cemeraldOre.setHarvestLevel("pickaxe", 3);
        
        DeeperBlocks.dccoalOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.dcironOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dcgoldOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dclapisOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dcredstoneOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dcredstoneOre_glowing.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dcdiamondOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dcemeraldOre.setHarvestLevel("pickaxe", 3);
        
        DeeperBlocks.dcsilverOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dcsapphireOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dcaquamarineOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.dcrubyOre.setHarvestLevel("pickaxe", 3);
        
        DeeperBlocks.csilverOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.csapphireOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.caquamarineOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.crubyOre.setHarvestLevel("pickaxe", 3);
        
        DeeperBlocks.ddcoalOre.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.ddironOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.ddgoldOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ddlapisOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.ddredstoneOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ddredstoneOre_glowing.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dddiamondOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ddemeraldOre.setHarvestLevel("pickaxe", 2);

        DeeperBlocks.ncoalOre.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.nironOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.ngoldOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.nlapisOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.nredstoneOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.nredstoneOre_glowing.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ndiamondOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.nemeraldOre.setHarvestLevel("pickaxe", 2);
        
        DeeperBlocks.fragmentedBedrock.setHarvestLevel("pickaxe", 4);

        DeeperBlocks.dtenebriumOre.setHarvestLevel("pickaxe", 4);
        DeeperBlocks.tenebriumOre.setHarvestLevel("pickaxe", 4);
        DeeperBlocks.tenebriumBlock.setHarvestLevel("pickaxe", 4);
      
        DeeperBlocks.forgottenGemstoneOre.setHarvestLevel("pickaxe", 4);
        
        DeeperBlocks.forgottenGemstoneBlock.setHarvestLevel("pickaxe", 4);

        DeeperBlocks.dvesperiteOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.vesperiteOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.vesperiteBlock.setHarvestLevel("pickaxe", 3);
        
        DeeperBlocks.cooledObsidian.setHarvestLevel("pickaxe", 4);
        DeeperBlocks.heatedObsidian.setHarvestLevel("pickaxe", 2);

        DeeperBlocks.deepStone.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.deepCobblestone.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.darkStone.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.darkCobblestone.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.abandonedStone.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.abandonedCobblestone.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.abandonedCobblestoneStairs.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.abandonedStoneBrick.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.abandonedStoneStairs.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.abandonedStoneBrickStairs.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.forgottenStone.setHarvestLevel("pickaxe", 2);

        DeeperBlocks.deepCobblestoneStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.deepStoneBrick.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.deepStoneStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.deepStoneBrickStairs.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.darkCobblestoneStairs.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.darkStoneBrick.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.darkStoneStairs.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.darkStoneBrickStairs.setHarvestLevel("pickaxe", 1);

        DeeperBlocks.forgottenCobblestoneStairs.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.forgottenStoneBrick.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.forgottenStoneStairs.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.forgottenStoneBrickStairs.setHarvestLevel("pickaxe", 2);
        
        DeeperBlocks.cryingObsidian.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.soulStone.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.corruptedSoulStone.setHarvestLevel("pickaxe", 2);
        
        DeeperBlocks.fragmentedCobble.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.dprisciumOre.setHarvestLevel("pickaxe", 4);
        DeeperBlocks.prisciumOre.setHarvestLevel("pickaxe", 4);
        DeeperBlocks.prisciumBlock.setHarvestLevel("pickaxe", 4);

        DeeperBlocks.ddevanesciteOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.evanesciteOre.setHarvestLevel("pickaxe", 3);
        DeeperBlocks.evanesciteBlock.setHarvestLevel("pickaxe", 3);

        DeeperBlocks.dcoalOre.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.dironOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.dgoldOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dlapisOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.dredstoneOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dredstoneOre_glowing.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.ddiamondOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.demeraldOre.setHarvestLevel("pickaxe", 2);
        
        DeeperBlocks.dpcoalOre.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.dpironOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.dpgoldOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dplapisOre.setHarvestLevel("pickaxe", 1);
        DeeperBlocks.dpredstoneOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dpredstoneOre_glowing.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dpdiamondOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.dpemeraldOre.setHarvestLevel("pickaxe", 2);
        
        DeeperBlocks.crystal.setHarvestLevel("pickaxe", 0);
        
        DeeperBlocks.rubyOre.setHarvestLevel("pickaxe", 2);
        DeeperBlocks.rubyBlock.setHarvestLevel("pickaxe", 2);

        DeeperBlocks.incenditeOre.setHarvestLevel("pickaxe", 4);
        DeeperBlocks.profundiumOre.setHarvestLevel("pickaxe", 4);

        DeeperBlocks.forgottenCobble.setHarvestLevel("pickaxe", 2);

        DeeperBlocks.magmaStone.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.prisciumTrapdoor.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.robustiumRaw.setHarvestLevel("pickaxe", 4);

        DeeperBlocks.sculk.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkCatalyst.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkVines.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkKelp.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkKelpRoot.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkVein.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkFlesh.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkSensor.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkShrieker.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkGrass.setHarvestLevel("axe", 0);
        DeeperBlocks.sculkBone.setHarvestLevel("axe", 3);
        DeeperBlocks.sculkBigBone.setHarvestLevel("axe", 3);
        DeeperBlocks.sculkMarrow.setHarvestLevel("axe", 2);


        DeeperBlocks.granite.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.polishedGraniteStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.graniteBrick.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.graniteStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.graniteBrickStairs.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.andesite.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.polishedAndesiteStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.andesiteBrick.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.andesiteStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.andesiteBrickStairs.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.diorite.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.polishedDioriteStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.dioriteBrick.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.dioriteStairs.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.dioriteBrickStairs.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.basalt.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.smoothBasalt.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.basaltBricks.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.deepslate.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.deepslateBricks.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.deepslateTiles.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.polishedDeepslate.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.lirilvenBrick.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.lirilvenPillar.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.lirilvenBrickChiseled.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.lirilvenPillarReinforced.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.lirilvenStonePolished.setHarvestLevel("pickaxe", 0);

        DeeperBlocks.prisciumBulb.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.prisciumBulbLit.setHarvestLevel("pickaxe", 0);
        DeeperBlocks.prisciumGrate.setHarvestLevel("pickaxe", 0);

    }
    
}
