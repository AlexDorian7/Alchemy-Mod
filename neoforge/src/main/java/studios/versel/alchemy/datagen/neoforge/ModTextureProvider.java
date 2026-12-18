package studios.versel.alchemy.datagen.neoforge;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.element.Element;
import studios.versel.alchemy.element.Mineral;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.function.Supplier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

/**
 * Element texture generation.
 *
 * <p>Material blocks ({@code <name>_block}) pick one of the four
 * {@code material_block_template_<1-4>} textures deterministically (seeded by
 * the element's registry name) and multiply it by the element's CPK color, so
 * the shading stays intact while every element gets its own hue. Textures
 * that already exist as real resources in
 * {@code common/src/main/resources} always win (they shadow the generated
 * ones on the resource path), so dropping in hand-drawn art is as simple as
 * adding the PNG there.</p>
 *
 * <p>Regenerated files are only written once; later runs skip them, so this
 * does not add to the HashCache work after the first run.</p>
 */
public class ModTextureProvider implements DataProvider {

    /** Base grayscale templates, indexed as material_block_template_<n + 1>. */
    private static final String[] MATERIAL_TEMPLATES = {
            "material_block_template_1",
            "material_block_template_2",
            "material_block_template_3",
            "material_block_template_4"
    };

    private static final String[] MATERIAL_STONE_TEMPLATES = {
            "material_stone_template_1",
            "material_stone_template_2",
            "material_stone_template_3",
            "material_stone_template_4"
    };

    private final PackOutput output;
    private final ExistingFileHelper existingFileHelper;
    /**
     * Fallback: {@code common/src/main/resources}, derived from the data
     * run's {@code --output} by walking up to {@code common/src}. Only used
     * if the ExistingFileHelper does not have the template.
     */
    private final Path mainResources;

