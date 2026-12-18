package studios.versel.alchemy.fluid;

import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.block.MoltenLiquidBlock;

public final class MoltenFluidEntrySettings {
   private final String name;
   private final int color;
   private final Supplier<Block> solidBlock;
   @Nullable
   private final Supplier<Block> flowingBlock;
   @Nullable
   private final ColoredFluid coloredFluid;
   @Nullable
   private final Class<? extends MoltenLiquidBlock> blockClass;

   private MoltenFluidEntrySettings(
      String name,
      int color,
      Supplier<Block> solidBlock,
      @Nullable Supplier<Block> flowingBlock,
      @Nullable ColoredFluid coloredFluid,
      @Nullable Class<? extends MoltenLiquidBlock> blockClass
   ) {
      this.name = name;
      this.color = color;
      this.solidBlock = solidBlock;
      this.flowingBlock = flowingBlock;
      this.coloredFluid = coloredFluid;
      this.blockClass = blockClass;
   }

   public String name() {
      return this.name;
   }

   public int color() {
      return this.color;
   }

   public Supplier<Block> solidBlock() {
      return this.solidBlock;
   }

   @Nullable
   public Supplier<Block> flowingBlock() {
      return this.flowingBlock;
   }

   @Nullable
   public ColoredFluid coloredFluid() {
      return this.coloredFluid;
   }

   @Nullable
   public Class<? extends MoltenLiquidBlock> blockClass() {
      return this.blockClass;
   }

   @Override
   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else if (obj != null && obj.getClass() == this.getClass()) {
         MoltenFluidEntrySettings that = (MoltenFluidEntrySettings)obj;
         return Objects.equals(this.name, that.name)
            && this.color == that.color
            && Objects.equals(this.solidBlock, that.solidBlock)
            && Objects.equals(this.flowingBlock, that.flowingBlock)
            && Objects.equals(this.coloredFluid, that.coloredFluid)
            && Objects.equals(this.blockClass, that.blockClass);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name, this.color, this.solidBlock, this.flowingBlock, this.coloredFluid, this.blockClass);
   }

   @Override
   public String toString() {
      return "MoltenFluidEntrySettings[name="
         + this.name
         + ", color="
         + this.color
         + ", solidBlock="
         + this.solidBlock
         + ", flowingBlock="
         + this.flowingBlock
         + ", coloredFluid="
         + this.coloredFluid
         + ", blockClass="
         + this.blockClass
         + "]";
   }

   public static class Builder {
      private String name;
      private int color;
      private Supplier<Block> solidBlock;
      @Nullable
      private Supplier<Block> flowingBlock = () -> Blocks.COBBLESTONE;
      @Nullable
      private ColoredFluid coloredFluid = null;
      @Nullable
      private Class<? extends MoltenLiquidBlock> blockClass = null;

      public static MoltenFluidEntrySettings.Builder of(String name, int color, Supplier<Block> solidBlock) {
         return new MoltenFluidEntrySettings.Builder().setName(name).setColor(color).setSolidBlock(solidBlock);
      }

      public MoltenFluidEntrySettings.Builder setName(String name) {
         this.name = name;
         return this;
      }

      public MoltenFluidEntrySettings.Builder setColor(int color) {
         this.color = color;
         return this;
      }

      public MoltenFluidEntrySettings.Builder setSolidBlock(Supplier<Block> solidBlock) {
         this.solidBlock = solidBlock;
         return this;
      }

      public MoltenFluidEntrySettings.Builder setFlowingBlock(@Nullable Supplier<Block> flowingBlock) {
         this.flowingBlock = flowingBlock;
         return this;
      }

      public MoltenFluidEntrySettings.Builder setColoredFluid(@Nullable ColoredFluid coloredFluid) {
         this.coloredFluid = coloredFluid;
         return this;
      }

      public MoltenFluidEntrySettings.Builder setBlockClass(@Nullable Class<? extends MoltenLiquidBlock> blockClass) {
         this.blockClass = blockClass;
         return this;
      }

      public MoltenFluidEntrySettings build() {
         return new MoltenFluidEntrySettings(this.name, this.color, this.solidBlock, this.flowingBlock, this.coloredFluid, this.blockClass);
      }
   }
}
