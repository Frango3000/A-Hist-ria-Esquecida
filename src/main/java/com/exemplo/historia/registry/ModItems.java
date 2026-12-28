package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.item.DiarioCampoItem;
import com.exemplo.historia.item.FragmentoInscricaoItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HistoriaMod.MOD_ID);

    public static final RegistryObject<Item> FRAGMENTO_INSCRICAO =
            ITEMS.register("fragmento_inscricao",
                    () -> new FragmentoInscricaoItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> DIARIO_CAMPO =
            ITEMS.register("diario_campo",
                    () -> new DiarioCampoItem(new Item.Properties().stacksTo(1)));

    private ModItems() {}
}
