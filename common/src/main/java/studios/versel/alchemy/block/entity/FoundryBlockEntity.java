package studios.versel.alchemy.block.entity;

import dev.architectury.fluid.FluidStack;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import studios.versel.alchemy.fluid.FluidTank;
import studios.versel.alchemy.recipe.foundry.FoundryRecipe;

public class FoundryBlockEntity extends BlockEntity implements WorldlyContainer {
   private static final String TANK_TAG = "tank";
   private static final String ACTIVE_STACK_TAG = "active_stack";
   private static final String PROCESS_START_TICK_TAG = "process_start_tick";
   private long processStartTick = -1L;
   private FoundryRecipe processingRecipe;
   private ItemStack activeStack = ItemStack.EMPTY;
   private final FluidTank tank = new FluidTank(FluidStack.bucketAmount() * 8L, Optional.of(this::setChangedAndSync));
   private static final int INPUT_SLOT = 0;
   private static final int[] SLOTS = new int[]{0};

   public FoundryBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType)ModBlockEntities.FOUNDRY.get(), pos, state);
   }

   public static void serverTick(Level level, BlockPos pos, BlockState state, FoundryBlockEntity blockEntity) {
      if (!level.isClientSide) {
         if (blockEntity.activeStack.isEmpty()) {
            blockEntity.resetProcessing();
         } else {
            FoundryRecipe recipe = FoundryRecipe.getRecipes().stream().filter(candidate -> candidate.match(blockEntity.activeStack)).findFirst().orElse(null);
            if (recipe == null) {
               blockEntity.resetProcessing();
            } else {
               Direction back = ((Direction)state.getValue(HorizontalDirectionalBlock.FACING)).getOpposite();
               BlockPos fuelPos = pos.relative(back, 2).below();
               if (level.getBlockEntity(fuelPos) instanceof FoundryPortEntity portEntity) {
                  FluidTank var12 = portEntity.getTank();
                  long currentTick = level.getGameTime();
                  if (blockEntity.processingRecipe != null && blockEntity.processingRecipe != recipe) {
                     blockEntity.resetProcessing();
                  }

                  if (blockEntity.processStartTick < 0L) {
                     blockEntity.processStartTick = currentTick;
                     blockEntity.setChangedAndSync();
                  }

                  blockEntity.processingRecipe = recipe;
                  FoundryRecipe.ProcessResult result = recipe.process(
                     var12, blockEntity.activeStack, blockEntity.tank, blockEntity.processStartTick, currentTick
                  );
                  switch (result) {
                     case FAIL:
                        blockEntity.resetProcessing();
                     case CONTINUE:
                     default:
                        break;
                     case SUCCESS:
                        blockEntity.resetProcessing();
                        blockEntity.setChangedAndSync();
                  }
               } else {
                  blockEntity.resetProcessing();
               }
            }
         }
      }
   }

   private void resetProcessing() {
      boolean changed = this.processStartTick != -1L || this.processingRecipe != null;
      this.processStartTick = -1L;
      this.processingRecipe = null;
      if (changed) {
         this.setChangedAndSync();
      }
   }

   public ItemInteractionResult useItem(
      ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult
   ) {
      if (!this.activeStack.isEmpty()) {
         return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
      } else if (itemStack.isEmpty()) {
         return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
      } else {
         int accepted = Math.min(itemStack.getCount(), this.getMaxStackSize());
         ItemStack inserted = itemStack.copy();
         inserted.setCount(accepted);
         this.setItem(0, inserted);
         itemStack.consume(accepted, player);
         return ItemInteractionResult.CONSUME;
      }
   }

   public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult blockHitResult) {
      if (this.activeStack.isEmpty()) {
         return InteractionResult.CONSUME;
      } else {
         ItemStack removed = this.removeItemNoUpdate(0);
         if (!player.getInventory().add(removed)) {
            player.drop(removed, false);
         }

         return InteractionResult.CONSUME;
      }
   }

   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      CompoundTag tankTag = new CompoundTag();
      this.tank.writeNbt(registries, tankTag);
      tag.put("tank", tankTag);
      tag.putLong("process_start_tick", this.processStartTick);
      if (!this.activeStack.isEmpty()) {
         tag.put("active_stack", this.activeStack.save(registries));
      }
   }

   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      if (tag.contains("tank")) {
         this.tank.readNbt(registries, tag.getCompound("tank"));
      }

      this.processStartTick = tag.contains("process_start_tick") ? tag.getLong("process_start_tick") : -1L;
      this.processingRecipe = null;
      if (tag.contains("active_stack")) {
         this.activeStack = ItemStack.parse(registries, tag.getCompound("active_stack")).orElse(ItemStack.EMPTY);
      } else {
         this.activeStack = ItemStack.EMPTY;
      }
   }

   public FluidTank getTank() {
      return this.tank;
   }

   public ItemStack getActiveStack() {
      return this.activeStack;
   }

   private void setChangedAndSync() {
      this.setChanged();
      if (this.level != null) {
         this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
      }
   }

   @NotNull
   public CompoundTag getUpdateTag(Provider registries) {
      return this.saveWithoutMetadata(registries);
   }

   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   public int getContainerSize() {
      return 1;
   }

   public boolean isEmpty() {
      return this.activeStack.isEmpty();
   }

   public ItemStack getItem(int slot) {
      return slot != 0 ? ItemStack.EMPTY : this.activeStack;
   }

   public ItemStack removeItem(int slot, int amount) {
      if (slot == 0 && !this.activeStack.isEmpty() && amount > 0) {
         ItemStack removed = this.activeStack.split(amount);
         if (this.activeStack.isEmpty()) {
            this.activeStack = ItemStack.EMPTY;
         }

         this.resetProcessing();
         this.setChangedAndSync();
         return removed;
      } else {
         return ItemStack.EMPTY;
      }
   }

   public ItemStack removeItemNoUpdate(int slot) {
      if (slot != 0) {
         return ItemStack.EMPTY;
      } else {
         ItemStack removed = this.activeStack;
         this.activeStack = ItemStack.EMPTY;
         if (!removed.isEmpty()) {
            this.resetProcessing();
            this.setChangedAndSync();
         }

         return removed;
      }
   }

   public void setItem(int slot, ItemStack stack) {
      if (slot == 0) {
         if (stack.isEmpty() || this.canPlaceItem(slot, stack)) {
            this.activeStack = stack.copy();
            if (this.activeStack.getCount() > this.getMaxStackSize()) {
               this.activeStack.setCount(this.getMaxStackSize());
            }

            if (this.activeStack.isEmpty()) {
               this.activeStack = ItemStack.EMPTY;
            }

            this.resetProcessing();
            this.setChangedAndSync();
         }
      }
   }

   public boolean canPlaceItem(int slot, ItemStack stack) {
      return slot == 0 && !stack.isEmpty() ? this.activeStack.isEmpty() || ItemStack.isSameItemSameComponents(this.activeStack, stack) : false;
   }

   public int[] getSlotsForFace(Direction direction) {
      return SLOTS;
   }

   public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction direction) {
      return this.canPlaceItem(slot, stack);
   }

   public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction direction) {
      return slot == 0 && !this.activeStack.isEmpty();
   }

   public boolean stillValid(Player player) {
      return Container.stillValidBlockEntity(this, player);
   }

   public void clearContent() {
      if (!this.activeStack.isEmpty()) {
         this.activeStack = ItemStack.EMPTY;
         this.resetProcessing();
         this.setChangedAndSync();
      }
   }
}
