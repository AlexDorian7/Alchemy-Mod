package studios.versel.alchemy.datagen.neoforge;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.element.Element;
import studios.versel.alchemy.element.Mineral;

/**
 * Block tag generation.
 *
 * <p>Every auto-registered element block gets mineability and tool tier tags:
 * pickaxe-mineable and requires an iron tool. Sound type decides the axe
 * exception - wood-sounding blocks are axe-mineable instead. Vanilla/Create
 * blocks (iron, copper, gold, coal, crimsite, ...) are skipped since vanilla
 * already tags them.</p>
 */
public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Constants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tagged.clear();

        // Element blocks: material/raw pickaxe+iron tier, stone
        // pickaxe+stone tier. Mithril is skipped - its content predates the
        // element system and uses diamond tier.
        for (Element element : Element.getRegistry()) {
            if (element.name().equals("mithril")) {
                continue;
            }
            tag(element.materialBlock().get());
            tag(element.rawBlock().get());
            tagStone(element.stoneBlock().get());
        }

        // Mineral fallback blocks: real registered blocks, need mineability.
        for (Mineral mineral : Mineral.getRegistry()) {
            if (mineral.ownBlock() != null) {
                tagStone(mineral.ownBlock().get());
            }
        }

        // Manually-defined blocks (previously in hand-written tag files under
        // common/src/main/resources; folded in here so datagen is the single
        // source for these tag files).
        for (String name : AXE_BLOCKS) {
            tagByName(name, net.minecraft.tags.BlockTags.MINEABLE_WITH_AXE);
        }
        for (String name : PICKAXE_BLOCKS) {
            tagByName(name, net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE);
        }
        for (String name : DIAMOND_TIER_BLOCKS) {
            tagByName(name, net.minecraft.tags.BlockTags.NEEDS_DIAMOND_TOOL);
        }

        // Fallback: any remaining mod block without a mineable tag becomes
        // pickaxe-mineable (e.g. alchemy_glass, foundry_port_plant).
        // Fluid blocks and instabreak blocks (hardness 0, like vanilla
        // flowers) are excluded, matching vanilla convention.
        for (Block block : BuiltInRegistries.BLOCK) {
            ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
            if (!key.getNamespace().equals(Constants.MOD_ID)
                    || block instanceof LiquidBlock
                    || isInstabreak(block)
                    || tagged.contains(key.getPath())) {
                continue;
            }
            tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
        }
    }

    /** Registry paths tagged during this run (for the fallback sweep). */
    private final java.util.Set<String> tagged = new java.util.HashSet<>();

    /** True if the block has hardness 0 (instabreak, like vanilla flowers). */
    private static boolean isInstabreak(Block block) {
        return block.defaultBlockState().getDestroySpeed(null, null) == 0.0F;
    }

    /** Blocks mined fastest with an axe (non-element blocks only). */
    private static final String[] AXE_BLOCKS = {
            "alchemy_table", "alchemy_port", "alchemy_block"
    };

    /** Blocks mined with a pickaxe (non-element blocks + the mithril set). */
    private static final String[] PICKAXE_BLOCKS = {
            "alchemy_table", "alchemy_port", "alchemy_block",
            "raw_mithril_block", "mithril_block",
            "mithril_ore", "deepslate_mithril_ore",
            "foundry", "foundry_bricks", "foundry_port"
    };

    /** Blocks requiring at least a diamond tool (mithril content). */
    private static final String[] DIAMOND_TIER_BLOCKS = {
            "raw_mithril_block", "mithril_block", "mithrilite",
            "alchemy_table", "alchemy_block", "alchemy_port",
            "mithril_ore", "deepslate_mithril_ore"
    };

    private void tag(Block block) {
        if (block == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks already have tags.
            return;
        }
        if (!tagged.add(key.getPath())) {
            // Shared stone blocks (e.g. halite for sodium and chlorine) or
            // any other block already tagged.
            return;
        }
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
        tag(net.minecraft.tags.BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
    }

    private void tagStone(Block block) {
        if (block == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks already have tags.
            return;
        }
        if (!tagged.add(key.getPath())) {
            // Shared stone blocks (e.g. halite for sodium and chlorine).
            return;
        }
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
        tag(net.minecraft.tags.BlockTags.NEEDS_STONE_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
    }

    /** Tags a mod block by registry path, if it exists in the registry. */
    private void tagByName(String path, net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> tagKey) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
        BuiltInRegistries.BLOCK.getResourceKey(BuiltInRegistries.BLOCK.get(id))
                .ifPresent(key -> {
                    tag(tagKey).add(key);
                    if (!tagKey.location().getPath().startsWith("needs_")) {
                        tagged.add(path);
                    }
                });
    }
}
