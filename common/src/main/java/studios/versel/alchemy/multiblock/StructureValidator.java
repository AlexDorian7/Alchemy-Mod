package studios.versel.alchemy.multiblock;

import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class StructureValidator {
   private StructureValidator() {
   }

   public static boolean validate(Level level, BlockPos origin, Direction facing, StructureDefinition definition) {
      if (level != null && origin != null && facing != null && definition != null) {
         if (!facing.getAxis().isHorizontal()) {
            return false;
         } else {
            for (Entry<BlockPos, Set<Supplier<Block>>> entry : definition.getBlocks().entrySet()) {
               BlockPos localPos = entry.getKey();
               BlockPos worldPos = toWorldPos(origin, localPos, facing);
               BlockState state = level.getBlockState(worldPos);
               if ((!definition.isOptional(localPos) || !state.isAir()) && !definition.matches(localPos, state)) {
                  studios.versel.alchemy.Constants.LOG
                     .debug(
                        "Structure validation failed! Origin: "
                           + origin
                           + " Facing: "
                           + facing
                           + " Local position: "
                           + localPos
                           + " World position: "
                           + worldPos
                           + " Expected: "
                           + entry.getValue()
                           + " Actual: "
                           + state
                     );
                  return false;
               }
            }

            studios.versel.alchemy.Constants.LOG.debug("[Alchemy] Structure validated! Origin: " + origin + " Facing: " + facing);
            return true;
         }
      } else {
         return false;
      }
   }

   public static BlockPos toWorldPos(BlockPos origin, BlockPos localPos, Direction facing) {
      return origin.relative(facing.getClockWise(), localPos.getX()).relative(Direction.UP, localPos.getY()).relative(facing.getOpposite(), localPos.getZ());
   }
}
