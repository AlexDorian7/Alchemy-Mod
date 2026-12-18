package studios.versel.alchemy.datagen.neoforge;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import studios.versel.alchemy.Constants;

/**
 * Entry point for NeoForge data generation. Run with {@code ./gradlew :neoforge:runData}.
 * Output goes to {@code neoforge/src/generated/resources} (merged into the mod resources).
 *
 * <p>All providers are currently empty scaffolding - fill in the generation methods
 * as models, recipes, loot tables and tags are needed.</p>
 */
@EventBusSubscriber(modid = Constants.MOD_ID)
public final class AlchemyDataGenerators {

    private AlchemyDataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var output = generator.getPackOutput();
        var lookup = event.getLookupProvider();
        var existing = event.getExistingFileHelper();

        // Server data.
        var blockTags = new ModBlockTagsProvider(output, lookup, existing);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new ModItemTagsProvider(output, lookup, existing));
        generator.addProvider(event.includeServer(), new ModLootTableProvider(output, lookup));
        generator.addProvider(event.includeServer(), new ModRecipeProvider(output, lookup));

        // Client data.
        generator.addProvider(event.includeClient(), new ModLanguageProvider(output));
        generator.addProvider(event.includeClient(), new ModTextureProvider(output, existing));
        generator.addProvider(event.includeClient(), new ModBlockStateProvider(output, existing));
        generator.addProvider(event.includeClient(), new ModItemModelProvider(output, existing));
    }
}
