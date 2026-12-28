package com.exemplo.historia.worldgen;

import com.exemplo.historia.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Gera uma ruína arqueológica com um baú de saque próprio.
 * Os itens de campanha são encontrados explorando a estrutura, nunca entregues
 * artificialmente durante a geração do mundo.
 */
public final class RuinaSuperficieFeature extends Feature<NoneFeatureConfiguration> {
    private static final ResourceLocation LOOT_TABLE =
            new ResourceLocation("historia", "chests/ruina_superficie");

    public RuinaSuperficieFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        final int radius = 3;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        int[][] heights = new int[radius * 2 + 1][radius * 2 + 1];

        // Valida toda a área antes de alterar o terreno.
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                int y = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG,
                        origin.getX() + x, origin.getZ() + z);
                heights[x + radius][z + radius] = y;
                minY = Math.min(minY, y);
                maxY = Math.max(maxY, y);

                BlockPos ground = new BlockPos(origin.getX() + x, y - 1, origin.getZ() + z);
                if (!level.getFluidState(ground).isEmpty()
                        || !level.getBlockState(ground).isSolidRender(level, ground)) {
                    return false;
                }
                for (int dy = 1; dy <= 4; dy++) {
                    BlockPos above = ground.above(dy);
                    if (!level.getBlockState(above).canBeReplaced()
                            || !level.getFluidState(above).isEmpty()) {
                        return false;
                    }
                }
            }
        }
        if (maxY - minY > 1) {
            return false;
        }

        BlockState[] floorPalette = {
                Blocks.STONE_BRICKS.defaultBlockState(),
                Blocks.MOSSY_STONE_BRICKS.defaultBlockState(),
                Blocks.CRACKED_STONE_BRICKS.defaultBlockState(),
                ModBlocks.PEDRA_FUNDACAO_ANTIGA.get().defaultBlockState()
        };

        // Piso irregular com algumas lacunas, como uma construção abandonada.
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                if (random.nextFloat() < 0.13F && Math.abs(x) != radius && Math.abs(z) != radius) {
                    continue;
                }
                int y = heights[x + radius][z + radius];
                BlockPos floor = new BlockPos(origin.getX() + x, y - 1, origin.getZ() + z);
                level.setBlock(floor, floorPalette[random.nextInt(floorPalette.length)], 2);
            }
        }

        // Quatro pilares de canto, alguns parcialmente desmoronados.
        for (int x : new int[]{-radius, radius}) {
            for (int z : new int[]{-radius, radius}) {
                int y = heights[x + radius][z + radius];
                int height = 1 + random.nextInt(3);
                for (int dy = 0; dy < height; dy++) {
                    BlockState pillar = dy == height - 1 && random.nextBoolean()
                            ? Blocks.CHISELED_STONE_BRICKS.defaultBlockState()
                            : Blocks.STONE_BRICKS.defaultBlockState();
                    level.setBlock(new BlockPos(origin.getX() + x, y + dy, origin.getZ() + z),
                            pillar, 2);
                }
            }
        }

        // Paredes baixas interrompidas, sugerindo a planta de um antigo posto.
        for (int i = -1; i <= 1; i++) {
            if (random.nextFloat() > 0.35F) {
                placeWall(level, origin, heights, -radius, i,
                        Blocks.MOSSY_STONE_BRICKS.defaultBlockState());
            }
            if (random.nextFloat() > 0.35F) {
                placeWall(level, origin, heights, radius, i,
                        Blocks.CRACKED_STONE_BRICKS.defaultBlockState());
            }
            if (i != 0 && random.nextBoolean()) {
                placeWall(level, origin, heights, i, -radius,
                        Blocks.STONE_BRICKS.defaultBlockState());
            }
        }

        int centerY = heights[radius][radius];
        level.setBlock(new BlockPos(origin.getX(), centerY, origin.getZ()),
                ModBlocks.PEDESTAL_MEMORIA.get().defaultBlockState(), 2);
        level.setBlock(new BlockPos(origin.getX(), centerY - 1, origin.getZ()),
                Blocks.CHISELED_STONE_BRICKS.defaultBlockState(), 2);

        // Baú de exploração: os documentos e artefatos são gerados ao abrir.
        BlockPos chestPos = new BlockPos(origin.getX(), heights[radius][radius + 2],
                origin.getZ() + 2);
        level.setBlock(chestPos, Blocks.CHEST.defaultBlockState(), 3);
        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) {
            chest.setLootTable(LOOT_TABLE, random.nextLong());
        } else {
            // Atribuição pela API vanilla também cobre implementações de chunk
            // que adiam a criação do BlockEntity durante a geração.
            net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity
                    .setLootTable(level, random, chestPos, LOOT_TABLE);
        }
        return true;
    }


    /**
     * Gera uma versão compacta da ruína para os comandos de teste no Criativo.
     * A geração natural continua usando o método place() acima.
     */
    public static boolean gerarRuinaTeste(ServerLevel level, BlockPos center, RandomSource random) {
        int baseY = level.getHeight(Heightmap.Types.WORLD_SURFACE, center.getX(), center.getZ());
        int minY = baseY;
        int maxY = baseY;
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                int y = level.getHeight(Heightmap.Types.WORLD_SURFACE,
                        center.getX() + x, center.getZ() + z);
                minY = Math.min(minY, y);
                maxY = Math.max(maxY, y);
                if (!level.getBlockState(new BlockPos(center.getX() + x, y, center.getZ() + z))
                        .canBeReplaced()) {
                    return false;
                }
            }
        }
        if (maxY - minY > 1) {
            return false;
        }

        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                if (random.nextFloat() > 0.10F) {
                    level.setBlock(new BlockPos(center.getX() + x, baseY - 1, center.getZ() + z),
                            random.nextInt(4) == 0
                                    ? Blocks.MOSSY_STONE_BRICKS.defaultBlockState()
                                    : Blocks.STONE_BRICKS.defaultBlockState(), 3);
                }
            }
        }
        for (int x : new int[]{-3, 3}) {
            for (int z : new int[]{-3, 3}) {
                int height = 2 + random.nextInt(2);
                for (int dy = 0; dy < height; dy++) {
                    level.setBlock(new BlockPos(center.getX() + x, baseY + dy, center.getZ() + z),
                            Blocks.STONE_BRICKS.defaultBlockState(), 3);
                }
            }
        }
        level.setBlock(new BlockPos(center.getX(), baseY, center.getZ()),
                ModBlocks.PEDESTAL_MEMORIA.get().defaultBlockState(), 3);
        BlockPos chestPos = new BlockPos(center.getX(), baseY, center.getZ() + 2);
        level.setBlock(chestPos, Blocks.CHEST.defaultBlockState(), 3);
        if (level.getBlockEntity(chestPos) instanceof ChestBlockEntity chest) {
            chest.setLootTable(LOOT_TABLE, random.nextLong());
        } else {
            net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity
                    .setLootTable(level, random, chestPos, LOOT_TABLE);
        }
        return true;
    }

    private static void placeWall(WorldGenLevel level, BlockPos origin, int[][] heights,
            int x, int z, BlockState state) {
        int y = heights[x + 3][z + 3];
        level.setBlock(new BlockPos(origin.getX() + x, y, origin.getZ() + z), state, 2);
    }
}
