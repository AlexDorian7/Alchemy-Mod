package studios.versel.alchemy.datagen.neoforge;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import studios.versel.alchemy.Constants;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;

/**
 * English language generation for {@code assets/alchemy/lang/en_us.json}.
 *
 * <p>Entries that were previously hand-maintained live in
 * {@link #MANUAL_ENTRIES} (moved over from the old hand-written lang file -
 * it can be deleted once datagen has run). Everything else the mod
 * registers (the auto-registered element blocks/items, molten fluids, ...)
 * gets a generated display name derived from its registry key, but manual
 * entries always win so special names like "Alchemy Casing" survive.</p>
 */
public final class ModLanguageProvider implements DataProvider {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    /** Keys taken from the old hand-written lang file. */
    private static final Map<String, String> MANUAL_ENTRIES = new LinkedHashMap<>() {{
        put("itemGroup.alchemy", "Alchemy");
        put("itemGroup.alchemy_fluids", "Alchemy Fluids");
        put("itemGroup.alchemy_elements", "Alchemy Elements");
        put("itemGroup.alchemy_minerals", "Alchemy Minerals");
        put("block.alchemy.alchemy_table", "Alchemy Table");
        put("block.alchemy.alchemy_block", "Alchemy Casing");
        put("block.alchemy.alchemy_glass", "Alchemy Casing Glass");
        put("block.alchemy.alchemy_port", "Alchemy Table Port");
        put("block.alchemy.foundry", "Foundry");
        put("block.alchemy.foundry_bricks", "Foundry Bricks");
        put("block.alchemy.foundry_port", "Foundry Port");
//        put("block.alchemy.raw_mithril_block", "Block of Raw Mithril");
        put("block.alchemy.mithril_ore", "Mithril Ore");
        put("block.alchemy.deepslate_mithril_ore", "Deepslate Mithril Ore");
//        put("item.alchemy.raw_mithril", "Raw Mithril");
//        put("item.alchemy.mithril_ingot", "Mithril Ingot");
        put("block.alchemy.liquid_starlight", "Liquid Starlight");
        put("fluid.alchemy.liquid_starlight", "Liquid Starlight");
        put("item.alchemy.liquid_starlight_bucket", "Bucket of Liquid Starlight");
    }};

    private final PackOutput output;

    public ModLanguageProvider(PackOutput output) {
        this.output = output;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        // Generated entries first; manual entries then overwrite any key the
        // sweep would have auto-named differently.
        Map<String, String> entries = new TreeMap<>();
        generateFromRegistries(entries);
        entries.putAll(MANUAL_ENTRIES);

        JsonObject json = new JsonObject();
        entries.forEach(json::addProperty);

        byte[] bytes = GSON.toJson(json).concat("\n").getBytes(StandardCharsets.UTF_8);
        Path target = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                .resolve(Constants.MOD_ID)
                .resolve("lang")
                .resolve("en_us.json");
        return CompletableFuture.runAsync(() -> {
            try {
                cache.writeIfNeeded(target, bytes,
                        com.google.common.hash.Hashing.sha1().hashBytes(bytes));
            } catch (Exception e) {
                throw new RuntimeException("Failed to generate lang file", e);
            }
        });
    }

    /**
     * Generates display names for every block/item the mod owns, based on
     * its registry key. Vanilla/Create content (different namespace) is
     * skipped, and keys already present in {@code entries} are left alone.
     */
    private void generateFromRegistries(Map<String, String> entries) {
        for (Block block : BuiltInRegistries.BLOCK) {
            ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
            if (!key.getNamespace().equals(Constants.MOD_ID)) {
                continue;
            }
            add(entries, "block." + Constants.MOD_ID + "." + key.getPath());
            // Fluid display names (Architectury uses fluid.<modid>.<path>)
            // parallel the still-fluid block names.
            if (key.getPath().startsWith("molten_") || key.getPath().startsWith("liquid_")) {
                add(entries, "fluid." + Constants.MOD_ID + "." + key.getPath());
            }
        }
        for (Item item : BuiltInRegistries.ITEM) {
            ResourceLocation key = BuiltInRegistries.ITEM.getKey(item);
            if (!key.getNamespace().equals(Constants.MOD_ID)) {
                continue;
            }
            add(entries, "item." + Constants.MOD_ID + "." + key.getPath());
        }
    }

    private void add(Map<String, String> entries, String key) {
        if (entries.containsKey(key)) {
            return;
        }
        entries.put(key, displayName(key));
    }

    /** Derives a display name from a translation key like {@code block.alchemy.raw_lithium_block}. */
    private static String displayName(String key) {
        String[] parts = key.split("\\.");
        String modId = Constants.MOD_ID;
        if (parts.length == 3 && parts[0].startsWith("block") && parts[1].equals(modId)) {
            return displayNameForBlockPath(parts[2]);
        }
        if (parts.length == 3 && parts[0].startsWith("item") && parts[1].equals(modId)) {
            return displayNameForItemPath(parts[2]);
        }
        // itemGroup.alchemy etc.
        return titleCase(parts[parts.length - 1]);
    }

    private static String displayNameForBlockPath(String path) {
        if (path.startsWith("raw_") && path.endsWith("_block")) {
            return "Block of Raw " + capitalize(path.substring(4, path.length() - "_block".length()));
        }
        if (path.endsWith("_block")) {
            return "Block of " + capitalize(path.substring(0, path.length() - "_block".length()));
        }
        if (path.startsWith("molten_")) {
            return "Molten " + capitalize(path.substring("molten_".length()));
        }
        // Stone blocks (real mineral names like "spodumene", or "<name>ite")
        // and anything else: readable title case.
        return titleCase(path);
    }

    private static String displayNameForItemPath(String path) {
        if (path.startsWith("molten_") && path.endsWith("_bucket")) {
            return "Bucket of Molten " + capitalize(
                    path.substring("molten_".length(), path.length() - "_bucket".length()));
        }
        if (path.endsWith("_bucket")) {
            return "Bucket of " + titleCase(
                    path.substring(0, path.length() - "_bucket".length()));
        }
        if (path.startsWith("raw_")) {
            return "Raw " + capitalize(path.substring(4));
        }
        if (path.endsWith("_ingot")) {
            return capitalize(path.substring(0, path.length() - "_ingot".length())) + " Ingot";
        }
        return titleCase(path);
    }

    /** Capitalizes a single word (element or mineral name): "lithium" -> "Lithium". */
    private static String capitalize(String word) {
        if (word.isEmpty()) {
            return word;
        }
        return Character.toUpperCase(word.charAt(0)) + word.substring(1);
    }

    /** Title-cases underscores: "deepslate_mithril_ore" -> "Deepslate Mithril Ore". */
    private static String titleCase(String path) {
        String[] words = path.split("_");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(capitalize(word));
            }
        }
        return sb.toString();
    }

    @Override
    public String getName() {
        return "Languages: " + Constants.MOD_ID;
    }
}
