package studios.versel.alchemy.block.entity;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class SimpleContainerBlockEntity extends BlockEntity implements WorldlyContainer {
   protected NonNullList<ItemStack> items;
   private final int size;
   protected Optional<Runnable> onUpdate;

   public SimpleContainerBlockEntity(BlockEntityType<?> blockEntityType, int size, @Nullable Runnable onUpdate, BlockPos blockPos, BlockState blockState) {
      super(blockEntityType, blockPos, blockState);
      if (size < 0) {
         throw new IllegalArgumentException("Container size cannot be negative");
      } else {
         this.size = size;
         this.items = NonNullList.withSize(size, ItemStack.EMPTY);
         this.onUpdate = Optional.ofNullable(onUpdate);
      }
   }

   public int[] getSlotsForFace(Direction direction) {
      int[] slots = new int[this.size];
      int i = 0;

      while (i < this.size) {
         slots[i] = i++;
      }

      return slots;
   }

   public boolean canPlaceItemThroughFace(int slot, ItemStack itemStack, @Nullable Direction direction) {
      return slot >= 0 && slot < this.size && this.canPlaceItem(slot, itemStack);
   }

   public boolean canTakeItemThroughFace(int slot, ItemStack itemStack, Direction direction) {
      return slot >= 0 && slot < this.size;
   }

   public int getContainerSize() {
      return this.size;
   }

   public boolean isEmpty() {
      for (ItemStack itemStack : this.items) {
         if (!itemStack.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   @NotNull
   public ItemStack getItem(int slot) {
      return slot >= 0 && slot < this.size ? (ItemStack)this.items.get(slot) : ItemStack.EMPTY;
   }

   @NotNull
   public ItemStack removeItem(int slot, int amount) {
      if (slot >= 0 && slot < this.size && amount > 0) {
         ItemStack itemStack = ContainerHelper.removeItem(this.items, slot, amount);
         if (!itemStack.isEmpty()) {
            this.setChanged();
            this.onUpdate.ifPresent(Runnable::run);
         }

         return itemStack;
      } else {
         return ItemStack.EMPTY;
      }
   }

   @NotNull
   public ItemStack removeItemNoUpdate(int slot) {
      if (slot >= 0 && slot < this.size) {
         ItemStack itemStack = (ItemStack)this.items.get(slot);
         this.items.set(slot, ItemStack.EMPTY);
         return itemStack;
      } else {
         return ItemStack.EMPTY;
      }
   }

   public void setItem(int slot, ItemStack itemStack) {
      if (slot >= 0 && slot < this.size) {
         this.items.set(slot, itemStack);
         if (itemStack.getCount() > this.getMaxStackSize()) {
            itemStack.setCount(this.getMaxStackSize());
         }

         this.setChanged();
         this.onUpdate.ifPresent(Runnable::run);
      }
   }

   public boolean stillValid(Player player) {
      return this.level != null
         && !this.level.isClientSide
         && this.level.getBlockEntity(this.worldPosition) == this
         && player.distanceToSqr(this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.5, this.worldPosition.getZ() + 0.5) <= 64.0;
   }

   public void clearContent() {
      for (int i = 0; i < this.size; i++) {
         this.items.set(i, ItemStack.EMPTY);
      }

      this.setChanged();
      this.onUpdate.ifPresent(Runnable::run);
   }

   protected void saveAdditional(CompoundTag compoundTag, Provider provider) {
      super.saveAdditional(compoundTag, provider);
      ContainerHelper.saveAllItems(compoundTag, this.items, provider);
   }

   protected void loadAdditional(CompoundTag compoundTag, Provider provider) {
      super.loadAdditional(compoundTag, provider);
      ContainerHelper.loadAllItems(compoundTag, this.items, provider);
   }
}
