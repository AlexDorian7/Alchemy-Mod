package studios.versel.alchemy.block.entity;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import studios.versel.alchemy.fluid.FluidTank;
import studios.versel.alchemy.menu.AlchemyMenu;
import studios.versel.alchemy.recipe.alchemy.AlchemyRecipe;

public class AlchemyTableEntity extends SimpleContainerBlockEntity {
   private static final String PROCESS_START_TICK_TAG = "process_start_tick";
   private static final String PROCESS_TIME_TAG = "process_time";
   private long processStartTick = -1L;
   private int processTime;
   private AlchemyRecipe processingRecipe;
   public BlockPos leftPortPos;
   public BlockPos rightPortPos;
   public BlockPos fuelPortPos;

   public AlchemyTableEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModBlockEntities.ALCHEMY_TABLE.get(), 1, null, pos, state);
      this.onUpdate = Optional.of(this::setChangedAndSync);
      Direction facing = (Direction)this.getBlockState().getValue(HorizontalDirectionalBlock.FACING);
      this.leftPortPos = AlchemyMenu.getLeftPortPos(this.worldPosition, facing);
      this.rightPortPos = AlchemyMenu.getRightPortPos(this.worldPosition, facing);
      this.fuelPortPos = AlchemyMenu.getFuelPortPos(this.worldPosition, facing);
   }

   public ContainerData createMenuData() {
      final BlockPos[] portPositions = new BlockPos[]{this.leftPortPos, this.rightPortPos, this.fuelPortPos};
      return new ContainerData() {
         private static final int VALUES_PER_PORT = 9;
         private static final int PORT_COUNT = 3;
         private static final int PROCESS_TIME_INDEX = 27;
         private static final int ELAPSED_TICKS_INDEX = 28;

         public int get(int index) {
            if (index < 27) {
               int portIndex = index / 9;
               int property = index % 9;
               if (AlchemyTableEntity.this.level != null
                  && AlchemyTableEntity.this.level.getBlockEntity(portPositions[portIndex]) instanceof AlchemyPortEntity port) {
                  FluidTank var6 = port.getTank();

                  return switch (property) {
                     case 0 -> BuiltInRegistries.FLUID.getId(var6.getFluid().getFluid());
                     case 1, 2, 3, 4 -> this.getLongPart(var6.getAmount(), property - 1);
                     case 5, 6, 7, 8 -> this.getLongPart(var6.getCapacity(), property - 5);
                     default -> 0;
                  };
               } else {
                  return 0;
               }
            } else {
               return switch (index) {
                  case 27 -> AlchemyTableEntity.this.getProcessTime();
                  case 28 -> AlchemyTableEntity.this.getElapsedTicks();
                  default -> 0;
               };
            }
         }

         private int getLongPart(long value, int part) {
            return (int)(value >>> part * 16 & 65535L);
         }

         public void set(int index, int value) {
         }

         public int getCount() {
            return 29;
         }
      };
   }

   private void setChangedAndSync() {
      this.setChanged();
      if (this.level != null) {
         this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
      }
   }

   public static void serverTick(Level level, BlockPos pos, BlockState state, AlchemyTableEntity blockEntity) {
      if (!level.isClientSide) {
         if (level.getBlockEntity(blockEntity.leftPortPos) instanceof AlchemyPortEntity leftPort
            && level.getBlockEntity(blockEntity.rightPortPos) instanceof AlchemyPortEntity rightPort
            && level.getBlockEntity(blockEntity.fuelPortPos) instanceof AlchemyPortEntity fuelPort) {
            FluidTank leftTank = leftPort.getTank();
            FluidTank rightTank = rightPort.getTank();
            FluidTank fuelTank = fuelPort.getTank();
            AlchemyRecipe recipe = AlchemyRecipe.getRecipes()
               .stream()
               .filter(candidate -> candidate.match(rightTank.getFluid(), leftTank.getFluid()))
               .findFirst()
               .orElse(null);
            if (recipe == null) {
               blockEntity.resetProcessing();
               return;
            }

            long currentTick = level.getGameTime();
            if (blockEntity.processingRecipe != null && blockEntity.processingRecipe != recipe) {
               blockEntity.resetProcessing();
            }

            if (blockEntity.processStartTick < 0L) {
               blockEntity.processStartTick = currentTick;
               blockEntity.processTime = recipe.processTime();
               blockEntity.setChangedAndSync();
            }

            blockEntity.processingRecipe = recipe;
            AlchemyRecipe.ProcessResult result = recipe.process(fuelTank, rightTank, leftTank, blockEntity, blockEntity.processStartTick, currentTick);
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

   public boolean isProcessing() {
      return this.processStartTick >= 0L;
   }

   public long getProcessStartTick() {
      return this.processStartTick;
   }

   public int getProcessTime() {
      return this.processTime;
   }

   public int getElapsedTicks() {
      if (this.isProcessing() && this.processTime > 0 && this.level != null) {
         long elapsed = Math.max(0L, this.level.getGameTime() - this.processStartTick);
         return (int)Math.min((long)this.processTime, elapsed);
      } else {
         return 0;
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

   @NotNull
   public CompoundTag getUpdateTag(Provider registries) {
      return this.saveWithoutMetadata(registries);
   }

   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   @Override
   protected void saveAdditional(CompoundTag compoundTag, Provider provider) {
      super.saveAdditional(compoundTag, provider);
      compoundTag.putLong("process_start_tick", this.processStartTick);
      compoundTag.putInt("process_time", this.processTime);
   }

   @Override
   protected void loadAdditional(CompoundTag compoundTag, Provider provider) {
      super.loadAdditional(compoundTag, provider);
      this.processStartTick = compoundTag.contains("process_start_tick") ? compoundTag.getLong("process_start_tick") : -1L;
      this.processTime = compoundTag.contains("process_time") ? compoundTag.getInt("process_time") : 0;
      this.processingRecipe = null;
   }
}
