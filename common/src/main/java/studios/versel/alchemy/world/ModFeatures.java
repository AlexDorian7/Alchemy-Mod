package studios.versel.alchemy.world;

import dev.architectury.registry.level.biome.BiomeModifications;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class ModFeatures {
   public static final ResourceKey<ConfiguredFeature<?, ?>> MITHRIL_ORE = configuredFeature("mithril_ore");
   public static final ResourceKey<PlacedFeature> MITHRIL_ORE_PLACED = placedFeature("mithril_ore");

   private ModFeatures() {
   }

   public static void init() {
      injectOres();
   }

   private static void injectOres() {
      BiomeModifications.addProperties(
         biomeContext -> biomeContext.hasTag(BiomeTags.IS_OVERWORLD),
         (biomeContext, properties) -> properties.getGenerationProperties().addFeature(Decoration.UNDERGROUND_ORES, MITHRIL_ORE_PLACED)
      );
   }

   private static ResourceLocation id(String path) {
      return ResourceLocation.fromNamespaceAndPath("alchemy", path);
   }

   private static ResourceKey<ConfiguredFeature<?, ?>> configuredFeature(String name) {
      return ResourceKey.create(Registries.CONFIGURED_FEATURE, id(name));
   }

   private static ResourceKey<PlacedFeature> placedFeature(String name) {
      return ResourceKey.create(Registries.PLACED_FEATURE, id(name));
   }
}
