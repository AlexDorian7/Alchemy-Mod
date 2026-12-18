package studios.versel.alchemy.item;

import dev.architectury.core.item.ArchitecturyBucketItem;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import java.util.function.Function;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.fluid.ModFluids;

public class ModItems {
   public static final DeferredRegister<Item> ITEMS = DeferredRegister.create("alchemy", Registries.ITEM);
   public static final RegistrySupplier<BlockItem> ALCHEMY_TABLE = item("alchemy_table", blockItem(ModBlocks.ALCHEMY_TABLE));
   public static final RegistrySupplier<BlockItem> ALCHEMY_BLOCK = item("alchemy_block", blockItem(ModBlocks.ALCHEMY_BLOCK));
   public static final RegistrySupplier<BlockItem> ALCHEMY_GLASS = item("alchemy_glass", blockItem(ModBlocks.ALCHEMY_GLASS));
   public static final RegistrySupplier<BlockItem> ALCHEMY_PORT = item("alchemy_port", blockItem(ModBlocks.ALCHEMY_PORT));
   public static final RegistrySupplier<BlockItem> MITHRIL_ORE = item("mithril_ore", blockItem(ModBlocks.MITHRIL_ORE));
   public static final RegistrySupplier<BlockItem> DEEPSLATE_MITHRIL_ORE = item("deepslate_mithril_ore", blockItem(ModBlocks.DEEPSLATE_MITHRIL_ORE));
   public static final RegistrySupplier<BlockItem> FOUNDRY = item("foundry", blockItem(ModBlocks.FOUNDRY));
   public static final RegistrySupplier<BlockItem> FOUNDRY_BRICKS = item("foundry_bricks", blockItem(ModBlocks.FOUNDRY_BRICKS));
   public static final RegistrySupplier<BlockItem> FOUNDRY_PORT = item("foundry_port", blockItem(ModBlocks.FOUNDRY_PORT));
   public static final RegistrySupplier<ArchitecturyBucketItem> LIQUID_STARLIGHT_BUCKET = item(
      "liquid_starlight_bucket", bucketItem(ModFluids.LIQUID_STARLIGHT_STILL)
   );
   public static final RegistrySupplier<BlockItem> LIQUID_STARLIGHT = item("liquid_starlight", blockItem(ModBlocks.LIQUID_STARLIGHT_FLUID_BLOCK));

   public static Function<Properties, BlockItem> blockItem(RegistrySupplier<? extends Block> block) {
      return properties -> new BlockItem((Block)block.get(), properties);
   }

   public static Function<Properties, ArchitecturyBucketItem> bucketItem(RegistrySupplier<? extends Fluid> fluid) {
      return properties -> new ArchitecturyBucketItem(fluid, properties);
   }

   public static <T extends Item> RegistrySupplier<T> item(String name, Function<Properties, T> factory) {
      return ITEMS.register(name, () -> factory.apply(new Properties()));
   }

   public static final RegistrySupplier<ArchitecturyBucketItem> MOLTEN_MITHRIL_BUCKET = item("molten_mithril_bucket", bucketItem(ModFluids.MOLTEN_MITHRIL_STILL));
   public static final RegistrySupplier<BlockItem> MOLTEN_MITHRIL = item("molten_mithril", blockItem(ModBlocks.MOLTEN_MITHRIL_FLUID_BLOCK));

   public static void register() {
      ITEMS.register();
   }

   @SuppressWarnings("unchecked")
   public static RegistrySupplier<Item> asItem(RegistrySupplier<? extends Item> item) {
      return (RegistrySupplier<Item>) item;
   }
}
