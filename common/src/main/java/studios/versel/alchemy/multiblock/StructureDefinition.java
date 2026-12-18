package studios.versel.alchemy.multiblock;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class StructureDefinition {
   private final Map<BlockPos, Set<Supplier<Block>>> blocks;
   private final Set<BlockPos> optionalPositions;

   private StructureDefinition(Map<BlockPos, Set<Supplier<Block>>> blocks, Set<BlockPos> optionalPositions) {
      Map<BlockPos, Set<Supplier<Block>>> immutableBlocks = new LinkedHashMap<>();
      blocks.forEach((pos, allowedBlocks) -> immutableBlocks.put(pos.immutable(), Set.copyOf(allowedBlocks)));
      this.blocks = Collections.unmodifiableMap(immutableBlocks);
      this.optionalPositions = Set.copyOf(optionalPositions);
   }

   public Map<BlockPos, Set<Supplier<Block>>> getBlocks() {
      return this.blocks;
   }

   public Set<Supplier<Block>> getAllowedBlocks(BlockPos pos) {
      return this.blocks.getOrDefault(pos, Set.of());
   }

   public boolean isOptional(BlockPos pos) {
      return this.optionalPositions.contains(pos);
   }

   public Set<BlockPos> getOptionalPositions() {
      return this.optionalPositions;
   }

   public int size() {
      return this.blocks.size();
   }

   public int requiredSize() {
      return this.blocks.size() - this.optionalPositions.size();
   }

   public boolean matches(BlockPos pos, BlockState state) {
      Set<Supplier<Block>> allowedBlocks = this.blocks.get(pos);
      return allowedBlocks == null ? false : allowedBlocks.stream().anyMatch(supplier -> state.is(supplier.get()));
   }

   public static StructureDefinition.Builder builder() {
      return new StructureDefinition.Builder();
   }

   public static final class Builder {
      private final Map<BlockPos, Set<Supplier<Block>>> blocks = new LinkedHashMap<>();
      private final Set<BlockPos> optionalPositions = new HashSet<>();

      private Builder() {
      }

      public StructureDefinition.Builder add(int x, int y, int z, Supplier<Block> block) {
         return this.add(new BlockPos(x, y, z), block);
      }

      public StructureDefinition.Builder add(BlockPos pos, Supplier<Block> block) {
         Objects.requireNonNull(block, "Block cannot be null");
         BlockPos key = pos.immutable();
         this.blocks.put(key, new LinkedHashSet<>(Set.of(block)));
         this.optionalPositions.remove(key);
         return this;
      }

      public StructureDefinition.Builder remove(int x, int y, int z) {
         return this.remove(new BlockPos(x, y, z));
      }

      public StructureDefinition.Builder remove(BlockPos pos) {
         BlockPos key = pos.immutable();
         this.blocks.remove(key);
         this.optionalPositions.remove(key);
         return this;
      }

      public StructureDefinition.Builder add(int x, int y, int z, Supplier<Block>... allowedBlocks) {
         return this.add(new BlockPos(x, y, z), allowedBlocks);
      }

      public StructureDefinition.Builder add(BlockPos pos, Supplier<Block>... allowedBlocks) {
         Objects.requireNonNull(allowedBlocks, "Blocks cannot be null");
         if (allowedBlocks.length == 0) {
            throw new IllegalArgumentException("At least one block must be supplied");
         } else {
            BlockPos key = pos.immutable();
            Set<Supplier<Block>> accepted = new LinkedHashSet<>();

            for (Supplier<Block> block : allowedBlocks) {
               accepted.add(Objects.requireNonNull(block));
            }

            this.blocks.put(key, accepted);
            this.optionalPositions.remove(key);
            return this;
         }
      }

      public StructureDefinition.Builder addOptional(int x, int y, int z, Supplier<Block>... allowedBlocks) {
         return this.addOptional(new BlockPos(x, y, z), allowedBlocks);
      }

      public StructureDefinition.Builder addOptional(BlockPos pos, Supplier<Block>... allowedBlocks) {
         this.add(pos, allowedBlocks);
         this.optionalPositions.add(pos.immutable());
         return this;
      }

      public StructureDefinition.Builder fill(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, Supplier<Block> block) {
         Objects.requireNonNull(block, "Block cannot be null");

         for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
               for (int z = minZ; z <= maxZ; z++) {
                  this.add(x, y, z, block);
               }
            }
         }

         return this;
      }

      public StructureDefinition.Builder fill(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, Supplier<Block>... allowedBlocks) {
         for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
               for (int z = minZ; z <= maxZ; z++) {
                  this.add(x, y, z, allowedBlocks);
               }
            }
         }

         return this;
      }

      public StructureDefinition build() {
         if (this.blocks.isEmpty()) {
            throw new IllegalStateException("Structure definition cannot be empty");
         } else {
            return new StructureDefinition(this.blocks, this.optionalPositions);
         }
      }
   }
}
