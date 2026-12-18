package studios.versel.alchemy.client;

import dev.architectury.core.item.ArchitecturyBucketItem;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import dev.architectury.registry.registries.RegistrySupplier;
import java.util.HashMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import studios.versel.alchemy.fluid.ModFluids;
import studios.versel.alchemy.fluid.MoltenFluidEntries;
import studios.versel.alchemy.fluid.MoltenFluidEntry;
import studios.versel.alchemy.item.ModItems;

public class ItemColors {
   private static final HashMap<RegistrySupplier<? extends Item>, Integer> COLORS = new HashMap<>();

   public static void registerItemColors() {
      for (RegistrySupplier<? extends Item> itemSupplier : COLORS.keySet()) {
         Item item = (Item)itemSupplier.get();
         int index = item instanceof ArchitecturyBucketItem ? 1 : 0;
         ColorHandlerRegistry.registerItemColors((itemStack, tintIndex) -> tintIndex == index ? COLORS.get(itemSupplier) : -1, new ItemLike[]{item});
      }
   }

   static {
      COLORS.put(ModItems.LIQUID_STARLIGHT_BUCKET, ModFluids.LIQUID_STARLIGHT_ATTRIBUTES.getColor());
      COLORS.put(ModItems.LIQUID_STARLIGHT, ModFluids.LIQUID_STARLIGHT_ATTRIBUTES.getColor());

      for (MoltenFluidEntry entry : MoltenFluidEntries.ENTRIES.values()) {
         COLORS.put(entry.getBucket(), entry.getColor());
         COLORS.put(entry.getBlockItem(), entry.getColor());
      }
   }
}
