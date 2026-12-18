package studios.versel.alchemy.fluid;

import dev.architectury.core.fluid.SimpleArchitecturyFluidAttributes;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.item.ModItems;

public class LiquidStarlightFluidAttributes extends SimpleArchitecturyFluidAttributes {
   protected LiquidStarlightFluidAttributes(Supplier<? extends Fluid> flowingFluid, Supplier<? extends Fluid> sourceFluid) {
      super(flowingFluid, sourceFluid);
      this.blockSupplier(() -> ModBlocks.LIQUID_STARLIGHT_FLUID_BLOCK)
         .bucketItemSupplier(() -> ModItems.asItem(ModItems.LIQUID_STARLIGHT_BUCKET))
         .color(0xFF7F00FF)
         .convertToSource(false)
         .flowingTexture(ResourceLocation.fromNamespaceAndPath("alchemy", "block/liquid_starlight_still"))
         .sourceTexture(ResourceLocation.fromNamespaceAndPath("alchemy", "block/liquid_starlight_still"));
   }
}
