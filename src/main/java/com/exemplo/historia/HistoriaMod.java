package com.exemplo.historia;

import com.exemplo.historia.registry.ModBlocks;
import com.exemplo.historia.registry.ModItems;
import com.exemplo.historia.registry.ModCreativeTabs;
import com.exemplo.historia.registry.ModFeatures;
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
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        modEventBus.addListener(ModCreativeTabs::addVanillaEntries);
        LOGGER.info("Minecraft: A História Esquecida foi carregado.");
    }
}
