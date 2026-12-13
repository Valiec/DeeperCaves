package com.kpabr.DeeperCaves.block;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class BlockDoorBase extends BlockDoor {

    public Item itemDropped;

    public BlockDoorBase(Material wood, Item itemDropped) {
        super(wood);
        this.itemDropped = itemDropped;
    }

    @Override
    public Item getItemDropped(int meta, Random rand, int fortune)
    {
        return (meta & 8) != 0 ? null : this.itemDropped;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public Item getItem(World world, int x, int y, int z)
    {
        return this.itemDropped;
    }
}
