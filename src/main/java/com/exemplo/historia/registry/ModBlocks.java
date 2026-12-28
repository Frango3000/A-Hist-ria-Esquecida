package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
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

    private ModBlocks() {}
}
