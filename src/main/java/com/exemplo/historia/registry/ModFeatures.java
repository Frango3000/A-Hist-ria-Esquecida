package com.exemplo.historia.registry;

import com.exemplo.historia.HistoriaMod;
import com.exemplo.historia.worldgen.RuinaSuperficieFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, HistoriaMod.MOD_ID);

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> RUINA_SUPERFICIE =
            FEATURES.register("ruina_superficie", RuinaSuperficieFeature::new);

    private ModFeatures() {}
}
