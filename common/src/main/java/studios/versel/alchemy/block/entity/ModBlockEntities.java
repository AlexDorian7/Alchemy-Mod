package studios.versel.alchemy.block.entity;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityType.Builder;
import studios.versel.alchemy.block.ModBlocks;

public final class ModBlockEntities {
   private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create("alchemy", Registries.BLOCK_ENTITY_TYPE);
   public static final RegistrySupplier<BlockEntityType<AlchemyPortEntity>> ALCHEMY_PORT = BLOCK_ENTITIES.register(
      "alchemy_port", () -> Builder.of(AlchemyPortEntity::new, new Block[]{(Block)ModBlocks.ALCHEMY_PORT.get()}).build(null)
   );
   public static final RegistrySupplier<BlockEntityType<AlchemyTableEntity>> ALCHEMY_TABLE = BLOCK_ENTITIES.register(
      "alchemy_table", () -> Builder.of(AlchemyTableEntity::new, new Block[]{(Block)ModBlocks.ALCHEMY_TABLE.get()}).build(null)
   );
   public static final RegistrySupplier<BlockEntityType<FoundryBlockEntity>> FOUNDRY = BLOCK_ENTITIES.register(
      "foundry", () -> Builder.of(FoundryBlockEntity::new, new Block[]{(Block)ModBlocks.FOUNDRY.get()}).build(null)
   );
   public static final RegistrySupplier<BlockEntityType<FoundryPortEntity>> FOUNDRY_PORT = BLOCK_ENTITIES.register(
      "foundry_port", () -> Builder.of(FoundryPortEntity::new, new Block[]{(Block)ModBlocks.FOUNDRY_PORT.get()}).build(null)
   );

   public static void register() {
      BLOCK_ENTITIES.register();
   }

   private ModBlockEntities() {
   }
}
