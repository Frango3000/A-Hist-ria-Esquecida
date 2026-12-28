package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.block.PedestalMemoriaBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, HistoriaMod.MOD_ID);

    public static final RegistryObject<Block> PEDRA_FUNDACAO_ANTIGA =
            BLOCKS.register("pedra_fundacao_antiga",
                    () -> new Block(Block.Properties.copy(Blocks.CHISELED_STONE_BRICKS)));

    public static final RegistryObject<Block> PEDESTAL_MEMORIA =
            BLOCKS.register("pedestal_memoria",
                    () -> new PedestalMemoriaBlock(Block.Properties.copy(Blocks.CHISELED_DEEPSLATE)
                            .strength(3.5F, 6.0F)));

    private ModBlocks() {}
}
