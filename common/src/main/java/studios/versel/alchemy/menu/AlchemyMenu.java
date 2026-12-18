package studios.versel.alchemy.menu;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.states.ModBlockProperties;

public class AlchemyMenu extends AbstractContainerMenu {
   private final BlockPos tablePosition;
   private final ContainerData data;
   private static final int VALUES_PER_PORT = 9;

   public AlchemyMenu(int containerId, Inventory inventory, BlockPos tablePosition, ContainerData data) {
      super((MenuType)ModMenus.ALCHEMY_MENU.get(), containerId);
      this.tablePosition = tablePosition;
      this.data = data;
      this.addDataSlots(data);
   }

   public AlchemyMenu(int containerId, Inventory inventory, FriendlyByteBuf buffer) {
      this(containerId, inventory, buffer.readBlockPos(), new SimpleContainerData(29));
   }

   public BlockPos getTablePosition() {
      return this.tablePosition;
   }

   public static BlockPos getLeftPortPos(BlockPos tablePos, Direction facing) {
      return tablePos.relative(facing.getOpposite())
         .relative(facing.getOpposite())
         .relative(facing.getCounterClockWise())
         .relative(facing.getCounterClockWise());
   }

   public static BlockPos getRightPortPos(BlockPos tablePos, Direction facing) {
      return tablePos.relative(facing.getOpposite()).relative(facing.getOpposite()).relative(facing.getClockWise()).relative(facing.getClockWise());
   }

   public static BlockPos getFuelPortPos(BlockPos tablePos, Direction facing) {
      return tablePos.relative(facing.getOpposite()).relative(facing.getOpposite()).relative(facing.getOpposite()).relative(facing.getOpposite());
   }

   public int getFluidId(int port) {
      this.validatePort(port);
      return this.data.get(port * 9);
   }

   public Fluid getFluid(int port) {
      return (Fluid)BuiltInRegistries.FLUID.byId(this.getFluidId(port));
   }

   public long getFluidAmount(int port) {
      this.validatePort(port);
      return this.readLong(port * 9 + 1);
   }

   public long getCapacity(int port) {
      this.validatePort(port);
      return this.readLong(port * 9 + 5);
   }

   private long readLong(int offset) {
      return this.data.get(offset) & 65535
         | (long)(this.data.get(offset + 1) & 65535) << 16
         | (long)(this.data.get(offset + 2) & 65535) << 32
         | (long)(this.data.get(offset + 3) & 65535) << 48;
   }

   private void validatePort(int port) {
      if (port < 0 || port > 2) {
         throw new IndexOutOfBoundsException("Invalid port: " + port);
      }
   }

   public int getProcessTime() {
      return this.data.get(27);
   }

   public int getElapsedTicks() {
      return this.data.get(28);
   }

   public float getProgress() {
      int processTime = this.getProcessTime();
      return processTime <= 0 ? 0.0F : Math.min(1.0F, (float)this.getElapsedTicks() / processTime);
   }

   public boolean isProcessing() {
      return this.getElapsedTicks() > 0;
   }

   public ItemStack quickMoveStack(Player player, int index) {
      return ItemStack.EMPTY;
   }

   public boolean stillValid(Player player) {
      if (player.distanceToSqr(this.tablePosition.getX() + 0.5, this.tablePosition.getY() + 0.5, this.tablePosition.getZ() + 0.5) > 64.0) {
         return false;
      } else {
         BlockState state = player.level().getBlockState(this.tablePosition);
         return state.is((Block)ModBlocks.ALCHEMY_TABLE.get()) && (Boolean)state.getValue(ModBlockProperties.COMPLETED);
      }
   }
}
