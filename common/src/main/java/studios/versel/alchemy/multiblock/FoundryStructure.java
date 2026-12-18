package studios.versel.alchemy.multiblock;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.states.ModBlockProperties;

public final class FoundryStructure {
   public static final StructureDefinition FOUNDRY = StructureDefinition.builder()
      .fill(-1, -1, 0, 1, 1, 2, ModBlocks.asBlockSupplier(ModBlocks.FOUNDRY_BRICKS))
      .add(0, 0, 0, ModBlocks.asBlockSupplier(ModBlocks.FOUNDRY))
      .add(0, -1, 2, ModBlocks.asBlockSupplier(ModBlocks.FOUNDRY_PORT))
      .remove(0, 0, 1)
      .remove(0, 1, 1)
      .build();
   public static final MultiblockType FOUNDRY_TYPE = new MultiblockType(
      FOUNDRY,
      state -> state.is((Block)ModBlocks.FOUNDRY.value()),
      state -> (Direction)state.getValue(HorizontalDirectionalBlock.FACING),
      ModBlockProperties.COMPLETED
   );

   private FoundryStructure() {
   }

   public static void register() {
      MultiblockManager.register(FOUNDRY_TYPE);
   }
}
