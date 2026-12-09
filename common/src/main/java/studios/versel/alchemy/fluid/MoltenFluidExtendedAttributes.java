package studios.versel.alchemy.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Supplier;

public class MoltenFluidExtendedAttributes extends MoltenFluidAttributes {
    private final Optional<ColoredFluid> coloredFluid;

    public MoltenFluidExtendedAttributes(Supplier<? extends Fluid> flowingFluid, Supplier<? extends Fluid> sourceFluid, int color) {
        this(flowingFluid, sourceFluid, color, null);
    }

    public MoltenFluidExtendedAttributes(Supplier<? extends Fluid> flowingFluid, Supplier<? extends Fluid> sourceFluid, int color, @Nullable ColoredFluid coloredFluid) {
        super(flowingFluid, sourceFluid, color);
        this.coloredFluid = Optional.ofNullable(coloredFluid);
    }

    @Override
    public int getColor(@Nullable FluidState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
        if (state == null || level == null || pos == null) return getColor();
        return coloredFluid.map(fluid -> fluid.getColor(state, level, pos)).orElseGet(this::getColor);


    }
}
