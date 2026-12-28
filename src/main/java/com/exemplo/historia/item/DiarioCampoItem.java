package com.exemplo.historia.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class DiarioCampoItem extends Item {
    public DiarioCampoItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level,
            net.minecraft.world.entity.player.Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.sendSystemMessage(Component.literal("DIÁRIO DE CAMPO")
                    .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));
            serverPlayer.sendSystemMessage(Component.literal("Registros descobertos:")
                    .withStyle(ChatFormatting.GRAY));
            if (serverPlayer.getPersistentData().getBoolean(FragmentoInscricaoItem.REGISTRO_001_KEY)) {
                serverPlayer.sendSystemMessage(Component.literal("✓ Registro 001 — Uma Inscrição Esquecida")
                        .withStyle(ChatFormatting.GREEN));
                serverPlayer.sendSystemMessage(Component.literal("A palavra EXPEDIÇÃO sobreviveu ao desgaste da pedra.")
                        .withStyle(ChatFormatting.DARK_AQUA));
            } else {
                serverPlayer.sendSystemMessage(Component.literal("• Nenhum registro encontrado ainda.")
                        .withStyle(ChatFormatting.DARK_GRAY));
                serverPlayer.sendSystemMessage(Component.literal("Investigue o Fragmento de Inscrição para descobrir o primeiro registro.")
                        .withStyle(ChatFormatting.GRAY));
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
