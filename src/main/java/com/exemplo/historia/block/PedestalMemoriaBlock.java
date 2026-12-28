package com.exemplo.historia.block;

import com.exemplo.historia.journal.RegistroHistoria;
import com.exemplo.historia.quest.MissaoHistoria;
import com.exemplo.historia.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class PedestalMemoriaBlock extends Block {
    public PedestalMemoriaBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(ModItems.CRISTAL_MEMORIA.get())) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            boolean novoRegistro = RegistroHistoria.desbloquear(
                    serverPlayer, RegistroHistoria.REGISTRO_002);
            boolean novaMissao = MissaoHistoria.concluir(
                    serverPlayer, MissaoHistoria.MISSAO_002);

            if (novoRegistro) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Novo registro descoberto: A Memória Adormecida."));
            } else {
                serverPlayer.sendSystemMessage(Component.literal(
                        "O pedestal reconhece o cristal. Esta memória já foi registrada."));
            }
            if (novaMissao) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Missão concluída: A memória adormecida."));
            }
            serverPlayer.sendSystemMessage(Component.literal(
                    "Uma voz ecoa: a memória não está no cristal, mas no lugar que ele recorda."));
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME,
                    SoundSource.BLOCKS, 1.0F, 0.85F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
