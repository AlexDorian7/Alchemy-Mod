package studios.versel.alchemy.client;

import dev.architectury.core.item.ArchitecturyBucketItem;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.item.Item;
import studios.versel.alchemy.fluid.ModFluids;
import studios.versel.alchemy.fluid.MoltenFluidEntries;
import studios.versel.alchemy.fluid.MoltenFluidEntry;
import studios.versel.alchemy.item.ModItems;

import java.util.HashMap;

public class ItemColors {

    private static final HashMap<RegistrySupplier<? extends Item>, Integer> COLORS = new HashMap<>();

    static {
        COLORS.put(ModItems.MOLTEN_MITHRIL_BUCKET, ModFluids.MOLTEN_MITHRIL_ATTRIBUTES.getColor());
        COLORS.put(ModItems.MOLTEN_MITHRIL, ModFluids.MOLTEN_MITHRIL_ATTRIBUTES.getColor());

        COLORS.put(ModItems.LIQUID_STARLIGHT_BUCKET, ModFluids.LIQUID_STARLIGHT_ATTRIBUTES.getColor());
        COLORS.put(ModItems.LIQUID_STARLIGHT, ModFluids.LIQUID_STARLIGHT_ATTRIBUTES.getColor());

        for (MoltenFluidEntry entry : MoltenFluidEntries.ENTRIES.values()) {
            COLORS.put(entry.getBucket(), entry.getColor());
            COLORS.put(entry.getBlockItem(), entry.getColor());
        }


    }


    public static void registerItemColors() {

        for (RegistrySupplier<? extends Item> itemSupplier : COLORS.keySet()) {
            Item item = itemSupplier.get();
            int index = item instanceof ArchitecturyBucketItem ? 1 : 0;
            ColorHandlerRegistry.registerItemColors(
                    (itemStack, tintIndex) -> {
                        if (tintIndex == index) return COLORS.get(itemSupplier);
                        return -1;
                    },
                    item
            );
        }
    }
}
