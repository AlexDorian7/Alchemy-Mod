package studios.versel.alchemy.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.block.entity.FoundryBlockEntity;
import studios.versel.alchemy.block.entity.ModBlockEntities;
import studios.versel.alchemy.block.states.ModBlockProperties;
import studios.versel.alchemy.multiblock.MultiblockManager;

public class FoundryBlock extends VisibleMultiblockEntityBlock {
   public static final MapCodec<FoundryBlock> CODEC = simpleCodec(FoundryBlock::new);

   public FoundryBlock(Properties properties) {
      super(properties);
      this.registerDefaultState(
         (BlockState)((BlockState)this.defaultBlockState().setValue(ModBlockProperties.COMPLETED, false))
            .setValue(HorizontalDirectionalBlock.FACING, Direction.NORTH)
      );
   }

   protected MapCodec<? extends BaseEntityBlock> codec() {
      return CODEC;
   }

   @Override
   protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
      super.createBlockStateDefinition(builder);
      builder.add(new Property[]{HorizontalDirectionalBlock.FACING});
   }

   @Nullable
   @Override
   public BlockState getStateForPlacement(BlockPlaceContext context) {
      return (BlockState)((BlockState)this.defaultBlockState().setValue(ModBlockProperties.COMPLETED, false))
         .setValue(HorizontalDirectionalBlock.FACING, context.getHorizontalDirection().getOpposite());
   }

   @Override
   protected void onMultiblockRemoved(BlockState state, Level level, BlockPos pos) {
      MultiblockManager.updateAround(level, pos, (Direction)state.getValue(HorizontalDirectionalBlock.FACING));
   }

   @Override
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new FoundryBlockEntity(pos, state);
   }

   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
      return level.isClientSide ? null : createTickerHelper(blockEntityType, (BlockEntityType)ModBlockEntities.FOUNDRY.get(), FoundryBlockEntity::serverTick);
   }

   protected ItemInteractionResult useItemOn(
      ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult
   ) {
      if (level.isClientSide()) {
         return ItemInteractionResult.SUCCESS;
      } else {
         return level.getBlockEntity(pos) instanceof FoundryBlockEntity foundryBlockEntity
            ? foundryBlockEntity.useItem(itemStack, state, level, pos, player, interactionHand, blockHitResult)
            : ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
      }
   }

   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult blockHitResult) {
      if (level.isClientSide()) {
         return InteractionResult.SUCCESS;
      } else {
         return level.getBlockEntity(pos) instanceof FoundryBlockEntity foundryBlockEntity
            ? foundryBlockEntity.use(state, level, pos, player, blockHitResult)
            : InteractionResult.PASS;
      }
   }
}
