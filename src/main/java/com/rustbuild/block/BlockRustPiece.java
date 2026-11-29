package com.rustbuild.block;

import com.rustbuild.RustBuild;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.ResourceLocation;

public class BlockRustPiece extends Block {
    private final String piece;
    public BlockRustPiece(String name, String piece, float hardness, float resistance) {
        super(Material.WOOD);
        this.piece = piece;
        setRegistryName(new ResourceLocation(RustBuild.MODID, name));
        setUnlocalizedName(RustBuild.MODID + "." + name);
        setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
        setHardness(hardness);
        setResistance(resistance);
        setHarvestLevel("axe", 0);
    }
    public String getPiece() { return piece; }
    @Override public BlockRenderLayer getBlockLayer() { return BlockRenderLayer.SOLID; }
}
