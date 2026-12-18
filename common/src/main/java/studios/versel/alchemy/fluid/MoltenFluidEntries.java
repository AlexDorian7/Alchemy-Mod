package studios.versel.alchemy.fluid;

import dev.architectury.platform.Platform;
import java.util.HashMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class MoltenFluidEntries {
   public static final HashMap<String, MoltenFluidEntry> ENTRIES = new HashMap<>();

   public static void register() {
   }

   static {
      ENTRIES.put("diamond", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("diamond", -16711681, () -> Blocks.DIAMOND_BLOCK).build()));
      ENTRIES.put("emerald", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("emerald", -16711936, () -> Blocks.EMERALD_BLOCK).build()));
      ENTRIES.put(
         "redstone",
         new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("redstone", -8454144, () -> Blocks.REDSTONE_BLOCK).setColoredFluid((state, level, pos) -> {
            int fluidLevel = state.getAmount() - 1;
            int red = fluidLevel * 223 / 7 + 32;
            return 0xFF000000 | red << 16;
         }).build())
      );
      if (Platform.isModLoaded("create")) {
         ENTRIES.put(
            "zinc",
            new MoltenFluidEntry(
               MoltenFluidEntrySettings.Builder.of(
                     "zinc", -1, () -> (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "raw_zinc_block"))
                  )
                  .setFlowingBlock(() -> (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "asurine")))
                  .build()
            )
         );
         ENTRIES.put(
            "iron",
            new MoltenFluidEntry(
               MoltenFluidEntrySettings.Builder.of("iron", -49408, () -> Blocks.RAW_IRON_BLOCK)
                  .setFlowingBlock(() -> (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "crimsite")))
                  .build()
            )
         );
         ENTRIES.put(
            "copper",
            new MoltenFluidEntry(
               MoltenFluidEntrySettings.Builder.of("copper", -3580363, () -> Blocks.RAW_COPPER_BLOCK)
                  .setFlowingBlock(() -> (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "veridium")))
                  .build()
            )
         );
         ENTRIES.put(
            "gold",
            new MoltenFluidEntry(
               MoltenFluidEntrySettings.Builder.of("gold", -539599, () -> Blocks.RAW_GOLD_BLOCK)
                  .setFlowingBlock(() -> (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "ochrum")))
                  .build()
            )
         );
      } else {
         ENTRIES.put("iron", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("iron", -49408, () -> Blocks.RAW_IRON_BLOCK).build()));
         ENTRIES.put("copper", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("copper", -3580363, () -> Blocks.RAW_COPPER_BLOCK).build()));
         ENTRIES.put("gold", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("gold", -539599, () -> Blocks.RAW_GOLD_BLOCK).build()));
      }
   }
}
