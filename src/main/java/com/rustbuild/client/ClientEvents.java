package com.rustbuild.client;

import com.rustbuild.item.ItemBuildingPlan;
import com.rustbuild.registry.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;

public class ClientEvents {
    public static void init() { MinecraftForge.EVENT_BUS.register(new ClientEvents()); }
    @SubscribeEvent public void renderPreview(RenderWorldLastEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.world == null || mc.player.getHeldItemMainhand().getItem() != ModItems.BUILDING_PLAN) return;
        RayTraceResult hit = mc.objectMouseOver;
        if (hit == null || hit.typeOfHit != RayTraceResult.Type.BLOCK) return;
        BlockPos p = hit.getBlockPos().offset(hit.sideHit);
        AxisAlignedBB bb = new AxisAlignedBB(p.getX(),p.getY(),p.getZ(),p.getX()+1,p.getY()+1,p.getZ()+1);
        double x=mc.getRenderManager().viewerPosX, y=mc.getRenderManager().viewerPosY, z=mc.getRenderManager().viewerPosZ;
        GlStateManager.disableTexture2D(); GlStateManager.disableLighting();
        RenderGlobal.drawSelectionBoundingBox(bb.offset(-x,-y,-z),0.25F,0.9F,0.35F,0.8F);
        GlStateManager.enableLighting(); GlStateManager.enableTexture2D();
    }
}
