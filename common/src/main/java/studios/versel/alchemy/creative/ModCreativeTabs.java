package studios.versel.alchemy.creative;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab.Row;
import net.minecraft.world.level.ItemLike;
import studios.versel.alchemy.element.Element;
import studios.versel.alchemy.element.Elements;
import studios.versel.alchemy.fluid.MoltenFluidEntries;
import studios.versel.alchemy.fluid.MoltenFluidEntry;
import studios.versel.alchemy.item.ModItems;

public final class ModCreativeTabs {
   private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create("alchemy", Registries.CREATIVE_MODE_TAB);
   public static final RegistrySupplier<CreativeModeTab> ALCHEMY = TABS.register(
      "alchemy",
      () -> CreativeModeTab.builder(Row.TOP, 1)
         .title(Component.translatable("itemGroup.alchemy"))
         .icon(() -> new ItemStack((ItemLike)ModItems.ALCHEMY_TABLE.get()))
         .displayItems((parameters, output) -> {
            output.accept((ItemLike)ModItems.ALCHEMY_TABLE.get());
            output.accept((ItemLike)ModItems.ALCHEMY_BLOCK.get());
            output.accept((ItemLike)ModItems.ALCHEMY_GLASS.get());
            output.accept((ItemLike)ModItems.ALCHEMY_PORT.get());
            output.accept((ItemLike)ModItems.FOUNDRY.get());
            output.accept((ItemLike)ModItems.FOUNDRY_BRICKS.get());
            output.accept((ItemLike)ModItems.FOUNDRY_PORT.get());
            output.accept((ItemLike)Elements.MITHRIL.materialBlockItem().get());
            output.accept((ItemLike)Elements.MITHRIL.rawBlockItem().get());
            output.accept((ItemLike)Elements.MITHRIL.stoneBlockItem().get());
            output.accept((ItemLike)ModItems.MITHRIL_ORE.get());
            output.accept((ItemLike)ModItems.DEEPSLATE_MITHRIL_ORE.get());
            output.accept((ItemLike)Elements.MITHRIL.ingot().get());
            output.accept((ItemLike)Elements.MITHRIL.rawItem().get());
         })
         .build()
   );
   public static final RegistrySupplier<CreativeModeTab> ALCHEMY_FLUIDS = TABS.register(
      "alchemy_fluids",
      () -> CreativeModeTab.builder(Row.TOP, 1)
         .title(Component.translatable("itemGroup.alchemy_fluids"))
         .icon(() -> new ItemStack((ItemLike)ModItems.LIQUID_STARLIGHT_BUCKET.get()))
         .displayItems((parameters, output) -> {
            output.accept((ItemLike)ModItems.LIQUID_STARLIGHT_BUCKET.get());
            output.accept((ItemLike)ModItems.LIQUID_STARLIGHT.get());

            for (MoltenFluidEntry entry : MoltenFluidEntries.ENTRIES.values()) {
               output.accept((ItemLike)entry.getBucket().get());
               output.accept((ItemLike)entry.getBlockItem().get());
            }
         })
         .build()
   );
   public static final RegistrySupplier<CreativeModeTab> ALCHEMY_MINERALS = TABS.register(
      "alchemy_minerals",
      () -> CreativeModeTab.builder(Row.TOP, 1)
         .title(Component.translatable("itemGroup.alchemy_minerals"))
         .icon(() -> new ItemStack((ItemLike)Elements.LEAD.stoneBlockItem().get()))
         .displayItems((parameters, output) -> {
            Set<Object> seen = Collections.newSetFromMap(new IdentityHashMap<>());

            for (Element element : Element.getRegistry()) {
               BlockItem item = element.stoneBlockItem() == null ? null : element.stoneBlockItem().get();
               if (item != null && seen.add(item)) {
                  output.accept(item);
               }
            }
         })
         .build()
   );
   public static final RegistrySupplier<CreativeModeTab> ALCHEMY_ELEMENTS = TABS.register(
      "alchemy_elements",
      () -> CreativeModeTab.builder(Row.TOP, 1)
         .title(Component.translatable("itemGroup.alchemy_elements"))
         .icon(() -> new ItemStack((ItemLike)Elements.HYDROGEN.materialBlockItem().get()))
         .displayItems((parameters, output) -> {
            for (Element element : Element.getRegistry()) {
               output.accept((ItemLike)element.materialBlockItem().get());
               output.accept((ItemLike)element.rawBlockItem().get());
               output.accept((ItemLike)element.ingot().get());
               output.accept((ItemLike)element.rawItem().get());
            }
         })
         .build()
   );

   public static void register() {
      TABS.register();
   }

   private ModCreativeTabs() {
   }
}
