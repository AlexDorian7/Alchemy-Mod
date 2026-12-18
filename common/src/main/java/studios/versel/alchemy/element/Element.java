package studios.versel.alchemy.element;

import dev.architectury.registry.registries.RegistrySupplier;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.fluid.MoltenFluidEntries;
import studios.versel.alchemy.fluid.MoltenFluidEntry;
import studios.versel.alchemy.fluid.MoltenFluidEntrySettings;
import studios.versel.alchemy.item.ModItems;

public final class Element {
   private static final ArrayList<Element> registry = new ArrayList<>();
   @Nullable
   private static volatile List<Element> sortedRegistry;
   private final String name;
   private final int atomicNumber;
   private final int color;
   private final Element.Properties properties;
   private final Mineral mineral;
   private final Supplier<Block> materialBlock;
   private final Supplier<Block> rawBlock;
   private final Supplier<Block> stoneBlock;
   private final Supplier<BlockItem> materialBlockItem;
   private final Supplier<BlockItem> rawBlockItem;
   private final Supplier<BlockItem> stoneBlockItem;
   private final Supplier<Item> ingot;
   private final Supplier<Item> rawItem;
   private final MoltenFluidEntry moltenFluid;
   private static final MapColor[] ALL_MAP_COLORS = Arrays.stream(MapColor.class.getFields())
      .filter(f -> Modifier.isStatic(f.getModifiers()) && f.getType() == MapColor.class)
      .map(f -> {
         try {
            return (MapColor)f.get(null);
         } catch (IllegalAccessException var2) {
            return null;
         }
      })
      .filter(Objects::nonNull)
      .distinct()
      .toArray(MapColor[]::new);

   static Element register(String name, int atomicNumber, int color) {
      return register(name, atomicNumber, color, Element.Existing.NONE, Element.Properties.DEFAULTS);
   }

   static Element register(String name, int atomicNumber, int color, Element.Existing existing) {
      return register(name, atomicNumber, color, existing, Element.Properties.DEFAULTS);
   }

   static Element register(String name, int atomicNumber, int color, Element.Properties properties) {
      return register(name, atomicNumber, color, Element.Existing.NONE, properties);
   }

   static Element register(String name, int atomicNumber, int color, Element.Existing existing, Element.Properties properties) {
      Element element = new Element(name, atomicNumber, color, existing, properties);
      registry.add(element);
      sortedRegistry = null;
      return element;
   }

   public static List<Element> getRegistry() {
      List<Element> sorted = sortedRegistry;
      if (sorted == null) {
         sorted = registry.stream().sorted(Comparator.comparingInt(Element::atomicNumber)).toList();
         sortedRegistry = sorted;
      }

      return sorted;
   }

   private Element(String name, int atomicNumber, int color, Element.Existing existing, Element.Properties properties) {
      this.name = name;
      this.atomicNumber = atomicNumber;
      this.color = color;
      this.properties = properties;
      int oxidizedColor = properties.oxidizedColorOr(color);
      this.materialBlock = orRegister(
         existing.materialBlock(),
         () -> registerStorageBlock(name + "_block", properties.materialHardness(), properties.materialBlastResistance(), color, SoundType.METAL)
      );
      this.rawBlock = orRegister(
         existing.rawBlock(),
         () -> registerStorageBlock("raw_" + name + "_block", properties.rawHardness(), properties.rawBlastResistance(), oxidizedColor, SoundType.METAL)
      );
      this.mineral = Minerals.byName(properties.stoneNameOr(name));
      this.stoneBlock = this.mineral.block().orElseThrow();
      this.materialBlockItem = () -> (BlockItem)Item.byBlock(this.materialBlock.get());
      this.rawBlockItem = () -> (BlockItem)Item.byBlock(this.rawBlock.get());
      this.stoneBlockItem = () -> (BlockItem)Item.byBlock(this.stoneBlock.get());
      this.ingot = (Supplier<Item>)(existing.ingot() != null ? existing.ingot() : ModItems.<Item>item(name + "_ingot", Item::new));
      this.rawItem = (Supplier<Item>)(existing.rawItem() != null ? existing.rawItem() : ModItems.<Item>item("raw_" + name, Item::new));
      MoltenFluidEntry entry = existing.moltenFluid() != null ? existing.moltenFluid() : MoltenFluidEntries.ENTRIES.get(name);
      if (entry == null) {
         entry = new MoltenFluidEntry(
            new MoltenFluidEntrySettings.Builder().setName(name).setColor(color).setSolidBlock(this.rawBlock).setFlowingBlock(this.stoneBlock).build()
         );
         MoltenFluidEntries.ENTRIES.put(name, entry);
      }

      this.moltenFluid = entry;
   }

