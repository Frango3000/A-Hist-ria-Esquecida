package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(ForgeRegistries.CREATIVE_MODE_TABS, HistoriaMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> HISTORIA_TAB =
            TABS.register("historia", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.historia"))
                    .icon(() -> new ItemStack(ModItems.FRAGMENTO_INSCRICAO.get()))
                    .displayItems((parameters, output) -> output.accept(ModItems.FRAGMENTO_INSCRICAO.get()))
                    .build());

    private ModCreativeTabs() {}
}
