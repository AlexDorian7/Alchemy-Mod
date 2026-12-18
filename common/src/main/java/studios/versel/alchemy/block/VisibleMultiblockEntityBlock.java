package studios.versel.alchemy.block;

import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.jetbrains.annotations.NotNull;

public abstract class VisibleMultiblockEntityBlock extends MultiblockEntityBlock {
   public VisibleMultiblockEntityBlock(Properties properties) {
      super(properties);
   }

   @NotNull
   @Override
   protected RenderShape getRenderShape(BlockState state) {
      return RenderShape.MODEL;
   }
}
