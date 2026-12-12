package studios.versel.alchemy.recipe.alchemy;

import dev.architectury.fluid.FluidStack;
import dev.architectury.platform.Platform;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.fluid.FluidTank;
import studios.versel.alchemy.fluid.ModFluids;
import studios.versel.alchemy.fluid.MoltenFluidEntries;
import studios.versel.alchemy.item.ModItems;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public record AlchemyRecipe(Supplier<FluidStack> input, Supplier<FluidStack> input1, Supplier<ItemStack> output, int processTime, long fuelPerTick) {

    private static final ArrayList<AlchemyRecipe> registry = new ArrayList<>();



    private static AlchemyRecipe register(AlchemyRecipe foundryRecipe) {
        registry.add(foundryRecipe);
        return foundryRecipe;
    }

    private static @Nullable AlchemyRecipe register(AlchemyRecipe alchemyRecipe, String requireMod) {
        if (Platform.isModLoaded(requireMod)) {
            registry.add(alchemyRecipe);
            return alchemyRecipe;
        }
        return null;
    }

    public static List<AlchemyRecipe> getRecipes() {
        return registry;
    }

    public boolean match(FluidStack input, FluidStack input1) {
        return input.getFluid().isSame(this.input.get().getFluid()) && input1.getFluid().isSame(this.input1.get().getFluid()) && // Check if input fluid is the correct type
                input.getAmount() >= this.input.get().getAmount() && input1.getAmount() >= this.input1.get().getAmount(); // Check if amounts are there
    }

    /**
     * This needs to be called once per tick
     * @param fuelTank The tank that contains fuel
     * @param rightTank The input tank to work on
     * @param leftTank The input tank to work on
     * @param output The output container
     * @param startTick The tick this process was started
     * @param currentTick The current tick
     * @return If processing this tick was successful
     */
    public ProcessResult process(FluidTank fuelTank, FluidTank rightTank, FluidTank leftTank, WorldlyContainer output, long startTick, long currentTick) {
        if (!output.canPlaceItem(0, this.output.get())) return ProcessResult.FAIL; // Not enough space in output container
        if (!match(rightTank.getFluid(), leftTank.getFluid())) return ProcessResult.FAIL; // Input is not correct for this recipe
        if (fuelTank.isEmpty()) return ProcessResult.FAIL; // No fuel
        if (fuelTank.getAmount() < fuelPerTick) return ProcessResult.FAIL; // Not enough Fuel
        if (!fuelTank.getFluid().getFluid().isSame(ModFluids.LIQUID_STARLIGHT_STILL.get())) return ProcessResult.FAIL; // Not correct fuel

        boolean finished = (currentTick - startTick + 1L) >= processTime;
        fuelTank.drain(fuelPerTick, false);
        if (finished) {
            rightTank.drain(this.input.get().getAmount(), false);
            leftTank.drain(this.input1.get().getAmount(), false);
            output.setItem(0, this.output.get().copy());
            return ProcessResult.SUCCESS;
        }
        return ProcessResult.CONTINUE;
    }

    public static long milibucketAmount(long milibuckets) {
        return FluidStack.bucketAmount()/1000 * milibuckets;
    }

    public enum ProcessResult {
        FAIL,
        SUCCESS,
        CONTINUE;
    }

}
