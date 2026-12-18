package studios.versel.alchemy.block;

import com.mojang.serialization.MapCodec;
import dev.architectury.registry.menu.MenuRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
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
import studios.versel.alchemy.block.entity.AlchemyTableEntity;
import studios.versel.alchemy.block.entity.ModBlockEntities;
import studios.versel.alchemy.block.states.ModBlockProperties;
import studios.versel.alchemy.menu.AlchemyMenu;
import studios.versel.alchemy.multiblock.MultiblockManager;

public class AlchemyTable extends MultiblockEntityBlock {
   public static final MapCodec<AlchemyTable> CODEC = simpleCodec(AlchemyTable::new);

   public AlchemyTable(Properties properties) {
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

   @Nullable
   @Override
   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new AlchemyTableEntity(pos, state);
   }

   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
      if (!(Boolean)state.getValue(ModBlockProperties.COMPLETED)) {
         return InteractionResult.PASS;
      } else if (level.isClientSide) {
         return InteractionResult.SUCCESS;
      } else if (player instanceof ServerPlayer serverPlayer) {
         if (level.getBlockEntity(pos) instanceof AlchemyTableEntity tableEntity) {
            SimpleMenuProvider var9 = new SimpleMenuProvider(
               (id, inventory, p) -> new AlchemyMenu(id, inventory, pos, tableEntity.createMenuData()), Component.literal("Alchemy")
            );
            MenuRegistry.openExtendedMenu(serverPlayer, var9, buffer -> buffer.writeBlockPos(pos));
            return InteractionResult.CONSUME;
         } else {
            return InteractionResult.PASS;
         }
      } else {
         return InteractionResult.PASS;
      }
   }

   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
      return level.isClientSide
         ? null
         : createTickerHelper(blockEntityType, (BlockEntityType)ModBlockEntities.ALCHEMY_TABLE.get(), AlchemyTableEntity::serverTick);
   }
}
