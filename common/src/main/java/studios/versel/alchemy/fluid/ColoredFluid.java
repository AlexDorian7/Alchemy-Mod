package studios.versel.alchemy.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;

@FunctionalInterface
public interface ColoredFluid {
    int getColor(FluidState state, BlockAndTintGetter level, BlockPos pos);
}
