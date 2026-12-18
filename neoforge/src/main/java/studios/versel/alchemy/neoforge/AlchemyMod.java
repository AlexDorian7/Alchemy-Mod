package studios.versel.alchemy.neoforge;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import studios.versel.alchemy.CommonAlchemy;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.entity.ModBlockEntities;
import studios.versel.alchemy.client.ClientAlchemy;
import studios.versel.alchemy.client.renderer.neoforge.NeoForgeAlchemyTableEntityRenderer;
import studios.versel.alchemy.client.renderer.neoforge.NeoForgeFoundryBlockEntityRenderer;
import studios.versel.alchemy.fluid.ModFluids;

@Mod(Constants.MOD_ID)
public final class AlchemyMod {
    public AlchemyMod(IEventBus modEventBus) {
        // Run our common setup.
        CommonAlchemy.init();

        modEventBus.addListener(NeoForgeCapabilities::register);
        modEventBus.addListener(this::onClientSetup);

    }

    public void onClientSetup(FMLClientSetupEvent event) {
        ClientAlchemy.register();
        BlockEntityRenderers.register(ModBlockEntities.FOUNDRY.get(), NeoForgeFoundryBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.ALCHEMY_TABLE.get(), NeoForgeAlchemyTableEntityRenderer::new);

        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ALCHEMY_GLASS.get(), RenderType.CUTOUT);
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIQUID_STARLIGHT_FLUID_BLOCK.get(), RenderType.TRANSLUCENT);

        ItemBlockRenderTypes.setRenderLayer(ModFluids.LIQUID_STARLIGHT_STILL.get(), RenderType.TRANSLUCENT);
        ItemBlockRenderTypes.setRenderLayer(ModFluids.LIQUID_STARLIGHT_FLOWING.get(), RenderType.TRANSLUCENT);

    }
}