   private static Supplier<Block> orRegister(@Nullable Supplier<Block> given, Supplier<Supplier<Block>> register) {
      return given != null ? given : register.get();
   }

   public String name() {
      return this.name;
   }

   public int atomicNumber() {
      return this.atomicNumber;
   }

   public int color() {
      return this.color;
   }

   public Element.Properties properties() {
      return this.properties;
   }

   public Supplier<Block> materialBlock() {
      return this.materialBlock;
   }

   public Supplier<Block> rawBlock() {
      return this.rawBlock;
   }

   public Mineral mineral() {
      return this.mineral;
   }

   public Supplier<Block> stoneBlock() {
      return this.stoneBlock;
   }

   public Supplier<BlockItem> materialBlockItem() {
      return this.materialBlockItem;
   }

   public Supplier<BlockItem> rawBlockItem() {
      return this.rawBlockItem;
   }

   public Supplier<BlockItem> stoneBlockItem() {
      return this.stoneBlockItem;
   }

   public Supplier<Item> ingot() {
      return this.ingot;
   }

   public Supplier<Item> rawItem() {
      return this.rawItem;
   }

   public MoltenFluidEntry moltenFluid() {
      return this.moltenFluid;
   }

   private static Supplier<Block> registerStorageBlock(String blockName, float hardness, float blastResistance, int mapColorRgb, SoundType sound) {
      RegistrySupplier<Block> block = ModBlocks.BLOCKS
         .register(
            blockName,
            () -> new Block(
               net.minecraft.world.level.block.state.BlockBehaviour.Properties.of()
                  .mapColor(nearestMapColor(mapColorRgb & 16777215))
                  .instrument(NoteBlockInstrument.BASEDRUM)
                  .requiresCorrectToolForDrops()
                  .sound(sound)
                  .strength(hardness, blastResistance)
            )
         );
      ModItems.item(blockName, ModItems.blockItem(block));
      return block;
   }

   private static MapColor nearestMapColor(int rgb) {
      MapColor best = MapColor.METAL;
      int bestDistance = Integer.MAX_VALUE;

      for (MapColor candidate : ALL_MAP_COLORS) {
         int c = candidate.col;
         int dr = (c >> 16 & 0xFF) - (rgb >> 16 & 0xFF);
         int dg = (c >> 8 & 0xFF) - (rgb >> 8 & 0xFF);
         int db = (c & 0xFF) - (rgb & 0xFF);
         int distance = dr * dr + dg * dg + db * db;
         if (distance < bestDistance) {
            bestDistance = distance;
            best = candidate;
         }
      }

      return best;
   }

   @Override
   public boolean equals(Object obj) {
      return obj instanceof Element other && other.name.equals(this.name);
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }

   @Override
   public String toString() {
      return "Element[" + this.name + "]";
   }

   public record Existing(
      @Nullable Supplier<Block> materialBlock,
      @Nullable Supplier<Block> rawBlock,
      @Nullable Supplier<Item> ingot,
      @Nullable Supplier<Item> rawItem,
      @Nullable MoltenFluidEntry moltenFluid
   ) {
      public static final Element.Existing NONE = new Element.Existing(null, null, null, null, null);
   }

   public record Properties(
      float materialHardness,
      float materialBlastResistance,
      float rawHardness,
      float rawBlastResistance,
      float stoneHardness,
      float stoneBlastResistance,
      int oxidizedColor,
      @Nullable String stoneName
   ) {
      public static final Element.Properties DEFAULTS = new Element.Properties(5.0F, 6.0F, 5.0F, 6.0F, 1.5F, 6.0F, -1, null);

      public int oxidizedColorOr(int baseColor) {
         return this.oxidizedColor == -1 ? baseColor : this.oxidizedColor;
      }

      public String stoneNameOr(String elementName) {
         return this.stoneName == null ? elementName + "ite" : this.stoneName;
      }

      public Element.Properties stone(String stoneName) {
         return new Element.Properties(
            this.materialHardness,
            this.materialBlastResistance,
            this.rawHardness,
            this.rawBlastResistance,
            this.stoneHardness,
            this.stoneBlastResistance,
            this.oxidizedColor,
            stoneName
         );
      }
   }
}
