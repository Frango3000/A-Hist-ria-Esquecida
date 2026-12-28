package com.exemplo.historia;

import com.exemplo.historia.command.HistoriaCommands;
import com.exemplo.historia.registry.ModBlocks;
import com.exemplo.historia.registry.ModItems;
import com.exemplo.historia.registry.ModCreativeTabs;
import com.exemplo.historia.registry.ModFeatures;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(HistoriaMod.MOD_ID)
public final class HistoriaMod {
    public static final String MOD_ID = "historia";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public HistoriaMod() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Registre primeiro os blocos e itens; a aba usa esses registros como conteúdo e ícone.
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);

        // Registro explícito no Forge bus: não depende da descoberta automática
        // de classes anotadas para disponibilizar os comandos no mundo.
        MinecraftForge.EVENT_BUS.addListener(HistoriaCommands::register);

        LOGGER.info("Minecraft: A História Esquecida foi carregado.");
    }
}
