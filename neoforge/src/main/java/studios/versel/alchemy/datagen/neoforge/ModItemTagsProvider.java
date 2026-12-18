package studios.versel.alchemy.datagen.neoforge;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import studios.versel.alchemy.Constants;

/**
 * Item tag generation. Currently empty.
 *
 * <p>There is no dedicated ItemTagsProvider in 1.21.1, so we extend
 * {@link TagsProvider} for the item registry directly. To copy a block tag to
 * its item equivalent, append {@code BlockTags} with the same key.</p>
 */
public class ModItemTagsProvider extends TagsProvider<Item> {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, Registries.ITEM, lookupProvider, Constants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // TODO: register item tags.
    }
}
