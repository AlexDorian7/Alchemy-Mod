package studios.versel.alchemy.datagen.neoforge;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import dev.architectury.core.block.ArchitecturyLiquidBlock;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.element.Element;
import studios.versel.alchemy.element.Elements;
import studios.versel.alchemy.element.Mineral;

/**
 * Loot table generation.
 *
 * <p>Every auto-registered element block ({@code <name>_block},
 * {@code raw_<name>_block}, stone block) drops itself via the vanilla
 * {@code dropSelf} helper (a standard single-item table with
 * {@code survives_explosion} and explosion decay). Any other mod block
 */
public class ModLootTableProvider extends LootTableProvider {

    public ModLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Set.of(), List.of(
                new SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)
        ), lookupProvider);
    }

    /**
     * Sub provider for block loot tables.
     */
    public static class ModBlockLootTables extends BlockLootSubProvider {

        /** Blocks already given a table (shared stones appear per element). */
        private final Set<Block> handled = new java.util.HashSet<>();

        public ModBlockLootTables(HolderLookup.Provider lookupProvider) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), lookupProvider);
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            // Skip vanilla blocks entirely so their missing tables are not
            // reported; we only care about our own blocks. Fluid blocks
            // (molten fluids, liquid starlight) have no loot table.
            return BuiltInRegistries.BLOCK.stream()
                    .filter(block -> BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(Constants.MOD_ID))
                    .filter(block -> !(block instanceof ArchitecturyLiquidBlock))
                    .filter(block -> block.getLootTable() != null)
                    .collect(Collectors.toList());
        }

        @Override
        protected void generate() {

            dropSelf(ModBlocks.ALCHEMY_BLOCK.get());
            dropSelf(ModBlocks.ALCHEMY_GLASS.get());
            dropSelf(ModBlocks.ALCHEMY_TABLE.get());
            dropSelf(ModBlocks.ALCHEMY_PORT.get());

            dropSelf(ModBlocks.FOUNDRY.get());
            dropSelf(ModBlocks.FOUNDRY_BRICKS.get());
            dropSelf(ModBlocks.FOUNDRY_PORT.get());

            add(ModBlocks.MITHRIL_ORE.get(), createOreDrop(ModBlocks.MITHRIL_ORE.get(), Elements.MITHRIL.rawItem().get()));
            add(ModBlocks.DEEPSLATE_MITHRIL_ORE.get(), createOreDrop(ModBlocks.DEEPSLATE_MITHRIL_ORE.get(), Elements.MITHRIL.rawItem().get()));

            add(ModBlocks.FOUNDRY_PORT_PLANT.get(), noDrop());

            // Element blocks: standard self-drop tables.
            for (Element element : Element.getRegistry()) {
                dropSelf(element.materialBlock().get());
                dropSelf(element.rawBlock().get());
                dropSelf(element.stoneBlock().get());
            }

            // Mineral fallback blocks: they are real registered blocks (used
            // when no other mod provides the mineral), so they need valid
            // tables even if an element currently resolves elsewhere.
            for (Mineral mineral : Mineral.getRegistry()) {
                if (mineral.ownBlock() != null) {
                    dropSelf(mineral.ownBlock().get());
                }
            }
        }

        @Override
        protected void dropSelf(Block block) {
            if (!handled.add(block)) {
                // Shared stone blocks (e.g. halite for sodium and chlorine).
                return;
            }
            ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
            if (!key.getNamespace().equals(Constants.MOD_ID)) {
                // Vanilla/Create blocks
                return;
            }
            super.dropSelf(block);
        }

        private static Block byPath(String path) {
            return BuiltInRegistries.BLOCK
                    .get(ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path));
        }

        private static Item byItemPath(String path) {
            return BuiltInRegistries.ITEM
                    .get(ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path));
        }
    }
}
