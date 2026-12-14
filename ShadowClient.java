
package com.shadow.client;

import net.fabricmc.api.ClientModInitializer;

public class ShadowClient implements ClientModInitializer {

    public static final String MOD_ID = "shadowclient";

    @Override
    public void onInitializeClient() {
        System.out.println("[Shadow Client] Loaded successfully!");

        PlacementModule.initialize();
    }
}
