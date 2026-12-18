package studios.versel.alchemy.fluid;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid.Flowing;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid.Source;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;

public final class ModFluids {
   public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create("alchemy", Registries.FLUID);
   public static final ArchitecturyFluidAttributes LIQUID_STARLIGHT_ATTRIBUTES = new LiquidStarlightFluidAttributes(
      ModFluids::getFlowingLiquidStarlight, ModFluids::getStillLiquidStarlight
   );
   public static final RegistrySupplier<Source> LIQUID_STARLIGHT_STILL = FLUIDS.register("liquid_starlight", () -> new Source(LIQUID_STARLIGHT_ATTRIBUTES));
   public static final RegistrySupplier<Flowing> LIQUID_STARLIGHT_FLOWING = FLUIDS.register(
      "flowing_liquid_starlight", () -> new Flowing(LIQUID_STARLIGHT_ATTRIBUTES)
   );

   private static Fluid getFlowingLiquidStarlight() {
      return LIQUID_STARLIGHT_FLOWING.get();
   }

   private static Fluid getStillLiquidStarlight() {
      return LIQUID_STARLIGHT_STILL.get();
   }

   public static void register() {
      FLUIDS.register();
   }

   private ModFluids() {
   }
}
