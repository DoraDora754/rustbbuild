package com.rustbuild.registry;

import com.rustbuild.RustBuild;
import com.rustbuild.item.ItemBuildingPlan;
import com.rustbuild.item.ItemUpgradeHammer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;

@Mod.EventBusSubscriber
public final class ModItems {
    public static final Item BUILDING_PLAN = new ItemBuildingPlan();
    public static final Item UPGRADE_HAMMER = new ItemUpgradeHammer();
    private ModItems() {}
    public static void register() {}
    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(BUILDING_PLAN);
        event.getRegistry().register(UPGRADE_HAMMER);
        Block[] blocks = {
            ModBlocks.TWIG_FOUNDATION,ModBlocks.TWIG_TRIANGLE,ModBlocks.TWIG_WALL,ModBlocks.TWIG_DOORWAY,ModBlocks.TWIG_FLOOR,ModBlocks.TWIG_STAIRS,ModBlocks.TWIG_ROOF,
            ModBlocks.WOOD_FOUNDATION,ModBlocks.WOOD_TRIANGLE,ModBlocks.WOOD_WALL,ModBlocks.WOOD_DOORWAY,ModBlocks.WOOD_FLOOR,ModBlocks.WOOD_STAIRS,ModBlocks.WOOD_ROOF,
            ModBlocks.STONE_FOUNDATION,ModBlocks.STONE_TRIANGLE,ModBlocks.STONE_WALL,ModBlocks.STONE_DOORWAY,ModBlocks.STONE_FLOOR,ModBlocks.STONE_STAIRS,ModBlocks.STONE_ROOF,
            ModBlocks.METAL_FOUNDATION,ModBlocks.METAL_TRIANGLE,ModBlocks.METAL_WALL,ModBlocks.METAL_DOORWAY,ModBlocks.METAL_FLOOR,ModBlocks.METAL_STAIRS,ModBlocks.METAL_ROOF,
            ModBlocks.ARMORED_FOUNDATION,ModBlocks.ARMORED_TRIANGLE,ModBlocks.ARMORED_WALL,ModBlocks.ARMORED_DOORWAY,ModBlocks.ARMORED_FLOOR,ModBlocks.ARMORED_STAIRS,ModBlocks.ARMORED_ROOF
        };
        for (Block block : blocks) event.getRegistry().register(new ItemBlock(block).setRegistryName(block.getRegistryName()));
    }
}