    public ModTextureProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        this.output = output;
        this.existingFileHelper = existingFileHelper;
        Path generated = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK);
        // getOutputFolder(RESOURCE_PACK) = <output>/assets, e.g.
        // common/src/generated/resources/assets. Walk up: assets ->
        // resources -> generated -> (common/src) to reach main/resources.
        this.mainResources = generated.getParent().getParent().getParent()
                .resolve("main").resolve("resources");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        return CompletableFuture.runAsync(() -> generateAll(cache));
    }

    private void generateAll(CachedOutput cache) {
        // Mineral fallback blocks first: tinted template with the mineral's
        // natural color. Several elements can share one stone, so the mineral
        // owns its texture - the element loop below then skips it.
        for (Mineral mineral : Mineral.getRegistry()) {
            mineralBlockTexture(cache, mineral, mineral.color());
        }

        for (Element element : Element.getRegistry()) {
            int color = element.color();
            // Raw content uses the oxidized color (rust for iron, green for
            // copper); material content uses the base CPK color.
            int oxidizedColor = element.properties().oxidizedColorOr(color);

            materialBlockTexture(cache, element, color);
            rawBlockTexture(cache, element, color, oxidizedColor);
            blockTexture(cache, element.stoneBlock().get(), oxidizedColor);

            ingotTexture(cache, element.ingot().get(), color);
            rawItemTexture(cache, element.rawItem().get(), color, oxidizedColor);
        }
    }

    /** Material blocks: tinted template chosen deterministically per element. */
    private void materialBlockTexture(CachedOutput cache, Element element, int color) {
        Block block = element.materialBlock().get();
        if (block == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks have real textures already.
            return;
        }
        String template = MATERIAL_TEMPLATES[Math.abs(deterministicSeed(element.name())) % MATERIAL_TEMPLATES.length];
        writeTintedTemplate(cache, "block", key.getPath(), template, color);
    }

    /** mineral blocks: tinted template chosen deterministically per element. */
    private void mineralBlockTexture(CachedOutput cache, Mineral mineral, int color) {
        Supplier<Block> ownBlock = mineral.ownBlock();
        if (ownBlock == null) {
            // Mineral resolved to a vanilla/Create block - no fallback block to texture.
            return;
        }
        Block block = ownBlock.get();
        if (block == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks have real textures already.
            return;
        }
        String template = MATERIAL_STONE_TEMPLATES[Math.abs(deterministicSeed(mineral.name())) % MATERIAL_STONE_TEMPLATES.length];
        writeTintedTemplate(cache, "block", key.getPath(), template, color);
    }

    /** Deterministic, well-spread hash for template selection. */
    private static int deterministicSeed(String name) {
        int h = 0x811C9DC5; // FNV-1a offset basis
        for (int i = 0; i < name.length(); i++) {
            h ^= name.charAt(i);
            h *= 0x01000193; // FNV-1a prime
        }
        return h;
    }

    /**
     * Raw blocks: same three-layer composite as raw items, but with the
     * block-sized {@code raw_block_template_<1-3>} templates. Layer 1 (base
     * chunk) gets the element color, layer 3 gets the oxidized color, and
     * layer 2 (the in-between shading) gets a 50/50 mix of the two.
     */
    private void rawBlockTexture(CachedOutput cache, Element element, int color, int oxidizedColor) {
        Block block = element.rawBlock().get();
        if (block == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks have real textures already.
            return;
        }
        String relative = Constants.MOD_ID + "/textures/block/" + key.getPath() + ".png";
        Path target = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve(relative);
        try {
            if (Files.exists(mainResources.resolve("assets").resolve(relative)) || Files.exists(target)) {
                return;
            }

            BufferedImage layer1 = tintImage(loadTemplate("block", "raw_block_template_1"), color);
            BufferedImage layer2 = tintImage(loadTemplate("block", "raw_block_template_2"), mixColors(color, oxidizedColor, 0.5F));
            BufferedImage layer3 = tintImage(loadTemplate("block", "raw_block_template_3"), oxidizedColor);

            BufferedImage result = layer1;
            result = composite(result, layer2);
            result = composite(result, layer3);

            writePng(cache, target, result, relative);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate texture " + relative, e);
        }
    }

    private void blockTexture(CachedOutput cache, Block block, int color) {
        if (block == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create blocks have real textures already.
            return;
        }
        writeFlatTexture(cache, "block", key.getPath(), color);
    }

    private void itemTexture(CachedOutput cache, net.minecraft.world.item.Item item, int color) {
        if (item == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(item);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create items have real textures already.
            return;
        }
        writeFlatTexture(cache, "item", key.getPath(), color);
    }

    /** Ingots: recolored ingot template. */
    private void ingotTexture(CachedOutput cache, net.minecraft.world.item.Item item, int color) {
        if (item == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(item);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create items have real textures already.
            return;
        }
        writeTintedTemplate(cache, "item", key.getPath(), "ingot_template", color);
    }

    /**
     * Raw items: three tinted template layers stacked. Layer 1 (base chunk)
     * gets the element color, layer 3 gets the oxidized color, and layer 2
     * (the in-between shading) gets a 50/50 mix of the two.
     */
    private void rawItemTexture(CachedOutput cache, net.minecraft.world.item.Item item, int color, int oxidizedColor) {
        if (item == null) {
            return;
        }
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(item);
        if (!key.getNamespace().equals(Constants.MOD_ID)) {
            // Vanilla/Create items have real textures already.
            return;
        }
        String relative = Constants.MOD_ID + "/textures/item/" + key.getPath() + ".png";
        Path target = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve(relative);
        try {
            if (Files.exists(mainResources.resolve("assets").resolve(relative)) || Files.exists(target)) {
                return;
            }

            BufferedImage layer1 = tintImage(loadTemplate("item", "raw_template_1"), color);
            BufferedImage layer2 = tintImage(loadTemplate("item", "raw_template_2"), mixColors(color, oxidizedColor, 0.5F));
            BufferedImage layer3 = tintImage(loadTemplate("item", "raw_template_3"), oxidizedColor);

            BufferedImage result = layer1;
            result = composite(result, layer2);
            result = composite(result, layer3);

            writePng(cache, target, result, relative);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate texture " + relative, e);
        }
    }

    /** 50/50-ish linear mix of two RGB colors (t = 0 gives a, t = 1 gives b). */
    private static int mixColors(int a, int b, float t) {
        int r = (int) (((a >> 16) & 0xFF) * (1 - t) + ((b >> 16) & 0xFF) * t);
        int g = (int) (((a >> 8) & 0xFF) * (1 - t) + ((b >> 8) & 0xFF) * t);
        int bl = (int) ((a & 0xFF) * (1 - t) + (b & 0xFF) * t);
        return 0xFF000000 | (Math.min(255, r) << 16) | (Math.min(255, g) << 8) | Math.min(255, bl);
    }

    /** Multiplies every pixel of a grayscale template by the given color. */
    private static BufferedImage tintImage(BufferedImage template, int color) {
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;

        int size = template.getWidth();
        BufferedImage result = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                int pixel = template.getRGB(x, y);
                int a = (pixel >>> 24) & 0xFF;
                if (a == 0) {
                    result.setRGB(x, y, 0);
                    continue;
                }
                // Multiply: shade channel (0-255) / 255 * color channel.
                int sr = ((pixel >> 16) & 0xFF) * r / 255;
                int sg = ((pixel >> 8) & 0xFF) * g / 255;
                int sb = (pixel & 0xFF) * b / 255;
                result.setRGB(x, y, (a << 24) | (sr << 16) | (sg << 8) | sb);
            }
        }
        return result;
    }

    /** Alpha-composites an overlay onto a base image (src-over). */
    private static BufferedImage composite(BufferedImage base, BufferedImage overlay) {
        int size = base.getWidth();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                int src = overlay.getRGB(x, y);
                int srcA = (src >>> 24) & 0xFF;
                if (srcA == 0) {
                    continue;
                }
                if (srcA == 0xFF) {
                    base.setRGB(x, y, src);
                    continue;
                }
                int dst = base.getRGB(x, y);
                int dstA = (dst >>> 24) & 0xFF;
                float sA = srcA / 255.0F;
                float dA = dstA / 255.0F;
                float outA = sA + dA * (1 - sA);
                if (outA == 0) {
                    base.setRGB(x, y, 0);
                    continue;
                }
                int r = Math.round((((src >> 16) & 0xFF) * sA + ((dst >> 16) & 0xFF) * dA * (1 - sA)) / outA);
                int g = Math.round((((src >> 8) & 0xFF) * sA + ((dst >> 8) & 0xFF) * dA * (1 - sA)) / outA);
                int b = Math.round(((src & 0xFF) * sA + (dst & 0xFF) * dA * (1 - sA)) / outA);
                base.setRGB(x, y, (Math.round(outA * 255) << 24) | (r << 16) | (g << 8) | b);
            }
        }
        return base;
    }

    /**
     * Loads a template texture from main resources, multiplies every pixel by
     * the given color and writes it as the target texture. Template
     * grayscale shading is preserved (the templates are white/gray, so
     * multiply = per-channel tint).
     */
    private void writeTintedTemplate(CachedOutput cache, String subDir, String name, String templateName, int color) {
        String relative = Constants.MOD_ID + "/textures/" + subDir + "/" + name + ".png";
        Path target = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve(relative);
        try {
            if (Files.exists(mainResources.resolve("assets").resolve(relative)) || Files.exists(target)) {
                // Real texture in main resources, or generated in an earlier
                // run - nothing to do.
                return;
            }
            BufferedImage template = loadTemplate(subDir, templateName);
            if (template == null) {
                throw new IllegalStateException("Missing template texture: " + templateName
                        + " (looked in ExistingFileHelper and " + mainResources + ")");
            }

            BufferedImage result = tintImage(template, color);

            writePng(cache, target, result, relative);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate texture " + relative, e);
        }
    }

    /**
     * Loads a template texture through the ExistingFileHelper (which knows
     * the {@code --existing common/src/main/resources} resource pack from the
     * run arguments), falling back to a direct file read.
     */
    private BufferedImage loadTemplate(String directory, String templateName) throws Exception {
        ResourceLocation loc = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "textures/" + directory + "/" + templateName + ".png");
        try {
            var resource = existingFileHelper.getResource(loc, net.minecraft.server.packs.PackType.CLIENT_RESOURCES);
            if (resource != null) {
                try (var in = resource.open()) {
                    return ImageIO.read(in);
                }
            }
        } catch (Exception ignored) {
            // Fall through to the file system.
        }
        return ImageIO.read(mainResources.resolve("assets/" + Constants.MOD_ID + "/textures/" + directory + "/" + templateName + ".png").toFile());
    }

    /** Placeholder flat fill in the given color (raw items, ingots, ...). */
    private void writeFlatTexture(CachedOutput cache, String subDir, String name, int color) {
        String relative = Constants.MOD_ID + "/textures/" + subDir + "/" + name + ".png";
        Path target = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve(relative);
        Path existing = mainResources.resolve("assets").resolve(relative);
        try {
            if (Files.exists(existing) || Files.exists(target)) {
                // Real texture in main resources, or placeholder from an
                // earlier run - nothing to do.
                return;
            }
            BufferedImage image = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            int rgb = 0xFF000000 | (color & 0xFFFFFF);
            for (int x = 0; x < 16; x++) {
                for (int y = 0; y < 16; y++) {
                    image.setRGB(x, y, rgb);
                }
            }
            writePng(cache, target, image, relative);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate texture " + relative, e);
        }
    }

    /**
     * Writes the PNG through the HashCache so it is tracked as a generated
     * file - writing directly to disk instead would get the file deleted by
     * the cache's end-of-run stale purge.
     */
    private void writePng(CachedOutput cache, Path target, BufferedImage image, String relative) {
        try {
            java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
            ImageIO.write(image, "png", buffer);
            byte[] bytes = buffer.toByteArray();
            Files.createDirectories(target.getParent());
            cache.writeIfNeeded(target, bytes,
                    com.google.common.hash.Hashing.sha1().hashBytes(bytes));
        } catch (Exception e) {
            throw new RuntimeException("Failed to save texture " + relative, e);
        }
    }

    @Override
    public String getName() {
        return "Alchemy: element textures";
    }
}
