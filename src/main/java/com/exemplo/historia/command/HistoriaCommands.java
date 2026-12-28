package com.exemplo.historia.command;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.registry.ModBlocks;
import com.exemplo.historia.registry.ModItems;
import com.mojang.brigadier.Command;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HistoriaMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class HistoriaCommands {
    private static final int RUIN_SEARCH_RADIUS = 128;

    private HistoriaCommands() {}

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("historia")
                .then(Commands.literal("itens")
                        .requires(source -> source.hasPermission(2))
                        .executes(context -> giveAllItems(context.getSource().getPlayerOrException())))
                .then(Commands.literal("ruina")
                        .executes(context -> findNearestRuin(context.getSource().getPlayerOrException())))
                .then(Commands.literal("ajuda")
                        .executes(context -> {
                            context.getSource().sendSuccess(() -> Component.literal(
                                    "Comandos: /historia ruina (ir à ruína gerada) | "
                                    + "/historia itens (receber todos os itens; requer OP) | "
                                    + "/give @s historia:guia_inicial"), false);
                            return Command.SINGLE_SUCCESS;
                        })));
    }

    private static int giveAllItems(ServerPlayer player) {
        Item[] items = {
                ModItems.GUIA_INICIAL.get(),
                ModItems.FRAGMENTO_INSCRICAO.get(),
                ModItems.DIARIO_CAMPO.get(),
                ModItems.CRISTAL_MEMORIA.get(),
                ModItems.PEDRA_FUNDACAO_ANTIGA.get(),
                ModItems.PEDESTAL_MEMORIA.get()
        };
        int delivered = 0;
        for (Item item : items) {
            ItemStack stack = new ItemStack(item);
            if (player.getInventory().add(stack)) {
                delivered++;
            } else {
                player.drop(stack, false);
                delivered++;
            }
        }
        player.sendSystemMessage(Component.literal(
                "§aVocê recebeu os " + delivered + " itens/blocos de A História Esquecida."));
        return delivered;
    }

    private static int findNearestRuin(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        BlockPos origin = player.blockPosition();
        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (int dx = -RUIN_SEARCH_RADIUS; dx <= RUIN_SEARCH_RADIUS; dx += 2) {
            for (int dz = -RUIN_SEARCH_RADIUS; dz <= RUIN_SEARCH_RADIUS; dz += 2) {
                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;
                BlockPos surface = new BlockPos(x, level.getMinBuildHeight(), z);
                if (!level.hasChunkAt(surface)) {
                    continue;
                }
                int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
                for (int dy = -2; dy <= 2; dy++) {
                    BlockPos candidate = new BlockPos(x, surfaceY + dy, z);
                    if (level.getBlockState(candidate).is(ModBlocks.PEDESTAL_MEMORIA.get())) {
                        double distance = origin.distSqr(candidate);
                        if (distance < nearestDistance) {
                            nearestDistance = distance;
                            nearest = candidate.immutable();
                        }
                    }
                }
            }
        }

        if (nearest == null) {
            player.sendSystemMessage(Component.literal(
                    "§eNenhuma ruína já gerada foi encontrada em até "
                    + RUIN_SEARCH_RADIUS + " blocos. Explore novas áreas para gerar chunks e tente novamente."));
            return 0;
        }

        player.teleportTo(level, nearest.getX() + 0.5D, nearest.getY() + 1.0D,
                nearest.getZ() + 2.5D, player.getYRot(), player.getXRot());
        BlockPos destination = nearest;
        player.sendSystemMessage(Component.literal("§aRuína encontrada! Coordenadas: "
                + destination.getX() + ", " + destination.getY() + ", " + destination.getZ()));
        return Command.SINGLE_SUCCESS;
    }
}
