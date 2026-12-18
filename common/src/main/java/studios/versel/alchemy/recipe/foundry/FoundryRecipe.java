package studios.versel.alchemy.recipe.foundry;

import dev.architectury.fluid.FluidStack;
import dev.architectury.platform.Platform;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.element.Element;
import studios.versel.alchemy.fluid.FluidTank;

public record FoundryRecipe(Supplier<ItemStack> input, Supplier<FluidStack> output, int processTime, long fuelPerTick) {
   private static final ArrayList<FoundryRecipe> registry = new ArrayList<>();

   private static FoundryRecipe register(FoundryRecipe foundryRecipe) {
      registry.add(foundryRecipe);
      return foundryRecipe;
   }

   @Nullable
   private static FoundryRecipe register(FoundryRecipe foundryRecipe, String requireMod) {
      if (Platform.isModLoaded(requireMod)) {
         registry.add(foundryRecipe);
         return foundryRecipe;
      } else {
         return null;
      }
   }

   public static List<FoundryRecipe> getRecipes() {
      return registry;
   }

   public boolean match(ItemStack match) {
      return match.is(this.input.get().getItem()) && match.getCount() >= this.input.get().getCount();
   }

   public void use(ItemStack stack) {
      stack.consume(this.input.get().getCount(), null);
   }

   public FoundryRecipe.ProcessResult process(FluidTank fuelTank, ItemStack inputStack, FluidTank outputTank, long startTick, long currentTick) {
      long fill = outputTank.fill(this.output.get(), true);
      if (fill != this.output.get().getAmount()) {
         return FoundryRecipe.ProcessResult.FAIL;
      } else if (!this.match(inputStack)) {
         return FoundryRecipe.ProcessResult.FAIL;
      } else if (fuelTank.isEmpty()) {
         return FoundryRecipe.ProcessResult.FAIL;
      } else if (fuelTank.getAmount() < this.fuelPerTick) {
         return FoundryRecipe.ProcessResult.FAIL;
      } else if (!fuelTank.getFluid().getFluid().is(FluidTags.LAVA)) {
         return FoundryRecipe.ProcessResult.FAIL;
      } else {
         boolean finished = currentTick - startTick + 1L >= this.processTime;
         fuelTank.drain(this.fuelPerTick, false);
         if (finished) {
            inputStack.consume(this.input.get().getCount(), null);
            outputTank.fill(this.output.get().copy(), false);
            return FoundryRecipe.ProcessResult.SUCCESS;
         } else {
            return FoundryRecipe.ProcessResult.CONTINUE;
         }
      }
   }

   public static long milibucketAmount(long milibuckets) {
      return FluidStack.bucketAmount() / 1000L * milibuckets;
   }

   static {
      for (Element element : Element.getRegistry()) {
         register(
            new FoundryRecipe(
               () -> element.materialBlockItem().get().getDefaultInstance(),
               () -> FluidStack.create(element.moltenFluid().getSource(), FluidStack.bucketAmount()),
               200,
               milibucketAmount(5L)
            )
         );
      }
   }

   public static enum ProcessResult {
      FAIL,
      SUCCESS,
      CONTINUE;
   }
}
