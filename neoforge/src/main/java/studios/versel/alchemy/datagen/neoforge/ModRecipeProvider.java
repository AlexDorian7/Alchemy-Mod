package studios.versel.alchemy.datagen.neoforge;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.element.Element;

/**
 * Recipe generation.
 *
 * <p>Per element:</p>
 * <ul>
 *     <li>9x {@code <name>_ingot} -> {@code <name>_block} (shaped 3x3).</li>
 *     <li>9x {@code raw_<name>} -> {@code raw_<name>_block} (shaped 3x3).</li>
 *     <li>{@code raw_<name>} -> {@code <name>_ingot} (smelting + blasting).</li>
 * </ul>
 *
 * <p>Given content (vanilla iron/copper/gold, carbon, Create zinc) is skipped:
 * vanilla already provides those recipes, and Create handles zinc.</p>
 */
public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        for (Element element : Element.getRegistry()) {
            Item ingot = element.ingot().get();
            Item rawItem = element.rawItem().get();
            var materialBlock = element.materialBlock().get();
            var rawBlock = element.rawBlock().get();

            if (!isModItem(ingot)) {
                // Vanilla/Create ingots already have storage recipes.
                continue;
            }

            // 9 ingots -> material block.
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, materialBlock)
                    .pattern("XXX")
                    .pattern("XXX")
                    .pattern("XXX")
                    .define('X', Ingredient.of(ingot))
                    .unlockedBy("has_" + element.name() + "_ingot", has(ingot))
                    .save(output);

            // 9 raw items -> raw block.
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, rawBlock)
                    .pattern("XXX")
                    .pattern("XXX")
                    .pattern("XXX")
                    .define('X', Ingredient.of(rawItem))
                    .unlockedBy("has_raw_" + element.name(), has(rawItem))
                    .save(output);

            // Material block -> 9 ingots (shapeless, like vanilla storage blocks).
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ingot, 9)
                    .requires(Ingredient.of(materialBlock))
                    .unlockedBy("has_" + element.name() + "_block", has(materialBlock))
                    .save(output, element.name() + "_block_to_ingots");

            // Raw block -> 9 raw items (shapeless).
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, rawItem, 9)
                    .requires(Ingredient.of(rawBlock))
                    .unlockedBy("has_raw_" + element.name() + "_block", has(rawBlock))
                    .save(output, "raw_" + element.name() + "_block_to_raw_items");

            // Raw item -> ingot, smelting and blasting.
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(rawItem), RecipeCategory.MISC, ingot, 0.1F, 200)
                    .unlockedBy("has_raw_" + element.name(), has(rawItem))
                    .save(output, "smelt_raw_" + element.name());
            SimpleCookingRecipeBuilder.blasting(Ingredient.of(rawItem), RecipeCategory.MISC, ingot, 0.1F, 100)
                    .unlockedBy("has_raw_" + element.name(), has(rawItem))
                    .save(output, "blast_raw_" + element.name());
        }
    }

    private static boolean isModItem(Item item) {
        return BuiltInRegistries.ITEM.getKey(item).getNamespace().equals(Constants.MOD_ID);
    }
}
