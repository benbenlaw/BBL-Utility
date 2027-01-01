package com.benbenlaw.utility;

import com.benbenlaw.utility.block.UtilityBlockEntities;
import com.benbenlaw.utility.block.entity.renderer.DryingTableBlockEntityRenderer;
import com.benbenlaw.utility.block.entity.renderer.SummoningBlockEntityRenderer;
import com.benbenlaw.utility.screen.UtilityMenuTypes;
import com.benbenlaw.utility.screen.breaker.BlockBreakerScreen;
import com.benbenlaw.utility.screen.clicker.ClickerScreen;
import com.benbenlaw.utility.screen.clock.RedstoneClockScreen;
import com.benbenlaw.utility.screen.collector.FluidCollectorScreen;
import com.benbenlaw.utility.screen.collector.ItemCollectorScreen;
import com.benbenlaw.utility.screen.compactor.CompactorScreen;
import com.benbenlaw.utility.screen.drying.DryingTableScreen;
import com.benbenlaw.utility.screen.generator.FluidGeneratorScreen;
import com.benbenlaw.utility.screen.generator.ResourceGeneratorScreen;
import com.benbenlaw.utility.screen.placer.BlockPlacerScreen;
import com.benbenlaw.utility.screen.placer.FluidPlacerScreen;
import com.benbenlaw.utility.screen.repairer.ItemRepairerScreen;
import com.benbenlaw.utility.screen.summoning.SummoningBlockScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = Utility.MOD_ID, dist = Dist.CLIENT)
public class UtilityClient {

    private static final DependentDeferredRegister.MenuScreen SCREENS = DependentDeferredRegister.createMenuScreens(Utility.MOD_ID);
    private static final DependentDeferredRegister.BlockEntityRenderers RENDERERS = DependentDeferredRegister.createBlockEntityRenderers(Utility.MOD_ID);

    static {
        SCREENS.registerScreen(UtilityMenuTypes.DRYING_TABLE_MENU, DryingTableScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.BLOCK_PLACER_MENU, BlockPlacerScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.BLOCK_BREAKER_MENU, BlockBreakerScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.RESOURCE_GENERATOR_MENU, ResourceGeneratorScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.FLUID_PLACER_MENU, FluidPlacerScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.FLUID_COLLECTOR_MENU, FluidCollectorScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.ITEM_REPAIRER_MENU, ItemRepairerScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.FLUID_GENERATOR_MENU, FluidGeneratorScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.REDSTONE_CLOCK_MENU, RedstoneClockScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.ITEM_COLLECTOR_MENU, ItemCollectorScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.SUMMONING_MENU, SummoningBlockScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.COMPACTOR_MENU, CompactorScreen::new);
        SCREENS.registerScreen(UtilityMenuTypes.CLICKER_MENU, ClickerScreen::new);

        RENDERERS.registerRenderer(UtilityBlockEntities.DRYING_TABLE_BLOCK_ENTITY, DryingTableBlockEntityRenderer::new);
        RENDERERS.registerRenderer(UtilityBlockEntities.SUMMONING_BLOCK_ENTITY, SummoningBlockEntityRenderer::new);
    }

    public UtilityClient(final IEventBus eventBus) {
        SCREENS.register(eventBus);
        RENDERERS.register(eventBus);
    }
}
