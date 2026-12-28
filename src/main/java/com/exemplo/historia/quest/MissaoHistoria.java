package com.exemplo.historia.quest;

import java.util.List;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;

/**
 * Catálogo inicial de missões e salvamento do progresso individual.
 * Novas missões podem ser adicionadas à lista MISSOES.
 */
public final class MissaoHistoria {
    private static final String ROOT_KEY = "historia_missoes";

    public record Missao(String id, String titulo, String objetivo) {}

    public static final Missao MISSAO_001 = new Missao(
            "inscricao_esquecida",
            "Uma inscrição esquecida",
            "Examine o Fragmento de Inscrição para registrar a primeira pista.");

    public static final Missao MISSAO_002 = new Missao(
            "memoria_adormecida",
            "A memória adormecida",
            "Encontre um Pedestal de Memória e ative-o com um Cristal de Memória.");

    private static final List<Missao> MISSOES = List.of(MISSAO_001, MISSAO_002);

    public static List<Missao> todas() {
        return MISSOES;
    }

    public static boolean concluir(ServerPlayer player, Missao missao) {
        CompoundTag playerData = player.getPersistentData();
        CompoundTag missoes = playerData.getCompound(ROOT_KEY);
        boolean novaConclusao = !missoes.getBoolean(missao.id());
        missoes.putBoolean(missao.id(), true);
        playerData.put(ROOT_KEY, missoes);
        return novaConclusao;
    }

    public static boolean concluida(ServerPlayer player, Missao missao) {
        return player.getPersistentData().getCompound(ROOT_KEY).getBoolean(missao.id());
    }

    private MissaoHistoria() {}
}
