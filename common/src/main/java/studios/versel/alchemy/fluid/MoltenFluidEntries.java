package studios.versel.alchemy.fluid;

import dev.architectury.platform.Platform;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;

import java.util.HashMap;

public class MoltenFluidEntries {
    public static final HashMap<String, MoltenFluidEntry> ENTRIES = new HashMap<>();

    static {

        ENTRIES.put("diamond", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("diamond", 0xFF00FFFF, () -> Blocks.DIAMOND_BLOCK).build()));
        ENTRIES.put("emerald", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("emerald", 0xFF00FF00, () -> Blocks.EMERALD_BLOCK).build()));
        ENTRIES.put("redstone", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("redstone", 0xFF7F0000, () -> Blocks.REDSTONE_BLOCK).setColoredFluid((state, level, pos) -> {
            int fluidLevel = state.getAmount()-1;
            int red = fluidLevel * 223 / 7 + 32;
            return 0xFF000000 | (red << 16);
        }).build()));


        // register create fluids
        if (Platform.isModLoaded("create")) {
            ENTRIES.put("zinc", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("zinc", 0xFFFFFFFF, () -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "raw_zinc_block")))
                    .setFlowingBlock(() -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "asurine"))).build()));
            ENTRIES.put("iron", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("iron", 0xFFFF3F00, () -> Blocks.RAW_IRON_BLOCK)
                    .setFlowingBlock(() -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "crimsite"))).build()));
            ENTRIES.put("copper", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("copper", 0xFFC95E35, () -> Blocks.RAW_COPPER_BLOCK)
                    .setFlowingBlock(() -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "veridium"))).build()));
            ENTRIES.put("gold", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("gold", 0xFFF7C431, () -> Blocks.RAW_GOLD_BLOCK)
                    .setFlowingBlock(() -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "ochrum"))).build()));
        } else {
            ENTRIES.put("iron", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("iron", 0xFFFF3F00, () -> Blocks.RAW_IRON_BLOCK).build()));
            ENTRIES.put("copper", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("copper", 0xFFC95E35, () -> Blocks.RAW_COPPER_BLOCK).build()));
            ENTRIES.put("gold", new MoltenFluidEntry(MoltenFluidEntrySettings.Builder.of("gold", 0xFFF7C431, () -> Blocks.RAW_GOLD_BLOCK).build()));
        }

    }

    public static void register() {
        // When the entry is created it registers everything so no need to do anything here.
        // The static block above will register everything when the class is first loaded.
        // We use this function to load the class
    }
}
