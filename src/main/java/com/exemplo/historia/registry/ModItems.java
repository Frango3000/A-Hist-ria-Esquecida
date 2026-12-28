package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.item.DiarioCampoItem;
import com.exemplo.historia.item.FragmentoInscricaoItem;
import com.exemplo.historia.item.GuiaInicialItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HistoriaMod.MOD_ID);
    public static final RegistryObject<Item> GUIA_INICIAL =
            ITEMS.register("guia_inicial", () -> new GuiaInicialItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FRAGMENTO_INSCRICAO =
            ITEMS.register("fragmento_inscricao", () -> new FragmentoInscricaoItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> DIARIO_CAMPO =
            ITEMS.register("diario_campo", () -> new DiarioCampoItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CRISTAL_MEMORIA =
            ITEMS.register("cristal_memoria", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> PEDRA_FUNDACAO_ANTIGA =
            ITEMS.register("pedra_fundacao_antiga", () -> new BlockItem(ModBlocks.PEDRA_FUNDACAO_ANTIGA.get(), new Item.Properties()));
    public static final RegistryObject<Item> PEDESTAL_MEMORIA =
            ITEMS.register("pedestal_memoria", () -> new BlockItem(ModBlocks.PEDESTAL_MEMORIA.get(), new Item.Properties()));
    private ModItems() {}
}
