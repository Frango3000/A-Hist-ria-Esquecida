package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HistoriaMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> HISTORIA_TAB =
            TABS.register("historia", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.historia"))
                    .icon(() -> new ItemStack(ModItems.GUIA_INICIAL.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.GUIA_INICIAL.get());
                        output.accept(ModItems.FRAGMENTO_INSCRICAO.get());
                        output.accept(ModItems.DIARIO_CAMPO.get());
                        output.accept(ModItems.CRISTAL_MEMORIA.get());
                        output.accept(ModItems.PEDRA_FUNDACAO_ANTIGA.get());
                        output.accept(ModItems.PEDESTAL_MEMORIA.get());
                    }).build());

    public static void addVanillaEntries(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.GUIA_INICIAL.get());
            event.accept(ModItems.FRAGMENTO_INSCRICAO.get());
            event.accept(ModItems.DIARIO_CAMPO.get());
            event.accept(ModItems.CRISTAL_MEMORIA.get());
        } else if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) {
            event.accept(ModItems.PEDRA_FUNDACAO_ANTIGA.get());
            event.accept(ModItems.PEDESTAL_MEMORIA.get());
        }
    }
    private ModCreativeTabs() {}
}
