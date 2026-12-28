package com.exemplo.historia.event;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.registry.ModItems;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HistoriaMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PlayerJoinHandler {
    private static final String GUIDE_GIVEN_KEY = "historia_guia_inicial_entregue";
    private PlayerJoinHandler() {}

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || player.getPersistentData().getBoolean(GUIDE_GIVEN_KEY)) return;

        player.getPersistentData().putBoolean(GUIDE_GIVEN_KEY, true);
        ItemStack guide = new ItemStack(ModItems.GUIA_INICIAL.get());
        if (!player.getInventory().add(guide)) player.drop(guide, false);
        player.sendSystemMessage(net.minecraft.network.chat.Component.translatable("guide.historia.received"));
        HistoriaMod.LOGGER.info("Guia inicial entregue ao jogador {}.", player.getGameProfile().getName());
    }
}
