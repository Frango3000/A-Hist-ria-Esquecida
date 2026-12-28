package com.exemplo.historia.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class FragmentoInscricaoItem extends Item {
    public static final String REGISTRO_001_KEY = "historia_registro_001";

    public FragmentoInscricaoItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level,
            net.minecraft.world.entity.player.Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.getPersistentData().putBoolean(REGISTRO_001_KEY, true);
            serverPlayer.sendSystemMessage(Component.literal("REGISTRO 001 — UMA INSCRIÇÃO ESQUECIDA")
                    .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));
            serverPlayer.sendSystemMessage(Component.literal(
                    "A pedra está rachada. Entre as marcas gastas, ainda é possível distinguir a palavra: EXPEDIÇÃO.")
                    .withStyle(ChatFormatting.GRAY));
            serverPlayer.sendSystemMessage(Component.literal(
                    "O registro foi acrescentado ao seu Diário de Campo.")
                    .withStyle(ChatFormatting.DARK_AQUA));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
