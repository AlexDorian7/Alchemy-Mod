package studios.versel.alchemy.fluid;

import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;

public class MoltenFluidExtendedAttributes extends MoltenFluidAttributes {
   private final Optional<ColoredFluid> coloredFluid;

   public MoltenFluidExtendedAttributes(Supplier<? extends Fluid> flowingFluid, Supplier<? extends Fluid> sourceFluid, int color) {
      this(flowingFluid, sourceFluid, color, null);
   }

   public MoltenFluidExtendedAttributes(
      Supplier<? extends Fluid> flowingFluid, Supplier<? extends Fluid> sourceFluid, int color, @Nullable ColoredFluid coloredFluid
   ) {
      super(flowingFluid, sourceFluid, color);
      this.coloredFluid = Optional.ofNullable(coloredFluid);
   }

   public int getColor(@Nullable FluidState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
      return state != null && level != null && pos != null
         ? this.coloredFluid.<Integer>map(fluid -> fluid.getColor(state, level, pos)).orElseGet(this::getColor)
         : this.getColor();
   }
}
