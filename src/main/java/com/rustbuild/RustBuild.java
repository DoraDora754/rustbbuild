package com.rustbuild;

import com.rustbuild.registry.ModBlocks;
import com.rustbuild.registry.ModItems;
import com.rustbuild.proxy.CommonProxy;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = RustBuild.MODID,
    name = RustBuild.NAME,
    version = RustBuild.VERSION,
    acceptedMinecraftVersions = "[1.12.2]"
)
public class RustBuild {

    public static final String MODID = "rustbuild";
    public static final String NAME = "Rust Building";
    public static final String VERSION = "0.2.0";

    @SidedProxy(
        clientSide = "com.rustbuild.proxy.ClientProxy",
        serverSide = "com.rustbuild.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModBlocks.register();
        ModItems.register();

        if (proxy != null) {
            proxy.init();
        }
    }
}