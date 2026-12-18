package studios.versel.alchemy.fluid;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid.Flowing;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid.Source;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import studios.versel.alchemy.fluid.MoltenMithrilFluidAttributes;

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
      return (Fluid)LIQUID_STARLIGHT_FLOWING.get();
   }

   private static Fluid getStillLiquidStarlight() {
      return (Fluid)LIQUID_STARLIGHT_STILL.get();
   }

   private static Fluid getFlowingMithril() {
      return (Fluid)MOLTEN_MITHRIL_FLOWING.get();
   }

   private static Fluid getStillMithril() {
      return (Fluid)MOLTEN_MITHRIL_STILL.get();
   }

   public static final ArchitecturyFluidAttributes MOLTEN_MITHRIL_ATTRIBUTES = new MoltenMithrilFluidAttributes(
      ModFluids::getFlowingMithril, ModFluids::getStillMithril
   );
   public static final RegistrySupplier<Source> MOLTEN_MITHRIL_STILL = FLUIDS.register("molten_mithril", () -> new Source(MOLTEN_MITHRIL_ATTRIBUTES));
   public static final RegistrySupplier<Flowing> MOLTEN_MITHRIL_FLOWING = FLUIDS.register(
      "flowing_molten_mithril", () -> new Flowing(MOLTEN_MITHRIL_ATTRIBUTES)
   );

   public static void register() {
      FLUIDS.register();
   }

   private ModFluids() {
   }
}
