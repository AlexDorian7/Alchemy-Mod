package studios.versel.alchemy.multiblock;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public final class MultiblockManager {
   private static final Set<MultiblockType> TYPES = new HashSet<>();

   private MultiblockManager() {
   }

   public static void register(MultiblockType type) {
      TYPES.add(type);
   }

   public static void updateAround(Level level, BlockPos changedPos) {
      updateAround(level, changedPos, null);
   }

   public static void updateAround(Level level, BlockPos changedPos, Direction removedFacing) {
      if (!level.isClientSide()) {
         Queue<BlockPos> queue = new ArrayDeque<>();
         Set<BlockPos> visited = new HashSet<>();
         Set<MultiblockManager.Candidate> candidates = new HashSet<>();
         queue.add(changedPos.immutable());
         if (removedFacing != null) {
            for (MultiblockType type : TYPES) {
               addFootprint(queue, changedPos, removedFacing, type);
            }
         }

         while (!queue.isEmpty()) {
            BlockPos anchor = queue.poll();
            if (visited.add(anchor)) {
               for (MultiblockType type : TYPES) {
                  StructureDefinition definition = type.getDefinition();

                  for (Direction facing : Plane.HORIZONTAL) {
                     for (BlockPos offset : definition.getBlocks().keySet()) {
                        BlockPos controllerPos = anchor.relative(facing.getClockWise(), -offset.getX())
                           .relative(Direction.UP, -offset.getY())
                           .relative(facing, offset.getZ());
                        BlockState controllerState = level.getBlockState(controllerPos);
                        if (type.isController(controllerState)) {
                           Direction actualFacing = type.getFacing(controllerState);
                           if (actualFacing != null && actualFacing.getAxis().isHorizontal()) {
                              MultiblockManager.Candidate candidate = new MultiblockManager.Candidate(type, controllerPos.immutable(), actualFacing);
                              if (candidates.add(candidate)) {
                                 addFootprint(queue, controllerPos, actualFacing, type);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         List<MultiblockManager.Candidate> validCandidates = new ArrayList<>();

         for (MultiblockManager.Candidate candidate : candidates) {
            if (StructureValidator.validate(level, candidate.pos(), candidate.facing(), candidate.type().getDefinition())) {
               validCandidates.add(candidate);
            }
         }

         Set<MultiblockManager.Candidate> conflicting = new HashSet<>();

         for (int i = 0; i < validCandidates.size(); i++) {
            MultiblockManager.Candidate first = validCandidates.get(i);
            Set<BlockPos> firstPositions = getFootprint(first.pos(), first.facing(), first.type());

            for (int j = i + 1; j < validCandidates.size(); j++) {
               MultiblockManager.Candidate second = validCandidates.get(j);
               Set<BlockPos> secondPositions = getFootprint(second.pos(), second.facing(), second.type());
               if (!Collections.disjoint(firstPositions, secondPositions)) {
                  conflicting.add(first);
                  conflicting.add(second);
               }
            }
         }

         Map<Property<Boolean>, Set<BlockPos>> completedPositions = new HashMap<>();

         for (MultiblockManager.Candidate candidatex : validCandidates) {
            if (!conflicting.contains(candidatex)) {
               Property<Boolean> property = candidatex.type().getCompletedProperty();
               completedPositions.computeIfAbsent(property, ignored -> new HashSet<>())
                  .addAll(getFootprint(candidatex.pos(), candidatex.facing(), candidatex.type()));
            }
         }

         for (MultiblockType type : TYPES) {
            Property<Boolean> property = type.getCompletedProperty();
            Set<BlockPos> completed = completedPositions.getOrDefault(property, Collections.emptySet());
            Set<BlockPos> affected = new HashSet<>(visited);

            for (MultiblockManager.Candidate candidatexx : candidates) {
               if (candidatexx.type() == type) {
                  affected.addAll(getFootprint(candidatexx.pos(), candidatexx.facing(), type));
               }
            }

            for (BlockPos pos : affected) {
               BlockState state = level.getBlockState(pos);
               if (state.hasProperty(property)) {
                  boolean isCompleted = completed.contains(pos);
                  if ((Boolean)state.getValue(property) != isCompleted) {
                     level.setBlock(pos, (BlockState)state.setValue(property, isCompleted), 2);
                  }
               }
            }
         }
      }
   }

   private static void addFootprint(Queue<BlockPos> queue, BlockPos origin, Direction facing, MultiblockType type) {
      for (BlockPos offset : type.getDefinition().getBlocks().keySet()) {
         queue.add(StructureValidator.toWorldPos(origin, offset, facing));
      }
   }

   private static Set<BlockPos> getFootprint(BlockPos origin, Direction facing, MultiblockType type) {
      Set<BlockPos> positions = new HashSet<>();

      for (BlockPos offset : type.getDefinition().getBlocks().keySet()) {
         positions.add(StructureValidator.toWorldPos(origin, offset, facing));
      }

      return positions;
   }

   private record Candidate(MultiblockType type, BlockPos pos, Direction facing) {
   }
}
