package studios.versel.alchemy.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.states.ModBlockProperties;

public final class AlchemyStructure {
   public static final StructureDefinition ALCHEMY_TABLE = StructureDefinition.builder()
      .add(0, 0, 0, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_TABLE))
      .add(-2, 0, 2, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_PORT))
      .add(2, 0, 2, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_PORT))
      .add(0, 0, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_PORT))
      .fill(-1, -1, 1, 1, 1, 3, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_GLASS))
      .fill(-2, -1, 0, -2, 1, 0, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(2, -1, 0, 2, 1, 0, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, -1, 4, -2, 1, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(2, -1, 4, 2, 1, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, -2, 0, -2, -2, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(2, -2, 0, 2, -2, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, -2, 0, 2, -2, 0, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, -2, 4, 2, -2, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, 2, 0, -2, 2, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(2, 2, 0, 2, 2, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, 2, 0, 2, 2, 0, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .fill(-2, 2, 4, 2, 2, 4, ModBlocks.asBlockSupplier(ModBlocks.ALCHEMY_BLOCK))
      .build();
   public static final MultiblockType ALCHEMY_TABLE_TYPE = new MultiblockType(
      ALCHEMY_TABLE,
      state -> state.is((Block)ModBlocks.ALCHEMY_TABLE.value()),
      state -> (Direction)state.getValue(HorizontalDirectionalBlock.FACING),
      ModBlockProperties.COMPLETED
   );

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

   private AlchemyStructure() {
   }

   public static void register() {
      MultiblockManager.register(ALCHEMY_TABLE_TYPE);
   }
}
