package com.benbenlaw.utility.data;

import com.benbenlaw.utility.Utility;
import com.benbenlaw.utility.block.UtilityBlocks;
import com.benbenlaw.utility.util.UtilityTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class UtilityBlockTags extends BlockTagsProvider {

    UtilityBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        //Ore
        tag(UtilityTags.Blocks.ENDER_PEARL_ORES)
                .add(UtilityBlocks.ENDER_ORE.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.DEEPSLATE_ENDER_ORE.get().builtInRegistryHolder().key())
        ;

        tag(Tags.BlockItems.ORES.block())
                .add(UtilityBlocks.ENDER_ORE.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.DEEPSLATE_ENDER_ORE.get().builtInRegistryHolder().key())
        ;

        //Doorbell Blocks
        tag(UtilityTags.Blocks.DOORBELL_BLOCKS)
                .addTag(BlockTags.WOODEN_BUTTONS)
        ;

        //Hot Blocks
        tag(UtilityTags.Blocks.HOT_BLOCKS)
                .add(Blocks.MAGMA_BLOCK.builtInRegistryHolder().key())
                .add(Blocks.LAVA.builtInRegistryHolder().key())
                .addOptionalTag(TagKey.create(Registries.BLOCK, Identifier.parse("c:storage_blocks/uranium")))
        ;

        //Cold Blocks
        tag(UtilityTags.Blocks.COLD_BLOCKS)
                .add(Blocks.ICE.builtInRegistryHolder().key())
                .add(Blocks.PACKED_ICE.builtInRegistryHolder().key())
                .add(Blocks.BLUE_ICE.builtInRegistryHolder().key())
                .add(Blocks.SNOW.builtInRegistryHolder().key())
                .add(Blocks.SNOW_BLOCK.builtInRegistryHolder().key())
                .add(Blocks.POWDER_SNOW.builtInRegistryHolder().key())
        ;

        //Sapling Grower
        tag(UtilityTags.Blocks.VALID_FOR_SAPLING_GROWER)
                .addTag(BlockTags.SAPLINGS)
                .add(Blocks.RED_MUSHROOM.builtInRegistryHolder().key())
                .add(Blocks.BROWN_MUSHROOM.builtInRegistryHolder().key())
        ;

        //Pickaxe
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(UtilityBlocks.ENDER_ORE.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.ENDER_ORE.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.CLICKER.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.DEEPSLATE_ENDER_ORE.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.BLOCK_BREAKER.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.BLOCK_PLACER.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.RESOURCE_GENERATOR.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.FLUID_COLLECTOR.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.FLUID_PLACER.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.FLUID_GENERATOR.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.ITEM_COLLECTOR.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.ITEM_REPAIRER.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.REDSTONE_CLOCK.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.SUMMONING_BLOCK.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.COMPACTOR.get().builtInRegistryHolder().key())
                .add(UtilityBlocks.DRYING_TABLE.get().builtInRegistryHolder().key())
        ;



    }

    @Override
    public String getName() {
        return Utility.MOD_ID + " Block Tags";
    }
}
