package com.exemplo.historia.item;

import com.exemplo.historia.journal.RegistroHistoria;
import com.exemplo.historia.quest.MissaoHistoria;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class FragmentoInscricaoItem extends Item {
    public FragmentoInscricaoItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level,
            net.minecraft.world.entity.player.Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            boolean novoRegistro = RegistroHistoria.desbloquear(serverPlayer, RegistroHistoria.REGISTRO_001);
            boolean novaMissao = MissaoHistoria.concluir(serverPlayer, MissaoHistoria.MISSAO_001);

            serverPlayer.sendSystemMessage(Component.literal("REGISTRO 001 — UMA INSCRIÇÃO ESQUECIDA")
                    .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));
            serverPlayer.sendSystemMessage(Component.literal(RegistroHistoria.REGISTRO_001.descricao())
                    .withStyle(ChatFormatting.GRAY));

            if (novoRegistro) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Nova descoberta adicionada ao seu Diário de Campo.")
                        .withStyle(ChatFormatting.DARK_AQUA));
            } else {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Esta descoberta já está registrada no seu Diário de Campo.")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }

            if (novaMissao) {
                serverPlayer.sendSystemMessage(Component.literal("MISSÃO CONCLUÍDA: "
                        + MissaoHistoria.MISSAO_001.titulo())
                        .withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD));
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
