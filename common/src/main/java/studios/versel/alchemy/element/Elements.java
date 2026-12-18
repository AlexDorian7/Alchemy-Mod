package studios.versel.alchemy.element;

import dev.architectury.platform.Platform;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class Elements {
   public static final Element HYDROGEN = el("hydrogen", 1, -985866, p(dull(-985866), 2.0F, 3.0F, 1.5F, 2.0F).stone("ice"));
   public static final Element LITHIUM = el("lithium", 3, -2828068, p(-2040620, 2.0F, 3.0F, 1.5F, 2.0F).stone("spodumene"));
   public static final Element SODIUM = el("sodium", 11, -2564898, p(-2568032, 2.0F, 3.0F, 1.5F, 2.0F).stone("halite"));
   public static final Element POTASSIUM = el("potassium", 19, -4143928, p(-3621728, 2.0F, 3.0F, 1.5F, 2.0F).stone("sylvite"));
   public static final Element RUBIDIUM = el("rubidium", 37, -4933444, p(dull(-4933444), 2.0F, 3.0F, 1.5F, 2.0F).stone("lepidolite"));
   public static final Element CESIUM = el("cesium", 55, -2502743, p(dull(-2502743), 2.0F, 3.0F, 1.5F, 2.0F).stone("pollucite"));
   public static final Element FRANCIUM = el("francium", 87, -5196616, p(dull(-5196616), 2.0F, 3.0F, 1.5F, 2.0F).stone("uraninite"));
   public static final Element BERYLLIUM = el("beryllium", 4, -4670272, p(-6643576, 3.0F, 4.0F, 2.5F, 3.0F).stone("beryl"));
   public static final Element MAGNESIUM = el("magnesium", 12, -3091242, p(-2566968, 3.0F, 4.0F, 2.5F, 3.0F).stone("magnesite"));
   public static final Element CALCIUM = el("calcium", 20, -2828594, p(-2303796, 3.0F, 4.0F, 2.5F, 3.0F).stone("calcite"));
   public static final Element STRONTIUM = el("strontium", 38, -2960706, p(dull(-2960706), 3.0F, 4.0F, 2.5F, 3.0F).stone("celestine"));
   public static final Element BARIUM = el("barium", 56, -3749686, p(dull(-3749686), 3.0F, 4.0F, 2.5F, 3.0F).stone("barite"));
   public static final Element RADIUM = el("radium", 88, -2236190, p(dull(-2236190), 3.0F, 4.0F, 2.5F, 3.0F).stone("uraninite"));
   public static final Element SCANDIUM = el("scandium", 21, -3880756, p(dull(-3880756)).stone("thortveitite"));
   public static final Element TITANIUM = el("titanium", 22, -6446167, p(-9801088, 6.0F, 8.0F, 5.0F, 7.0F).stone("ilmenite"));
   public static final Element VANADIUM = el("vanadium", 23, -5328202, p(-10851750, 6.0F, 8.0F, 5.0F, 7.0F).stone("vanadinite"));
   public static final Element CHROMIUM = el("chromium", 24, -3551791, p(-12686513, 6.0F, 8.0F, 5.0F, 7.0F).stone("chromite"));
   public static final Element MANGANESE = el("manganese", 25, -5196618, p(-10858424, 5.0F, 6.0F, 5.0F, 6.0F).stone("pyrolusite"));
   public static final Element IRON = el(
      "iron",
      26,
      -5196616,
      new Element.Existing(() -> Blocks.IRON_BLOCK, () -> Blocks.RAW_IRON_BLOCK, () -> Items.IRON_INGOT, () -> Items.RAW_IRON, null),
      p(-8697294, 5.0F, 6.0F, 5.0F, 6.0F).stone("crimsite")
   );
   public static final Element COBALT = el("cobalt", 27, -6314320, p(dull(-6314320), 6.0F, 8.0F, 5.0F, 7.0F).stone("cobaltite"));
   public static final Element NICKEL = el("nickel", 28, -4143930, p(-9532822, 5.0F, 6.0F, 5.0F, 6.0F).stone("pentlandite"));
   public static final Element COPPER = el(
      "copper",
      29,
      -3640013,
      new Element.Existing(() -> Blocks.COPPER_BLOCK, () -> Blocks.RAW_COPPER_BLOCK, () -> Items.COPPER_INGOT, () -> Items.RAW_COPPER, null),
      p(-11360126, 4.0F, 6.0F, 4.0F, 6.0F).stone("veridium")
   );
   public static final Element ZINC = el(
      "zinc",
      30,
      -4669756,
      new Element.Existing(createBlock("zinc_block"), createBlock("raw_zinc_block"), createItem("zinc_ingot"), createItem("raw_zinc"), null),
      p(-7694688, 4.0F, 6.0F, 4.0F, 6.0F).stone("asurine")
   );
   public static final Element YTTRIUM = el("yttrium", 39, -3880756, p(dull(-3880756)).stone("xenotime"));
   public static final Element ZIRCONIUM = el("zirconium", 40, -3617586, p(-8748920, 6.0F, 8.0F, 5.0F, 7.0F).stone("zircon"));
   public static final Element NIOBIUM = el("niobium", 41, -5722958, p(-10853776, 6.0F, 8.0F, 5.0F, 7.0F).stone("columbite"));
   public static final Element MOLYBDENUM = el("molybdenum", 42, -5065030, p(-9802122, 6.0F, 8.0F, 5.0F, 7.0F).stone("molybdenite"));
   public static final Element TECHNETIUM = el("technetium", 43, -4933444, p(dull(-4933444)).stone("uraninite"));
   public static final Element RUTHENIUM = el("ruthenium", 44, -4143928, p(dull(-4143928), 7.0F, 10.0F, 6.0F, 9.0F).stone("laurite"));
   public static final Element RHODIUM = el("rhodium", 45, -2959654, p(dull(-2959654), 7.0F, 10.0F, 6.0F, 9.0F).stone("pentlandite"));
   public static final Element PALLADIUM = el("palladium", 46, -3288619, p(dull(-3288619), 6.0F, 8.0F, 5.0F, 7.0F).stone("pentlandite"));
   public static final Element SILVER = el("silver", 47, -2302238, p(-10855842, 3.0F, 6.0F, 3.0F, 6.0F).stone("argentite"));
   public static final Element CADMIUM = el("cadmium", 48, -4274998, p(dull(-4274998), 3.0F, 5.0F, 3.0F, 5.0F).stone("greenockite"));
   public static final Element HAFNIUM = el("hafnium", 72, -4933444, p(dull(-4933444), 6.0F, 8.0F, 5.0F, 7.0F).stone("zircon"));
   public static final Element TANTALUM = el("tantalum", 73, -6511958, p(dull(-6511958), 7.0F, 10.0F, 6.0F, 9.0F).stone("tantalite"));
   public static final Element TUNGSTEN = el("tungsten", 74, -7433576, p(dull(-7433576), 8.0F, 10.0F, 7.0F, 10.0F).stone("wolframite"));
   public static final Element RHENIUM = el("rhenium", 75, -4275514, p(dull(-4275514), 7.0F, 10.0F, 6.0F, 9.0F).stone("molybdenite"));
   public static final Element OSMIUM = el("osmium", 76, -5194556, p(dull(-5194556), 8.0F, 10.0F, 7.0F, 10.0F).stone("osmiridium"));
   public static final Element IRIDIUM = el("iridium", 77, -3880756, p(dull(-3880756), 8.0F, 10.0F, 7.0F, 10.0F).stone("osmiridium"));
   public static final Element PLATINUM = el("platinum", 78, -2828068, p(dull(-2828068), 6.0F, 10.0F, 5.0F, 9.0F).stone("sperrylite"));
   public static final Element GOLD = el(
      "gold",
      79,
      -2838729,
      new Element.Existing(() -> Blocks.GOLD_BLOCK, () -> Blocks.RAW_GOLD_BLOCK, () -> Items.GOLD_INGOT, () -> Items.RAW_GOLD, null),
      p(-3630560, 3.0F, 6.0F, 3.0F, 6.0F).stone("ochrum")
   );
   public static final Element MERCURY = el("mercury", 80, -4143924, p(dull(-4143924), 2.0F, 4.0F, 2.0F, 4.0F).stone("cinnabar"));
   public static final Element LANTHANUM = el("lanthanum", 57, -3485998, p(dull(-3485998)).stone("bastnasite"));
   public static final Element CERIUM = el("cerium", 58, -3617584, p(dull(-3617584)).stone("bastnasite"));
   public static final Element PRASEODYMIUM = el("praseodymium", 59, -3880756, p(dull(-3880756)).stone("bastnasite"));
   public static final Element NEODYMIUM = el("neodymium", 60, -4012342, p(dull(-4012342)).stone("bastnasite"));
   public static final Element PROMETHIUM = el("promethium", 61, -4143928, p(dull(-4143928)).stone("uraninite"));
   public static final Element SAMARIUM = el("samarium", 62, -4275514, p(dull(-4275514)).stone("monazite"));
   public static final Element EUROPIUM = el("europium", 63, -4407100, p(dull(-4407100)).stone("monazite"));
   public static final Element GADOLINIUM = el("gadolinium", 64, -4538172, p(dull(-4538172)).stone("monazite"));
   public static final Element TERBIUM = el("terbium", 65, -4670270, p(dull(-4670270)).stone("xenotime"));
   public static final Element DYSPROSIUM = el("dysprosium", 66, -4801856, p(dull(-4801856)).stone("xenotime"));
   public static final Element HOLMIUM = el("holmium", 67, -4933442, p(dull(-4933442)).stone("xenotime"));
   public static final Element ERBIUM = el("erbium", 68, -5065028, p(dull(-5065028)).stone("xenotime"));
   public static final Element THULIUM = el("thulium", 69, -5196614, p(dull(-5196614)).stone("xenotime"));
   public static final Element YTTERBIUM = el("ytterbium", 70, -5328200, p(dull(-5328200)).stone("xenotime"));
   public static final Element LUTETIUM = el("lutetium", 71, -5459786, p(dull(-5459786)).stone("xenotime"));
   public static final Element ACTINIUM = el("actinium", 89, -3880756, p(dull(-3880756)).stone("uraninite"));
   public static final Element THORIUM = el("thorium", 90, -4670272, p(dull(-4670272), 5.0F, 8.0F, 4.0F, 7.0F).stone("thorianite"));
   public static final Element PROTACTINIUM = el("protactinium", 91, -4933444, p(dull(-4933444)).stone("uraninite"));
   public static final Element URANIUM = el("uranium", 92, -5722960, p(-12957142, 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element NEPTUNIUM = el("neptunium", 93, -5986132, p(dull(-5986132), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element PLUTONIUM = el("plutonium", 94, -6249304, p(dull(-6249304), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element AMERICIUM = el("americium", 95, -6512476, p(dull(-6512476), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element CURIUM = el("curium", 96, -6775648, p(dull(-6775648), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element BERKELIUM = el("berkelium", 97, -7038820, p(dull(-7038820), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element CALIFORNIUM = el("californium", 98, -7301992, p(dull(-7301992), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element EINSTEINIUM = el("einsteinium", 99, -7565164, p(dull(-7565164), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element FERMIUM = el("fermium", 100, -7828336, p(dull(-7828336), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element MENDELEVIUM = el("mendelevium", 101, -8091508, p(dull(-8091508), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element NOBELIUM = el("nobelium", 102, -8354680, p(dull(-8354680), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element LAWRENCIUM = el("lawrencium", 103, -8617852, p(dull(-8617852), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element ALUMINUM = el("aluminum", 13, -3354412, p(-5196616, 4.0F, 6.0F, 4.0F, 6.0F).stone("gibbsite"));
   public static final Element GALLIUM = el("gallium", 31, -4669240, p(dull(-4669240), 3.0F, 4.0F, 3.0F, 4.0F).stone("gibbsite"));
   public static final Element INDIUM = el("indium", 49, -4143412, p(dull(-4143412), 3.0F, 4.0F, 3.0F, 4.0F).stone("indite"));
   public static final Element TIN = el("tin", 50, -4011826, p(-7696752, 2.0F, 3.0F, 2.0F, 3.0F).stone("cassiterite"));
   public static final Element THALLIUM = el("thallium", 81, -4932926, p(dull(-4932926), 3.0F, 4.0F, 3.0F, 4.0F).stone("lorandite"));
   public static final Element LEAD = el("lead", 82, -8748920, p(-11908014, 2.0F, 4.0F, 2.0F, 4.0F).stone("galena"));
   public static final Element BISMUTH = el("bismuth", 83, -3887436, p(dull(-3887436), 3.0F, 4.0F, 3.0F, 4.0F).stone("bismuthinite"));
   public static final Element POLONIUM = el("polonium", 84, -5065030, p(dull(-5065030), 3.0F, 4.0F, 3.0F, 4.0F).stone("uraninite"));
   public static final Element BORON = el("boron", 5, -11912398, p(dull(-11912398)).stone("borax"));
   public static final Element SILICON = el("silicon", 14, -9802126, p(dull(-9802126)).stone("quartz"));
   public static final Element GERMANIUM = el("germanium", 32, -7565164, p(dull(-7565164)).stone("germanite"));
   public static final Element ARSENIC = el("arsenic", 33, -9144196, p(dull(-9144196), 3.0F, 4.0F, 3.0F, 4.0F).stone("arsenopyrite"));
   public static final Element ANTIMONY = el("antimony", 51, -6512476, p(dull(-6512476), 3.0F, 4.0F, 3.0F, 4.0F).stone("stibnite"));
   public static final Element TELLURIUM = el("tellurium", 52, -5328202, p(dull(-5328202), 3.0F, 4.0F, 3.0F, 4.0F).stone("calaverite"));
   public static final Element HELIUM = el("helium", 2, -1379596, p(dull(-1379596), 2.0F, 3.0F, 2.0F, 3.0F).stone("uraninite"));
   public static final Element CARBON = el(
      "carbon",
      6,
      -13750738,
      new Element.Existing(() -> Blocks.COAL_BLOCK, null, () -> Items.COAL, () -> Items.CHARCOAL, null),
      p(-14013910, 2.0F, 3.0F, 2.0F, 3.0F).stone("graphite")
   );
   public static final Element NITROGEN = el("nitrogen", 7, -1774866, p(dull(-1774866), 2.0F, 3.0F, 2.0F, 3.0F).stone("niter"));
   public static final Element OXYGEN = el("oxygen", 8, -2299664, p(dull(-2299664), 2.0F, 3.0F, 2.0F, 3.0F).stone("quartz"));
   public static final Element FLUORINE = el("fluorine", 9, -1185608, p(dull(-1185608), 2.0F, 3.0F, 2.0F, 3.0F).stone("fluorite"));
   public static final Element PHOSPHORUS = el("phosphorus", 15, -1518454, p(dull(-1518454), 1.5F, 2.0F, 1.5F, 3.0F).stone("apatite"));
   public static final Element SULFUR = el("sulfur", 16, -1518515, p(dull(-1518515), 1.5F, 2.0F, 1.5F, 3.0F).stone("pyrite"));
   public static final Element CHLORINE = el("chlorine", 17, -2563974, p(dull(-2563974), 2.0F, 3.0F, 2.0F, 3.0F).stone("halite"));
   public static final Element SELENIUM = el("selenium", 34, -7441296, p(dull(-7441296), 2.0F, 3.0F, 2.0F, 3.0F).stone("clausthalite"));
   public static final Element BROMINE = el("bromine", 35, -7452114, p(dull(-7452114), 1.5F, 2.0F, 1.5F, 2.0F).stone("bromargyrite"));
   public static final Element IODINE = el("iodine", 53, -9546384, p(dull(-9546384), 1.5F, 2.0F, 1.5F, 2.0F).stone("lautarite"));
   public static final Element ASTATINE = el("astatine", 85, -12963280, p(dull(-12963280), 2.0F, 3.0F, 2.0F, 3.0F).stone("uraninite"));
   public static final Element NEON = el("neon", 10, -1185558, p(dull(-1185558), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element ARGON = el("argon", 18, -1775380, p(dull(-1775380), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element KRYPTON = el("krypton", 36, -2038550, p(dull(-2038550), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element XENON = el("xenon", 54, -2301720, p(dull(-2301720), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element RADON = el("radon", 86, -2564892, p(dull(-2564892), 2.0F, 3.0F, 2.0F, 3.0F).stone("uraninite"));
   public static final Element RUTHERFORDIUM = el("rutherfordium", 104, -5196616, p(dull(-5196616), 6.0F, 8.0F, 5.0F, 8.0F).stone("zircon"));
   public static final Element DUBNIUM = el("dubnium", 105, -5459788, p(dull(-5459788), 6.0F, 8.0F, 5.0F, 8.0F).stone("tantalite"));
   public static final Element SEABORGIUM = el("seaborgium", 106, -5722960, p(dull(-5722960), 6.0F, 8.0F, 5.0F, 8.0F).stone("wolframite"));
   public static final Element BOHRIUM = el("bohrium", 107, -5986132, p(dull(-5986132), 6.0F, 8.0F, 5.0F, 8.0F).stone("molybdenite"));
   public static final Element HASSIUM = el("hassium", 108, -6249304, p(dull(-6249304), 6.0F, 8.0F, 5.0F, 8.0F).stone("osmiridium"));
   public static final Element MEITNERIUM = el("meitnerium", 109, -6512476, p(dull(-6512476), 6.0F, 8.0F, 5.0F, 8.0F).stone("osmiridium"));
   public static final Element DARMSTADTIUM = el("darmstadtium", 110, -6775648, p(dull(-6775648), 6.0F, 8.0F, 5.0F, 8.0F).stone("sperrylite"));
   public static final Element ROENTGENIUM = el("roentgenium", 111, -7038820, p(dull(-7038820), 6.0F, 8.0F, 5.0F, 8.0F).stone("ochrum"));
   public static final Element COPERNICIUM = el("copernicium", 112, -7301992, p(dull(-7301992), 6.0F, 8.0F, 5.0F, 8.0F).stone("cinnabar"));
   public static final Element NIHONIUM = el("nihonium", 113, -7565164, p(dull(-7565164), 6.0F, 8.0F, 5.0F, 8.0F).stone("lorandite"));
   public static final Element FLEROVIUM = el("flerovium", 114, -7828336, p(dull(-7828336), 6.0F, 8.0F, 5.0F, 8.0F).stone("galena"));
   public static final Element MOSCOVIUM = el("moscovium", 115, -8091508, p(dull(-8091508), 6.0F, 8.0F, 5.0F, 8.0F).stone("stibnite"));
   public static final Element LIVERMORIUM = el("livermorium", 116, -8354680, p(dull(-8354680), 6.0F, 8.0F, 5.0F, 8.0F).stone("uraninite"));
   public static final Element TENNESSINE = el("tennessine", 117, -8617852, p(dull(-8617852), 6.0F, 8.0F, 5.0F, 8.0F).stone("lautarite"));
   public static final Element OGANESSON = el("oganesson", 118, -8881024, p(dull(-8881024), 6.0F, 8.0F, 5.0F, 8.0F).stone("uraninite"));
   public static final Element MITHRIL = el("mithril", 119, -12012583, p(-2264428, 8.0F, 10.0F, 7.0F, 10.0F));

   private Elements() {
   }

   public static void register() {
   }

   private static Element el(String name, int atomicNumber, int color, Element.Properties properties) {
      return Element.register(name, atomicNumber, color, properties);
   }

   private static Element el(String name, int atomicNumber, int color, Element.Existing existing, Element.Properties properties) {
      return Element.register(name, atomicNumber, color, existing, properties);
   }

   private static Element.Properties p(int oxidized) {
      return new Element.Properties(5.0F, 6.0F, 5.0F, 6.0F, 1.5F, 6.0F, oxidized, null);
   }

   private static Element.Properties p(int oxidized, float materialHardness, float materialBlast, float rawHardness, float rawBlast) {
      return new Element.Properties(materialHardness, materialBlast, rawHardness, rawBlast, 1.5F, 6.0F, oxidized, null);
   }

   private static Element.Properties p(
      int oxidized, float materialHardness, float materialBlast, float rawHardness, float rawBlast, float stoneHardness, float stoneBlast
   ) {
      return new Element.Properties(materialHardness, materialBlast, rawHardness, rawBlast, stoneHardness, stoneBlast, oxidized, null);
   }

   private static int dull(int color) {
      int r = color >> 16 & 0xFF;
      int g = color >> 8 & 0xFF;
      int b = color & 0xFF;
      int gray = (r + g + b) / 3;
      r = (int)((r * 2 + gray * 3) / 5.0 * 0.8);
      g = (int)((g * 2 + gray * 3) / 5.0 * 0.8);
      b = (int)((b * 2 + gray * 3) / 5.0 * 0.8);
      return 0xFF000000 | Math.min(255, r) << 16 | Math.min(255, g) << 8 | Math.min(255, b);
   }

   private static Supplier<Block> createBlock(String path) {
      return () -> Platform.isModLoaded("create") ? (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", path)) : null;
   }

   private static Supplier<Item> createItem(String path) {
      return () -> Platform.isModLoaded("create") ? (Item)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("create", path)) : null;
   }
}
