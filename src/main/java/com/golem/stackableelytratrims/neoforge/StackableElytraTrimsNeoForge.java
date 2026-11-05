package com.golem.stackableelytratrims.neoforge;

//? if neoforge {
/*import com.golem.stackableelytratrims.StackableElytraTrims;
import com.golem.stackableelytratrims.client.StackableElytraTrimsClient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(StackableElytraTrims.MOD_ID)
public final class StackableElytraTrimsNeoForge {
    public StackableElytraTrimsNeoForge(IEventBus modEventBus) {
        modEventBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        StackableElytraTrimsClient.init();
    }
}
*///?}
