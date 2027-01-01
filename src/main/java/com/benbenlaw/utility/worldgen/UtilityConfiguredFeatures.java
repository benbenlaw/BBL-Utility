package com.benbenlaw.utility.worldgen;

import com.benbenlaw.utility.Utility;
import com.benbenlaw.utility.block.UtilityBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class UtilityConfiguredFeatures {

    public static final ResourceKey<Feature> OVERWORLD_ENDER_ORE_KEY = createKey("overworld_ender_ore");

    public static void bootstrap(BootstrapContext<Feature> context) {

        RuleTest stoneOreReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateOreReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        context.register(OVERWORLD_ENDER_ORE_KEY, new OreFeature(
                List.of(
                        BlockReplacement.replace(stoneOreReplaceables, UtilityBlocks.ENDER_ORE.get().defaultBlockState()),
                        BlockReplacement.replace(deepslateOreReplaceables, UtilityBlocks.DEEPSLATE_ENDER_ORE.get().defaultBlockState())),
                4));
    }

    private static ResourceKey<Feature> createKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Utility.identifier(name));
    }
}
