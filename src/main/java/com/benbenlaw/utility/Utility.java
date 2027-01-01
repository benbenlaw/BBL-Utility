package com.benbenlaw.utility;

import com.benbenlaw.utility.block.UtilityBlockEntities;
import com.benbenlaw.utility.block.UtilityBlocks;
import com.benbenlaw.utility.config.UtilityStartUpConfig;
import com.benbenlaw.utility.item.UtilityCreativeTab;
import com.benbenlaw.utility.item.UtilityDataComponents;
import com.benbenlaw.utility.item.UtilityItems;
import com.benbenlaw.utility.network.UtilityNetworking;
import com.benbenlaw.utility.recipe.UtilityRecipeTypes;
import com.benbenlaw.utility.screen.UtilityMenuTypes;
import com.benbenlaw.utility.sound.UtilitySounds;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Utility.MOD_ID)
public class Utility {
    public static final String MOD_ID = "utility";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Utility(final IEventBus eventBus, final ModContainer modContainer) {

        modContainer.registerConfig(ModConfig.Type.STARTUP, UtilityStartUpConfig.SPEC, "bbl/utility/startup.toml");

        UtilityBlocks.BLOCKS.register(eventBus);
        UtilityBlockEntities.BLOCK_ENTITIES.register(eventBus);
        UtilityItems.ITEMS.register(eventBus);
        UtilityDataComponents.COMPONENTS.register(eventBus);
        UtilityCreativeTab.CREATIVE_MODE_TABS.register(eventBus);
        UtilityMenuTypes.MENUS.register(eventBus);
        UtilityRecipeTypes.SERIALIZER.register(eventBus);
        UtilityRecipeTypes.TYPES.register(eventBus);
        UtilitySounds.SOUND_EVENTS.register(eventBus);

        eventBus.addListener(this::registerNetworking);
    }

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public void registerNetworking(RegisterPayloadHandlersEvent event) {
        UtilityNetworking.registerNetworking(event);
    }

}
