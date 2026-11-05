package com.golem.stackableelytratrims.client;

//? if >=1.21.5 {
import com.golem.stackableelytratrims.StackableElytraTrims;
//?}

public final class StackableElytraTrimsClient {

    private StackableElytraTrimsClient() {}

    public static void init() {
        //? if >=1.21.5 {
        // Elytra Trims' internals move between releases. A mismatch costs the stacked rendering, never the game.
        try {
            ElytraTrimRenderHook.register();
        } catch (LinkageError e) {
            StackableElytraTrims.LOGGER.error("This Elytra Trims version is not supported; elytras will show one trim", e);
        }
        //?}
    }
}
