package studios.versel.alchemy.fluid;

import java.util.HashMap;

import net.minecraft.world.level.block.Blocks;

public class MoltenFluidEntries {
   public static final HashMap<String, MoltenFluidEntry> ENTRIES = new HashMap<>();

   public static void register() {
   }

   static {
      ENTRIES.put("diamond", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("diamond", 0xFF00FFFF, () -> Blocks.DIAMOND_BLOCK).build()));
      ENTRIES.put("emerald", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("emerald", 0xFF00FF00, () -> Blocks.EMERALD_BLOCK).build()));
      ENTRIES.put(
         "redstone",
         new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("redstone", 0xFF7F0000, () -> Blocks.REDSTONE_BLOCK).setColoredFluid((state, level, pos) -> {
            int fluidLevel = state.getAmount() - 1;
            int red = fluidLevel * 223 / 7 + 32;
            return 0xFF000000 | red << 16;
         }).build())
      );
   }
}
