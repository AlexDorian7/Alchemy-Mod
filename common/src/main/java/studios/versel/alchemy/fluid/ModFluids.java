package studios.versel.alchemy.fluid;

import dev.architectury.core.fluid.ArchitecturyFlowingFluid;
import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;

import static studios.versel.alchemy.Constants.MOD_ID;

public final class ModFluids {

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(MOD_ID, Registries.FLUID);

    private static Fluid getFlowingLiquidStarlight() {
        return LIQUID_STARLIGHT_FLOWING.get();
    }

    private static Fluid getStillLiquidStarlight() {
        return LIQUID_STARLIGHT_STILL.get();
    }

    private static Fluid getFlowingMithril() {
        return MOLTEN_MITHRIL_FLOWING.get();
    }

    private static Fluid getStillMithril() {
        return MOLTEN_MITHRIL_STILL.get();
    }


    public static final ArchitecturyFluidAttributes LIQUID_STARLIGHT_ATTRIBUTES = new LiquidStarlightFluidAttributes(ModFluids::getFlowingLiquidStarlight, ModFluids::getStillLiquidStarlight);

    public static final RegistrySupplier<ArchitecturyFlowingFluid.Source> LIQUID_STARLIGHT_STILL = FLUIDS.register("liquid_starlight", () -> new ArchitecturyFlowingFluid.Source(LIQUID_STARLIGHT_ATTRIBUTES));
    public static final RegistrySupplier<ArchitecturyFlowingFluid.Flowing> LIQUID_STARLIGHT_FLOWING = FLUIDS.register("flowing_liquid_starlight", () -> new ArchitecturyFlowingFluid.Flowing(LIQUID_STARLIGHT_ATTRIBUTES));

    public static final ArchitecturyFluidAttributes MOLTEN_MITHRIL_ATTRIBUTES = new MoltenMithrilFluidAttributes(ModFluids::getFlowingMithril, ModFluids::getStillMithril);

    public static final RegistrySupplier<ArchitecturyFlowingFluid.Source> MOLTEN_MITHRIL_STILL = FLUIDS.register("molten_mithril", () -> new ArchitecturyFlowingFluid.Source(MOLTEN_MITHRIL_ATTRIBUTES));
    public static final RegistrySupplier<ArchitecturyFlowingFluid.Flowing> MOLTEN_MITHRIL_FLOWING = FLUIDS.register("flowing_molten_mithril", () -> new ArchitecturyFlowingFluid.Flowing(MOLTEN_MITHRIL_ATTRIBUTES));



    public static void register() {
        FLUIDS.register();
    }

    private ModFluids() {}
}