package com.benbenlaw.utility.data;

import com.benbenlaw.utility.Utility;
import com.benbenlaw.utility.block.UtilityBlocks;
import com.benbenlaw.utility.item.UtilityItems;
import com.benbenlaw.utility.util.UtilityTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class UtilityItemTags extends ItemTagsProvider {

    public UtilityItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {

        //Ore
        tag(UtilityTags.Items.ENDER_PEARL_ORES)
                .add(UtilityBlocks.ENDER_ORE.get().asItem().builtInRegistryHolder().key())
                .add(UtilityBlocks.DEEPSLATE_ENDER_ORE.get().asItem().builtInRegistryHolder().key())
        ;

        tag(Tags.BlockItems.ORES.item())
                .add(UtilityBlocks.ENDER_ORE.get().asItem().builtInRegistryHolder().key())
                .add(UtilityBlocks.DEEPSLATE_ENDER_ORE.get().asItem().builtInRegistryHolder().key())
        ;

        //Doorbell Blocks
        tag(UtilityTags.Items.DOORBELL_BLOCKS)
                .addTag(ItemTags.WOODEN_BUTTONS)
        ;

        //Clicker Blacklist
        tag(UtilityTags.Items.CLICKER_BLACKLIST);

        //Enchantments
        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(UtilityItems.CROOK.get().builtInRegistryHolder().key())
                .add(UtilityItems.SAPLING_GROWER.get().builtInRegistryHolder().key())
                .add(UtilityItems.ANIMAL_NET.get().builtInRegistryHolder().key())
                .add(UtilityItems.WOODEN_SHEARS.get().builtInRegistryHolder().key())
        ;

        tag(Tags.Items.ENCHANTABLES)
                .add(UtilityItems.CROOK.get().builtInRegistryHolder().key())
                .add(UtilityItems.SAPLING_GROWER.get().builtInRegistryHolder().key())
                .add(UtilityItems.ANIMAL_NET.get().builtInRegistryHolder().key())
                .add(UtilityItems.WOODEN_SHEARS.get().builtInRegistryHolder().key())
        ;

        //Hot Blocks
        tag(UtilityTags.Items.HOT_BLOCKS)
                .add(Items.MAGMA_BLOCK.builtInRegistryHolder().key())
                ;

        //Cold Blocks
        tag(UtilityTags.Items.COLD_BLOCKS)
                .add(Items.ICE.builtInRegistryHolder().key())
                .add(Items.PACKED_ICE.builtInRegistryHolder().key())
                .add(Items.BLUE_ICE.builtInRegistryHolder().key())
                .add(Items.SNOW.builtInRegistryHolder().key())
        ;

        //Sapling Grower
        tag(UtilityTags.Items.VALID_FOR_SAPLING_GROWER)
                .addTag(ItemTags.SAPLINGS)
                .add(Items.RED_MUSHROOM.builtInRegistryHolder().key())
                .add(Items.BROWN_MUSHROOM.builtInRegistryHolder().key())
        ;

        tag(Tags.Items.TOOLS_SHEAR).add(UtilityItems.WOODEN_SHEARS.get().builtInRegistryHolder().key());
        tag(Tags.Items.STRINGS).add(UtilityItems.LEAFY_STRING.get().builtInRegistryHolder().key());

    }

    @Override
    public @NotNull String getName() {
        return Utility.MOD_ID + " Item Tags";
    }
}
