package com.rustbuild.item;

import com.rustbuild.RustBuild;
import com.rustbuild.registry.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentString;

public class ItemBuildingPlan extends Item {
    private static final String[] PIECES = {"foundation","triangle","wall","doorway","floor","stairs","roof"};
    private static final String[] LABELS = {"Square foundation","Triangle foundation","Wall","Doorway","Floor","Stairs","Roof"};
    public ItemBuildingPlan() {
        setRegistryName(RustBuild.MODID, "building_plan");
        setUnlocalizedName(RustBuild.MODID + ".building_plan");
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.TOOLS);
        setMaxStackSize(1);
    }
    private int selected(ItemStack s) {
        if (!s.hasTagCompound()) return 0;
        return Math.floorMod(s.getTagCompound().getInteger("Piece"), PIECES.length);
    }
    private void setSelected(ItemStack s, int n) {
        if (!s.hasTagCompound()) s.setTagCompound(new NBTTagCompound());
        s.getTagCompound().setInteger("Piece", Math.floorMod(n, PIECES.length));
    }
    @Override public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (player.isSneaking()) {
            int next = (selected(stack) + 1) % PIECES.length;
            setSelected(stack, next);
            if (!world.isRemote) player.sendStatusMessage(new TextComponentString("Building plan: " + LABELS[next]), true);
            return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
        }
        return new ActionResult<ItemStack>(EnumActionResult.PASS, stack);
    }
    private Block blockFor(int tier, int piece) {
        Block[][] tiers = {
            {ModBlocks.TWIG_FOUNDATION,ModBlocks.TWIG_TRIANGLE,ModBlocks.TWIG_WALL,ModBlocks.TWIG_DOORWAY,ModBlocks.TWIG_FLOOR,ModBlocks.TWIG_STAIRS,ModBlocks.TWIG_ROOF},
            {ModBlocks.WOOD_FOUNDATION,ModBlocks.WOOD_TRIANGLE,ModBlocks.WOOD_WALL,ModBlocks.WOOD_DOORWAY,ModBlocks.WOOD_FLOOR,ModBlocks.WOOD_STAIRS,ModBlocks.WOOD_ROOF},
            {ModBlocks.STONE_FOUNDATION,ModBlocks.STONE_TRIANGLE,ModBlocks.STONE_WALL,ModBlocks.STONE_DOORWAY,ModBlocks.STONE_FLOOR,ModBlocks.STONE_STAIRS,ModBlocks.STONE_ROOF},
            {ModBlocks.METAL_FOUNDATION,ModBlocks.METAL_TRIANGLE,ModBlocks.METAL_WALL,ModBlocks.METAL_DOORWAY,ModBlocks.METAL_FLOOR,ModBlocks.METAL_STAIRS,ModBlocks.METAL_ROOF},
            {ModBlocks.ARMORED_FOUNDATION,ModBlocks.ARMORED_TRIANGLE,ModBlocks.ARMORED_WALL,ModBlocks.ARMORED_DOORWAY,ModBlocks.ARMORED_FLOOR,ModBlocks.ARMORED_STAIRS,ModBlocks.ARMORED_ROOF}
        };
        return tiers[tier][piece];
    }
    @Override public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand,
            EnumFacing side, float hitX, float hitY, float hitZ) {
        ItemStack stack = player.getHeldItem(hand);
        BlockPos target = pos.offset(side);
        if (!world.isBlockLoaded(target) || !world.isBlockModifiable(player, target)) return EnumActionResult.FAIL;
        Block chosen = blockFor(0, selected(stack));
        if (!world.isAirBlock(target) || !chosen.canPlaceBlockAt(world, target)) return EnumActionResult.FAIL;
        if (!world.isRemote) world.setBlockState(target, chosen.getDefaultState(), 3);
        return EnumActionResult.SUCCESS;
    }
    public static String selectedLabel(ItemStack stack) {
        int i = 0;
        if (stack.hasTagCompound()) i = Math.floorMod(stack.getTagCompound().getInteger("Piece"), PIECES.length);
        return LABELS[i];
    }
}
