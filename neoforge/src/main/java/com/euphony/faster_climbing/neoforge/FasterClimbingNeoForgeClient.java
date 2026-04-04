package com.euphony.faster_climbing.neoforge;

import com.euphony.faster_climbing.FasterClimbing;
import com.euphony.faster_climbing.config.FasterClimbingConfig;
import com.euphony.faster_climbing.events.FasterClimbingEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = FasterClimbing.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber
public class FasterClimbingNeoForgeClient {
    public FasterClimbingNeoForgeClient(IEventBus bus) {
        ModLoadingContext.get().registerExtensionPoint(IConfigScreenFactory.class, () -> (client, screen) -> FasterClimbingConfig.makeScreen().generateScreen(screen));
    }

    @SubscribeEvent
    private static void onClientTickPre(ClientTickEvent.Pre event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            FasterClimbingEvent.playerPre(player);
        }
    }
}
