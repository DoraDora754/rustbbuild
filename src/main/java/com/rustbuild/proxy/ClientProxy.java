package com.rustbuild.proxy;
import com.rustbuild.client.ClientEvents;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
@SideOnly(Side.CLIENT)
public class ClientProxy {
    public static void init() { ClientEvents.init(); }
}
