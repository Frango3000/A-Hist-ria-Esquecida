package com.exemplo.historia.command;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.registry.ModBlocks;
import com.exemplo.historia.registry.ModItems;
import com.exemplo.historia.worldgen.RuinaSuperficieFeature;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HistoriaMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class HistoriaCommands {
    private HistoriaCommands() {}

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("historia")
                .then(Commands.literal("ajuda").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "A História Esquecida — comandos de teste (somente no Criativo): "
                            + "/historia itens | /historia ruina | /historia ajuda"), false);
                    return 1;
                }))
                .then(Commands.literal("itens").executes(context -> {
                    ServerPlayer player = context.getSource().getPlayerOrException();
                    if (!player.isCreative()) {
                        context.getSource().sendFailure(Component.literal(
                                "Entre no modo Criativo para usar os comandos de teste."));
                        return 0;
                    }
                    entregar(player, new ItemStack(ModItems.GUIA_INICIAL.get()));
                    entregar(player, new ItemStack(ModItems.FRAGMENTO_INSCRICAO.get()));
                    entregar(player, new ItemStack(ModItems.DIARIO_CAMPO.get()));
                    entregar(player, new ItemStack(ModItems.CRISTAL_MEMORIA.get()));
                    entregar(player, new ItemStack(ModBlocks.PEDRA_FUNDACAO_ANTIGA.get()));
                    entregar(player, new ItemStack(ModBlocks.PEDESTAL_MEMORIA.get()));
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Itens de A História Esquecida adicionados ao inventário."), false);
                    return 1;
                }))
                .then(Commands.literal("ruina").executes(context -> {
                    ServerPlayer player = context.getSource().getPlayerOrException();
                    if (!player.isCreative()) {
                        context.getSource().sendFailure(Component.literal(
                                "Entre no modo Criativo para gerar a ruína de teste."));
                        return 0;
                    }
                    Vec3 look = player.getLookAngle();
                    BlockPos center = player.blockPosition().offset(
                            (int) Math.round(look.x * 8.0), 0,
                            (int) Math.round(look.z * 8.0));
                    boolean generated = RuinaSuperficieFeature.gerarRuinaTeste(
                            player.serverLevel(), center, player.getRandom());
                    if (!generated) {
                        context.getSource().sendFailure(Component.literal(
                                "Não foi possível gerar a ruína neste terreno. Tente em uma área plana."));
                        return 0;
                    }
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Ruína de teste gerada perto de você. O baú contém os itens iniciais."), false);
                    return 1;
                })));
    }

    private static void entregar(ServerPlayer player, ItemStack stack) {
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }
}
