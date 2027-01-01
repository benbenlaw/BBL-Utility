package com.benbenlaw.utility.data;

import com.benbenlaw.utility.Utility;
import com.benbenlaw.utility.worldgen.UtilityBiomeModifiers;
import com.benbenlaw.utility.worldgen.UtilityConfiguredFeatures;
import com.benbenlaw.utility.worldgen.UtilityPlacedFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber(modid = Utility.MOD_ID)
public class UtilityDataGenerator {

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(Utility.MOD_ID, "minecraft")
                .add(Registries.FEATURE, UtilityConfiguredFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, UtilityPlacedFeatures::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, UtilityBiomeModifiers::bootstrap)
                .lootTable(new LootTableProvider.SubProviderEntry(UtilityLootTableProvider::new, LootContextParamSets.BLOCK))
                .recipe(UtilityRecipeProvider::new);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(output -> new UtilityBlockTags(output, event.registries()));
        event.addProvider(output -> new UtilityItemTags(output, event.registries()));
        event.addProvider(output -> new UtilityEntityTags(output, event.registries()));
        event.addProvider(UtilityLangProvider::new);
        event.addProvider(UtilityModelProvider::new);
    }
}
