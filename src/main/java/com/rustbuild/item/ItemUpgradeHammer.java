package com.rustbuild.item;

import com.rustbuild.RustBuild;
import com.rustbuild.block.BlockRustPiece;
import com.rustbuild.registry.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemUpgradeHammer extends Item {
    public ItemUpgradeHammer() {
        setRegistryName(RustBuild.MODID, "upgrade_hammer");
        setUnlocalizedName(RustBuild.MODID + ".upgrade_hammer");
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.TOOLS);
        setMaxStackSize(1);
        setMaxDamage(250);
    }
    @Override public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand,
            EnumFacing side, float hitX, float hitY, float hitZ) {
        Block current = world.getBlockState(pos).getBlock();
        if (!(current instanceof BlockRustPiece)) return EnumActionResult.PASS;
        BlockRustPiece piece = (BlockRustPiece) current;
        Block next = upgrade(piece);
        if (next == null) return EnumActionResult.FAIL;
        if (!world.isRemote) {
            world.setBlockState(pos, next.getDefaultState(), 3);
            if (!player.capabilities.isCreativeMode) player.getHeldItem(hand).damageItem(1, player);
        }
        return EnumActionResult.SUCCESS;
    }
    private Block upgrade(BlockRustPiece b) {
        String n = b.getRegistryName().getResourcePath();
        String[] tiers = {"twig_","wood_","stone_","metal_","armored_"};
        String suffix = n.substring(n.indexOf('_') + 1);
        int t = n.startsWith("twig_") ? 0 : n.startsWith("wood_") ? 1 : n.startsWith("stone_") ? 2 : n.startsWith("metal_") ? 3 : 4;
        if (t >= 4) return null;
        String next = tiers[t+1] + suffix;
        return net.minecraftforge.fml.common.registry.ForgeRegistries.BLOCKS.getValue(new ResourceLocation(RustBuild.MODID, next));
    }
}
