package com.exemplo.historia.journal;

import java.util.List;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;

/**
 * Catálogo central dos registros narrativos e controle do progresso individual.
 * Novas descobertas devem ser adicionadas à lista REGISTROS.
 */
public final class RegistroHistoria {
    private static final String ROOT_KEY = "historia_registros";
    private static final String LEGACY_REGISTRO_001_KEY = "historia_registro_001";

    public record Registro(String id, String titulo, String descricao) {}

    public static final Registro REGISTRO_001 = new Registro(
            "registro_001",
            "Uma Inscrição Esquecida",
            "A pedra está rachada. Entre as marcas gastas, ainda é possível distinguir a palavra: EXPEDIÇÃO.");

    public static final Registro REGISTRO_002 = new Registro(
            "registro_002",
            "A Memória Adormecida",
            "O cristal desperta no pedestal. Uma voz distante sussurra: a memória não está no cristal, mas no lugar que ele recorda.");

    private static final List<Registro> REGISTROS = List.of(REGISTRO_001, REGISTRO_002);

    public static List<Registro> todos() {
        return REGISTROS;
    }

    public static boolean desbloquear(ServerPlayer player, Registro registro) {
        CompoundTag playerData = player.getPersistentData();
        CompoundTag registros = playerData.getCompound(ROOT_KEY);
        boolean novo = !registros.getBoolean(registro.id());

        registros.putBoolean(registro.id(), true);
        playerData.put(ROOT_KEY, registros);

        // Mantém compatibilidade com mundos criados antes da centralização dos registros.
        if (REGISTRO_001.id().equals(registro.id())) {
            playerData.putBoolean(LEGACY_REGISTRO_001_KEY, true);
        }
        return novo;
    }

    public static boolean descoberto(ServerPlayer player, Registro registro) {
        CompoundTag playerData = player.getPersistentData();
        if (REGISTRO_001.id().equals(registro.id())
                && playerData.getBoolean(LEGACY_REGISTRO_001_KEY)) {
            return true;
        }
        return playerData.getCompound(ROOT_KEY).getBoolean(registro.id());
    }

    private RegistroHistoria() {}
}
