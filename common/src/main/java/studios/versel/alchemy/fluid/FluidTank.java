package studios.versel.alchemy.fluid;

import dev.architectury.fluid.FluidStack;
import java.util.Optional;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;

public class FluidTank {
   private final long capacity;
   private final Optional<Runnable> changed;
   private FluidStack fluid = FluidStack.empty();

   public FluidTank(long capacity, Optional<Runnable> changed) {
      this.changed = changed;
      if (capacity <= 0L) {
         throw new IllegalArgumentException("Capacity must be positive");
      } else {
         this.capacity = capacity;
      }
   }

   public long getCapacity() {
      return this.capacity;
   }

   public FluidStack getFluid() {
      return this.fluid.copy();
   }

   public long getAmount() {
      return this.fluid.getAmount();
   }

   public boolean isEmpty() {
      return this.fluid.isEmpty();
   }

   public long fill(FluidStack resource, boolean simulate) {
      if (resource.isEmpty()) {
         return 0L;
      } else if (!this.fluid.isEmpty() && !this.fluid.isFluidEqual(resource)) {
         return 0L;
      } else {
         long accepted = Math.min(resource.getAmount(), this.capacity - this.fluid.getAmount());
         if (accepted <= 0L) {
            return 0L;
         } else {
            if (!simulate) {
               if (this.fluid.isEmpty()) {
                  this.fluid = resource.copyWithAmount(accepted);
               } else {
                  this.fluid.grow(accepted);
               }

               this.onChanged();
            }

            return accepted;
         }
      }
   }

   public FluidStack drain(long amount, boolean simulate) {
      if (amount > 0L && !this.fluid.isEmpty()) {
         long drained = Math.min(amount, this.fluid.getAmount());
         FluidStack result = this.fluid.copyWithAmount(drained);
         if (!simulate) {
            this.fluid.shrink(drained);
            if (this.fluid.isEmpty()) {
               this.fluid = FluidStack.empty();
            }

            this.onChanged();
         }

         return result;
      } else {
         return FluidStack.empty();
      }
   }

   public void setFluid(FluidStack fluid) {
      if (fluid.isEmpty()) {
         this.fluid = FluidStack.empty();
         this.onChanged();
      } else if (fluid.getAmount() > this.capacity) {
         throw new IllegalArgumentException("Fluid exceeds tank capacity");
      } else {
         this.fluid = fluid.copy();
         this.onChanged();
      }
   }

   public void writeNbt(Provider provider, CompoundTag tag) {
      if (!this.fluid.isEmpty()) {
         tag.put("Fluid", this.fluid.write(provider, new CompoundTag()));
      }
   }

   public void readNbt(Provider provider, CompoundTag tag) {
      if (!tag.contains("Fluid", 10)) {
         this.fluid = FluidStack.empty();
      } else {
         this.fluid = (FluidStack)FluidStack.read(provider, tag.getCompound("Fluid")).orElseThrow();
         if (this.fluid.getAmount() > this.capacity) {
            this.fluid = this.fluid.copyWithAmount(this.capacity);
         }
      }
   }

   private void onChanged() {
      this.changed.ifPresent(Runnable::run);
   }
}
