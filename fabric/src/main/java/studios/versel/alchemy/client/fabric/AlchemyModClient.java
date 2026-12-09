package studios.versel.alchemy.client.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.RenderType;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.client.ClientAlchemy;
import studios.versel.alchemy.client.screen.AlchemyScreen;
import studios.versel.alchemy.fluid.ModFluids;
import studios.versel.alchemy.menu.ModMenus;

public final class AlchemyModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientAlchemy.register();

        MenuScreens.register(
                ModMenus.ALCHEMY_MENU.get(),
                AlchemyScreen::new
        );

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ALCHEMY_GLASS.get(), RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LIQUID_STARLIGHT_FLUID_BLOCK.get(), RenderType.translucent());

        BlockRenderLayerMap.INSTANCE.putFluids(RenderType.translucent(), ModFluids.LIQUID_STARLIGHT_STILL.get(), ModFluids.LIQUID_STARLIGHT_FLOWING.get());

    }
}
