package studios.versel.alchemy.block.entity;

import dev.architectury.fluid.FluidStack;
import dev.architectury.hooks.fluid.FluidBucketHooks;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import studios.versel.alchemy.fluid.FluidTank;

public class PortEntity extends BlockEntity {
   private static final String TANK_TAG = "tank";
   private final FluidTank tank;

   public PortEntity(BlockEntityType<?> blockEntityType, long tankCapacity, BlockPos blockPos, BlockState blockState) {
      super(blockEntityType, blockPos, blockState);
      this.tank = new FluidTank(tankCapacity, Optional.of(this::setChangedAndSync));
   }

   public FluidTank getTank() {
      return this.tank;
   }

   public ItemInteractionResult interactWithBucket(Player player, InteractionHand hand) {
      ItemStack held = player.getItemInHand(hand);
      if (held.getItem() instanceof BucketItem bucketItem) {
         Fluid bucketFluid = FluidBucketHooks.getFluid(bucketItem);
         if (bucketFluid == Fluids.EMPTY) {
            if (!this.tank.isEmpty() && this.tank.getAmount() >= FluidStack.bucketAmount()) {
               FluidStack drained = this.tank.drain(FluidStack.bucketAmount(), false);
               ItemStack result = drained.getFluid().getBucket().getDefaultInstance();
               if (!player.getAbilities().instabuild) {
                  held.shrink(1);
                  if (held.isEmpty()) {
                     player.setItemInHand(hand, result);
                  } else if (!player.getInventory().add(result)) {
                     player.drop(result, false);
                  }
               }

               this.setChanged();
               return ItemInteractionResult.SUCCESS;
            } else {
               return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            }
         } else {
            FluidStack resource = FluidStack.create(bucketFluid, FluidStack.bucketAmount());
            if (this.tank.fill(resource, true) < FluidStack.bucketAmount()) {
               return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            } else {
               this.tank.fill(resource, false);
               if (!player.getAbilities().instabuild) {
                  held.shrink(1);
                  ItemStack emptyBucket = Items.BUCKET.getDefaultInstance();
                  if (held.isEmpty()) {
                     player.setItemInHand(hand, emptyBucket);
                  } else if (!player.getInventory().add(emptyBucket)) {
                     player.drop(emptyBucket, false);
                  }
               }

               this.setChanged();
               return ItemInteractionResult.SUCCESS;
            }
         }
      } else {
         return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
      }
   }

   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      CompoundTag tankTag = new CompoundTag();
      this.tank.writeNbt(registries, tankTag);
      tag.put("tank", tankTag);
   }

   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      if (tag.contains("tank")) {
         this.tank.readNbt(registries, tag.getCompound("tank"));
      }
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
}
