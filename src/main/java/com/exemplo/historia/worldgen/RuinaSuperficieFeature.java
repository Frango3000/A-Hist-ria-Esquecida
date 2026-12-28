package com.exemplo.historia.worldgen;

import com.exemplo.historia.registry.ModBlocks;
import com.exemplo.historia.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Gera um pequeno posto arqueológico em terreno plano.
 * A geração só ocorre quando toda a área está livre de água e obstáculos.
 */
public final class RuinaSuperficieFeature extends Feature<NoneFeatureConfiguration> {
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

        // A primeira pista fica ao lado do pedestal para iniciar a investigação.
        int clueY = heights[radius + 1][radius];
        BlockPos clueFloor = new BlockPos(origin.getX() + 1, clueY - 1, origin.getZ());
        level.setBlock(clueFloor, Blocks.CHISELED_STONE_BRICKS.defaultBlockState(), 2);
        ItemEntity fragment = new ItemEntity(level.getLevel(),
                clueFloor.getX() + 0.5D, clueFloor.getY() + 1.05D, clueFloor.getZ() + 0.5D,
                new ItemStack(ModItems.FRAGMENTO_INSCRICAO.get()));
        level.addFreshEntity(fragment);
        return true;
    }

    private static void placeWall(WorldGenLevel level, BlockPos origin, int[][] heights,
            int x, int z, BlockState state) {
        int y = heights[x + 3][z + 3];
        level.setBlock(new BlockPos(origin.getX() + x, y, origin.getZ() + z), state, 2);
    }
}
