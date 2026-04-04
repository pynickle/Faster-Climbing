package com.euphony.faster_climbing.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class FasterClimbingFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(FasterClimbingFabricClient::onClientTickStart);
    }

    private static void onClientTickStart(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (player != null) {
            com.euphony.faster_climbing.events.FasterClimbingEvent.playerPre(player);
        }
    }
}
