package com.rustbuild.registry;

import com.rustbuild.block.BlockRustPiece;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public final class ModBlocks {
    public static final BlockRustPiece TWIG_FOUNDATION = piece("twig_foundation", "foundation", 0.5F, 1.0F);
    public static final BlockRustPiece TWIG_TRIANGLE = piece("twig_triangle", "triangle", 0.5F, 1.0F);
    public static final BlockRustPiece TWIG_WALL = piece("twig_wall", "wall", 0.5F, 1.0F);
    public static final BlockRustPiece TWIG_DOORWAY = piece("twig_doorway", "doorway", 0.5F, 1.0F);
    public static final BlockRustPiece TWIG_FLOOR = piece("twig_floor", "floor", 0.5F, 1.0F);
    public static final BlockRustPiece TWIG_STAIRS = piece("twig_stairs", "stairs", 0.5F, 1.0F);
    public static final BlockRustPiece TWIG_ROOF = piece("twig_roof", "roof", 0.5F, 1.0F);

    public static final BlockRustPiece WOOD_FOUNDATION = piece("wood_foundation", "foundation", 2.0F, 5.0F);
    public static final BlockRustPiece WOOD_TRIANGLE = piece("wood_triangle", "triangle", 2.0F, 5.0F);
    public static final BlockRustPiece WOOD_WALL = piece("wood_wall", "wall", 2.0F, 5.0F);
    public static final BlockRustPiece WOOD_DOORWAY = piece("wood_doorway", "doorway", 2.0F, 5.0F);
    public static final BlockRustPiece WOOD_FLOOR = piece("wood_floor", "floor", 2.0F, 5.0F);
    public static final BlockRustPiece WOOD_STAIRS = piece("wood_stairs", "stairs", 2.0F, 5.0F);
    public static final BlockRustPiece WOOD_ROOF = piece("wood_roof", "roof", 2.0F, 5.0F);

    public static final BlockRustPiece STONE_FOUNDATION = piece("stone_foundation", "foundation", 4.0F, 12.0F);
    public static final BlockRustPiece STONE_TRIANGLE = piece("stone_triangle", "triangle", 4.0F, 12.0F);
    public static final BlockRustPiece STONE_WALL = piece("stone_wall", "wall", 4.0F, 12.0F);
    public static final BlockRustPiece STONE_DOORWAY = piece("stone_doorway", "doorway", 4.0F, 12.0F);
    public static final BlockRustPiece STONE_FLOOR = piece("stone_floor", "floor", 4.0F, 12.0F);
    public static final BlockRustPiece STONE_STAIRS = piece("stone_stairs", "stairs", 4.0F, 12.0F);
    public static final BlockRustPiece STONE_ROOF = piece("stone_roof", "roof", 4.0F, 12.0F);

    public static final BlockRustPiece METAL_FOUNDATION = piece("metal_foundation", "foundation", 6.0F, 20.0F);
    public static final BlockRustPiece METAL_TRIANGLE = piece("metal_triangle", "triangle", 6.0F, 20.0F);
    public static final BlockRustPiece METAL_WALL = piece("metal_wall", "wall", 6.0F, 20.0F);
    public static final BlockRustPiece METAL_DOORWAY = piece("metal_doorway", "doorway", 6.0F, 20.0F);
    public static final BlockRustPiece METAL_FLOOR = piece("metal_floor", "floor", 6.0F, 20.0F);
    public static final BlockRustPiece METAL_STAIRS = piece("metal_stairs", "stairs", 6.0F, 20.0F);
    public static final BlockRustPiece METAL_ROOF = piece("metal_roof", "roof", 6.0F, 20.0F);

    public static final BlockRustPiece ARMORED_FOUNDATION = piece("armored_foundation", "foundation", 10.0F, 50.0F);
    public static final BlockRustPiece ARMORED_TRIANGLE = piece("armored_triangle", "triangle", 10.0F, 50.0F);
    public static final BlockRustPiece ARMORED_WALL = piece("armored_wall", "wall", 10.0F, 50.0F);
    public static final BlockRustPiece ARMORED_DOORWAY = piece("armored_doorway", "doorway", 10.0F, 50.0F);
    public static final BlockRustPiece ARMORED_FLOOR = piece("armored_floor", "floor", 10.0F, 50.0F);
    public static final BlockRustPiece ARMORED_STAIRS = piece("armored_stairs", "stairs", 10.0F, 50.0F);
    public static final BlockRustPiece ARMORED_ROOF = piece("armored_roof", "roof", 10.0F, 50.0F);

    private static BlockRustPiece piece(String n, String shape, float h, float r) {
        return new BlockRustPiece(n, shape, h, r);
    }
    private ModBlocks() {}

    public static void register() {}
    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        BlockRustPiece[] all = {
            TWIG_FOUNDATION,TWIG_TRIANGLE,TWIG_WALL,TWIG_DOORWAY,TWIG_FLOOR,TWIG_STAIRS,TWIG_ROOF,
            WOOD_FOUNDATION,WOOD_TRIANGLE,WOOD_WALL,WOOD_DOORWAY,WOOD_FLOOR,WOOD_STAIRS,WOOD_ROOF,
            STONE_FOUNDATION,STONE_TRIANGLE,STONE_WALL,STONE_DOORWAY,STONE_FLOOR,STONE_STAIRS,STONE_ROOF,
            METAL_FOUNDATION,METAL_TRIANGLE,METAL_WALL,METAL_DOORWAY,METAL_FLOOR,METAL_STAIRS,METAL_ROOF,
            ARMORED_FOUNDATION,ARMORED_TRIANGLE,ARMORED_WALL,ARMORED_DOORWAY,ARMORED_FLOOR,ARMORED_STAIRS,ARMORED_ROOF
        };
        for (BlockRustPiece b : all) event.getRegistry().register(b);
    }
}
