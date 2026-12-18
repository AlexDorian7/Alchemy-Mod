package studios.versel.alchemy.datagen.neoforge;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.element.Element;
import studios.versel.alchemy.element.Mineral;

/**
 * Block state + block model generation.
 *
 * <p>Every auto-registered element block ({@code <name>_block},
 * {@code raw_<name>_block}, {@code <name>_stone}) gets a simple cube-all block
 * state and model referencing {@code alchemy:block/<registry_name>}. Vanilla
 * blocks (iron, copper, gold, coal) and Create blocks (crimsite, veridium,
 * ochrum) are skipped since they already have states.</p>
 *
 * <p>Most element textures do not exist yet, so they are pre-tracked in the
 * {@link ExistingFileHelper} to satisfy texture validation; drop a
 * {@code <registry_name>.png} into {@code assets/alchemy/textures/block/} to
 * replace the tracked placeholder.</p>
 */
public class ModBlockStateProvider extends BlockStateProvider {

    private static final ExistingFileHelper.ResourceType TEXTURES =
            new ExistingFileHelper.ResourceType(PackType.CLIENT_RESOURCES, ".png", "textures");

    private final ExistingFileHelper fileHelper;

    /** Blocks already given a state (shared stones appear per element). */
    private final java.util.Set<Block> generatedBlocks = new java.util.HashSet<>();

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Constants.MOD_ID, existingFileHelper);
        this.fileHelper = existingFileHelper;
    }

    @Override
    protected void registerStatesAndModels() {
        for (Element element : Element.getRegistry()) {
            generateSimpleBlock(element.materialBlock().get());
            generateSimpleBlock(element.rawBlock().get());
            generateSimpleBlock(element.stoneBlock() == null ? null : element.stoneBlock().get());
        }

        // Mineral fallback blocks: real registered blocks, need states/models.
        for (Mineral mineral : Mineral.getRegistry()) {
            if (mineral.ownBlock() != null) {
                generateSimpleBlock(mineral.ownBlock().get());
            }
        }
    }

    private void generateSimpleBlock(Block block) {
        if (block == null || !generatedBlocks.add(block)) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks already have block states.
            return;
        }
        String path = key.getPath();
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "block/" + path);
        // Textures for most element blocks are not drawn yet; pre-track so
        // ExistingFileHelper validation does not abort datagen.
        fileHelper.trackGenerated(texture, TEXTURES);
        simpleBlock(block, models().cubeAll(path, texture));
    }
}
