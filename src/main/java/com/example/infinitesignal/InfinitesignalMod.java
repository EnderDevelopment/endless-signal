package com.example.infinitesignal;

import net.fabricmc.api.ModInitializer;

public final class InfinitesignalMod implements ModInitializer {
    public static final String MOD_ID = "infinitesignal";

    @Override
    public void onInitialize() {
        ModBlocks.init();
    }
}
