package studios.versel.alchemy.fluid;

import dev.architectury.platform.Platform;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.HashMap;

public class MoltenFluidEntries {
    public static final HashMap<String, MoltenFluidEntry> ENTRIES = new HashMap<>();

    static {

        ENTRIES.put("diamond", new MoltenFluidEntry("diamond", 0xFF00FFFF, () -> Blocks.DIAMOND_BLOCK));
        ENTRIES.put("emerald", new MoltenFluidEntry("emerald", 0xFF00FF00, () -> Blocks.EMERALD_BLOCK));
        ENTRIES.put("redstone", new MoltenFluidEntry("redstone", 0xFF7F0000, () -> Blocks.REDSTONE_BLOCK, null, (state, level, pos) -> {
            int fluidLevel = state.getAmount()-1;
            int red = fluidLevel * 223 / 7 + 32;
            return 0xFF000000 | (red << 16);
        }));


        // register create fluids
        if (Platform.isModLoaded("create")) {
            ENTRIES.put("zinc", new MoltenFluidEntry("zinc", 0xFFFFFFFF,
                    () -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "raw_zinc")),
                    () -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "asurine")), null));
            ENTRIES.put("iron", new MoltenFluidEntry("iron", 0xFFFF3F00,
                    () -> Blocks.RAW_IRON_BLOCK,
                    () -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "crimsite")), null));
            ENTRIES.put("copper", new MoltenFluidEntry("copper", 0xFFC95E35,
                    () -> Blocks.RAW_COPPER_BLOCK,
                    () -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "veridium")), null));
            ENTRIES.put("gold", new MoltenFluidEntry("gold", 0xFFF7C431,
                    () -> Blocks.RAW_GOLD_BLOCK,
                    () -> BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", "ochrum")), null));
        } else {
            ENTRIES.put("iron", new MoltenFluidEntry("iron", 0xFFFF3F00, () -> Blocks.RAW_IRON_BLOCK));
            ENTRIES.put("copper", new MoltenFluidEntry("copper", 0xFFC95E35, () -> Blocks.RAW_COPPER_BLOCK));
            ENTRIES.put("gold", new MoltenFluidEntry("gold", 0xFFF7C431, () -> Blocks.RAW_GOLD_BLOCK));
        }

    }

    public static void register() {
        // When the entry is created it registers everything so no need to do anything here.
        // The static block above will register everything when the class is first loaded.
        // We use this function to load the class
    }
}
