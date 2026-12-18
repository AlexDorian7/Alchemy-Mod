package studios.versel.alchemy.fluid;

import dev.architectury.core.fluid.SimpleArchitecturyFluidAttributes;
import dev.architectury.fluid.FluidStack;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;

public class MoltenFluidAttributes extends SimpleArchitecturyFluidAttributes {
   private static final ImprovedNoise NOISE = new ImprovedNoise(RandomSource.create(1337L));
   private final int color;

   protected MoltenFluidAttributes(Supplier<? extends Fluid> flowingFluid, Supplier<? extends Fluid> sourceFluid, int color) {
      super(flowingFluid, sourceFluid);
      this.color = color;
      this.sourceTexture(ResourceLocation.fromNamespaceAndPath("alchemy", "block/molten_still"));
      this.flowingTexture(ResourceLocation.fromNamespaceAndPath("alchemy", "block/molten_flow"));
      this.color(color);
      this.density(3000);
      this.viscosity(6000);
      this.temperature(1500);
      this.tickDelay(30);
      this.slopeFindDistance(2);
      this.dropOff(2);
      this.convertToSource(false);
   }

   public int getColor(@Nullable FluidStack stack, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos) {
      if (pos != null && level != null && stack != null) {
         double n = remap(NOISE.noise(pos.getX(), pos.getY(), pos.getZ()));
         double rf = getFactor(ARGB32.red(this.color));
         double gf = getFactor(ARGB32.green(this.color));
         double bf = getFactor(ARGB32.blue(this.color));
         return ARGB32.color(255, makeInt(n * rf), makeInt(n * gf), makeInt(n * bf));
      } else {
         return this.color;
      }
   }

   private static double getFactor(int i) {
      return i / 256.0;
   }

   private static int makeInt(double d) {
      return Mth.floor(d * 256.0);
   }

   private static double remap(double n) {
      n++;
      n /= 2.0;
      n /= 2.0;
      return n + 0.5;
   }

   public int getTickDelay(@Nullable LevelReader level) {
      return level != null && level.dimensionType().ultraWarm() ? 10 : 30;
   }

   public int getSlopeFindDistance(@Nullable LevelReader level) {
      return level != null && level.dimensionType().ultraWarm() ? 4 : 2;
   }

   public int getDropOff(@Nullable LevelReader level) {
      return level != null && level.dimensionType().ultraWarm() ? 1 : 2;
   }
}
