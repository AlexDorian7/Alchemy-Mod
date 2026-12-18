package studios.versel.alchemy.recipe.alchemy;

import dev.architectury.fluid.FluidStack;
import dev.architectury.platform.Platform;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.element.Elements;
import studios.versel.alchemy.fluid.FluidTank;
import studios.versel.alchemy.fluid.ModFluids;
import studios.versel.alchemy.fluid.MoltenFluidEntries;

public record AlchemyRecipe(Supplier<FluidStack> input, Supplier<FluidStack> input1, Supplier<ItemStack> output, int processTime, long fuelPerTick) {
   private static final ArrayList<AlchemyRecipe> registry = new ArrayList<>();
   public static final AlchemyRecipe TEST_RECIPE = register(
      new AlchemyRecipe(
         () -> FluidStack.create(MoltenFluidEntries.ENTRIES.get("gold").getSource(), milibucketAmount(100L)),
         () -> FluidStack.create(Elements.MITHRIL.moltenFluid().getSource(), milibucketAmount(100L)),
         () -> new ItemStack(Items.DIAMOND),
         200,
         1L
      )
   );

   private static AlchemyRecipe register(AlchemyRecipe foundryRecipe) {
      registry.add(foundryRecipe);
      return foundryRecipe;
   }

   @Nullable
   private static AlchemyRecipe register(AlchemyRecipe alchemyRecipe, String requireMod) {
      if (Platform.isModLoaded(requireMod)) {
         registry.add(alchemyRecipe);
         return alchemyRecipe;
      } else {
         return null;
      }
   }

   public static List<AlchemyRecipe> getRecipes() {
      return registry;
   }

   public boolean match(FluidStack input, FluidStack input1) {
      return input.getFluid().isSame(this.input.get().getFluid())
         && input1.getFluid().isSame(this.input1.get().getFluid())
         && input.getAmount() >= this.input.get().getAmount()
         && input1.getAmount() >= this.input1.get().getAmount();
   }

   public AlchemyRecipe.ProcessResult process(
      FluidTank fuelTank, FluidTank rightTank, FluidTank leftTank, WorldlyContainer output, long startTick, long currentTick
   ) {
      ItemStack resultStack = this.output.get();
      ItemStack existingStack = output.getItem(0);
      if (!existingStack.isEmpty()) {
         if (!ItemStack.isSameItemSameComponents(existingStack, resultStack)) {
            return AlchemyRecipe.ProcessResult.FAIL;
         }

         if (existingStack.getCount() + resultStack.getCount() > existingStack.getMaxStackSize()) {
            return AlchemyRecipe.ProcessResult.FAIL;
         }
      }

      if (!this.match(rightTank.getFluid(), leftTank.getFluid())) {
         return AlchemyRecipe.ProcessResult.FAIL;
      } else if (!fuelTank.isEmpty()
         && fuelTank.getAmount() >= this.fuelPerTick
         && fuelTank.getFluid().getFluid().isSame((Fluid)ModFluids.LIQUID_STARLIGHT_STILL.get())) {
         boolean finished = currentTick - startTick + 1L >= this.processTime;
         fuelTank.drain(this.fuelPerTick, false);
         if (finished) {
            rightTank.drain(this.input.get().getAmount(), false);
            leftTank.drain(this.input1.get().getAmount(), false);
            if (existingStack.isEmpty()) {
               output.setItem(0, resultStack.copy());
            } else {
               ItemStack combinedStack = existingStack.copy();
               combinedStack.grow(resultStack.getCount());
               output.setItem(0, combinedStack);
            }

            return AlchemyRecipe.ProcessResult.SUCCESS;
         } else {
            return AlchemyRecipe.ProcessResult.CONTINUE;
         }
      } else {
         return AlchemyRecipe.ProcessResult.FAIL;
      }
   }

   public static long milibucketAmount(long milibuckets) {
      return FluidStack.bucketAmount() / 1000L * milibuckets;
   }

   public static enum ProcessResult {
      FAIL,
      SUCCESS,
      CONTINUE;
   }
}
