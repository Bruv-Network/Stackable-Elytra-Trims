package com.golem.stackableelytratrims.fabric;

//? if fabric {
import com.golem.stackableelytratrims.client.StackableElytraTrimsClient;
import net.fabricmc.api.ClientModInitializer;

public final class StackableElytraTrimsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        StackableElytraTrimsClient.init();
    }
}
//?}
