package studios.versel.alchemy.element;

import dev.architectury.platform.Platform;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

public final class Elements {
   public static final Element HYDROGEN = el("hydrogen", 1, -985866, p(dull(-985866), 2.0F, 3.0F, 1.5F, 2.0F).stone("ice"));
   public static final Element LITHIUM = el("lithium", 3, 0xFFD4D8DC, p(0xFFE0DCD4, 2.0F, 3.0F, 1.5F, 2.0F).stone("spodumene"));
   public static final Element SODIUM = el("sodium", 11, 0xFFD8DCDE, p(0xFFD8D0A0, 2.0F, 3.0F, 1.5F, 2.0F).stone("halite"));
   public static final Element POTASSIUM = el("potassium", 19, 0xFFC0C4C8, p(0xFFC8BCA0, 2.0F, 3.0F, 1.5F, 2.0F).stone("sylvite"));
   public static final Element RUBIDIUM = el("rubidium", 37, 0xFFB4B8BC, p(dull(0xFFB4B8BC), 2.0F, 3.0F, 1.5F, 2.0F).stone("lepidolite"));
   public static final Element CESIUM = el("cesium", 55, 0xFFD9CFA9, p(dull(0xFFD9CFA9), 2.0F, 3.0F, 1.5F, 2.0F).stone("pollucite"));
   public static final Element FRANCIUM = el("francium", 87, 0xFFB0B4B8, p(dull(0xFFB0B4B8), 2.0F, 3.0F, 1.5F, 2.0F).stone("uraninite"));
   public static final Element BERYLLIUM = el("beryllium", 4, 0xFFB8BCC0, p(0xFF9AA088, 3.0F, 4.0F, 2.5F, 3.0F).stone("beryl"));
   public static final Element MAGNESIUM = el("magnesium", 12, 0xFFD0D4D6, p(0xFFD8D4C8, 3.0F, 4.0F, 2.5F, 3.0F).stone("magnesite"));
   public static final Element CALCIUM = el("calcium", 20, 0xFFD4D6CE, p(0xFFDCD8CC, 3.0F, 4.0F, 2.5F, 3.0F).stone("calcite"));
   public static final Element STRONTIUM = el("strontium", 38, 0xFFD2D2BE, p(dull(0xFFD2D2BE), 3.0F, 4.0F, 2.5F, 3.0F).stone("celestine"));
   public static final Element BARIUM = el("barium", 56, 0xFFC6C8CA, p(dull(0xFFC6C8CA), 3.0F, 4.0F, 2.5F, 3.0F).stone("barite"));
   public static final Element RADIUM = el("radium", 88, 0xFFDDE0E2, p(dull(0xFFDDE0E2), 3.0F, 4.0F, 2.5F, 3.0F).stone("uraninite"));
   public static final Element SCANDIUM = el("scandium", 21, 0xFFC4C8CC, p(dull(0xFFC4C8CC)).stone("thortveitite"));
   public static final Element TITANIUM = el("titanium", 22, 0xFF9DA3A9, p(0xFF6A7280, 6.0F, 8.0F, 5.0F, 7.0F).stone("ilmenite"));
   public static final Element VANADIUM = el("vanadium", 23, 0xFFAEB2B6, p(0xFF5A6A5A, 6.0F, 8.0F, 5.0F, 7.0F).stone("vanadinite"));
   public static final Element CHROMIUM = el("chromium", 24, 0xFFC9CDD1, p(0xFF3E6B4F, 6.0F, 8.0F, 5.0F, 7.0F).stone("chromite"));
   public static final Element MANGANESE = el("manganese", 25, 0xFFB0B4B6, p(0xFF5A5048, 5.0F, 6.0F, 5.0F, 6.0F).stone("pyrolusite"));
   public static final Element IRON = el(
      "iron",
      26,
      0xFFB0B4B8,
      new Element.Existing(() -> Blocks.IRON_BLOCK, () -> Blocks.RAW_IRON_BLOCK, () -> Items.IRON_INGOT, () -> Items.RAW_IRON, null),
      p(0xFF7B4A32, 5.0F, 6.0F, 5.0F, 6.0F).stone("crimsite")
   );
   public static final Element COBALT = el("cobalt", 27, 0xFF9FA6B0, p(dull(0xFF9FA6B0), 6.0F, 8.0F, 5.0F, 7.0F).stone("cobaltite"));
   public static final Element NICKEL = el("nickel", 28, 0xFFC0C4C6, p(0xFF6E8A6A, 5.0F, 6.0F, 5.0F, 6.0F).stone("pentlandite"));
   public static final Element COPPER = el(
      "copper",
      29,
      0xFFC87533,
      new Element.Existing(() -> Blocks.COPPER_BLOCK, () -> Blocks.RAW_COPPER_BLOCK, () -> Items.COPPER_INGOT, () -> Items.RAW_COPPER, null),
      p(0xFF52A882, 4.0F, 6.0F, 4.0F, 6.0F).stone("veridium")
   );
   public static final Element ZINC = el(
      "zinc",
      30,
      0xFFB8BEC4,
      new Element.Existing(createBlock("zinc_block"), createBlock("raw_zinc_block"), createItem("zinc_ingot"), createItem("raw_zinc"), null),
      p(0xFF8A96A0, 4.0F, 6.0F, 4.0F, 6.0F).stone("asurine")
   );
   public static final Element YTTRIUM = el("yttrium", 39, 0xFFC4C8CC, p(dull(0xFFC4C8CC)).stone("xenotime"));
   public static final Element ZIRCONIUM = el("zirconium", 40, 0xFFC8CCCE, p(0xFF7A8088, 6.0F, 8.0F, 5.0F, 7.0F).stone("zircon"));
   public static final Element NIOBIUM = el("niobium", 41, 0xFFA8ACB2, p(0xFF5A6270, 6.0F, 8.0F, 5.0F, 7.0F).stone("columbite"));
   public static final Element MOLYBDENUM = el("molybdenum", 42, 0xFFB2B6BA, p(0xFF6A6E76, 6.0F, 8.0F, 5.0F, 7.0F).stone("molybdenite"));
   public static final Element TECHNETIUM = el("technetium", 43, 0xFFB4B8BC, p(dull(0xFFB4B8BC)).stone("uraninite"));
   public static final Element RUTHENIUM = el("ruthenium", 44, 0xFFC0C4C8, p(dull(0xFFC0C4C8), 7.0F, 10.0F, 6.0F, 9.0F).stone("laurite"));
   public static final Element RHODIUM = el("rhodium", 45, 0xFFD2D6DA, p(dull(0xFFD2D6DA), 7.0F, 10.0F, 6.0F, 9.0F).stone("pentlandite"));
   public static final Element PALLADIUM = el("palladium", 46, 0xFFCDD1D5, p(dull(0xFFCDD1D5), 6.0F, 8.0F, 5.0F, 7.0F).stone("pentlandite"));
   public static final Element SILVER = el("silver", 47, 0xFFDCDEE2, p(0xFF5A5A5E, 3.0F, 6.0F, 3.0F, 6.0F).stone("argentite"));
   public static final Element CADMIUM = el("cadmium", 48, 0xFFBEC4CA, p(dull(0xFFBEC4CA), 3.0F, 5.0F, 3.0F, 5.0F).stone("greenockite"));
   public static final Element HAFNIUM = el("hafnium", 72, 0xFFB4B8BC, p(dull(0xFFB4B8BC), 6.0F, 8.0F, 5.0F, 7.0F).stone("zircon"));
   public static final Element TANTALUM = el("tantalum", 73, 0xFF9CA2AA, p(dull(0xFF9CA2AA), 7.0F, 10.0F, 6.0F, 9.0F).stone("tantalite"));
   public static final Element TUNGSTEN = el("tungsten", 74, 0xFF8E9298, p(dull(0xFF8E9298), 8.0F, 10.0F, 7.0F, 10.0F).stone("wolframite"));
   public static final Element RHENIUM = el("rhenium", 75, 0xFFBEC2C6, p(dull(0xFFBEC2C6), 7.0F, 10.0F, 6.0F, 9.0F).stone("molybdenite"));
   public static final Element OSMIUM = el("osmium", 76, 0xFFB0BCC4, p(dull(0xFFB0BCC4), 8.0F, 10.0F, 7.0F, 10.0F).stone("osmiridium"));
   public static final Element IRIDIUM = el("iridium", 77, 0xFFC4C8CC, p(dull(0xFFC4C8CC), 8.0F, 10.0F, 7.0F, 10.0F).stone("osmiridium"));
   public static final Element PLATINUM = el("platinum", 78, 0xFFD4D8DC, p(dull(0xFFD4D8DC), 6.0F, 10.0F, 5.0F, 9.0F).stone("sperrylite"));
   public static final Element GOLD = el(
      "gold",
      79,
      0xFFD4AF37,
      new Element.Existing(() -> Blocks.GOLD_BLOCK, () -> Blocks.RAW_GOLD_BLOCK, () -> Items.GOLD_INGOT, () -> Items.RAW_GOLD, null),
      p(0xFFC89A20, 3.0F, 6.0F, 3.0F, 6.0F).stone("ochrum")
   );
   public static final Element MERCURY = el("mercury", 80, 0xFFC0C4CC, p(dull(0xFFC0C4CC), 2.0F, 4.0F, 2.0F, 4.0F).stone("cinnabar"));
   public static final Element LANTHANUM = el("lanthanum", 57, 0xFFCACED2, p(dull(0xFFCACED2)).stone("bastnasite"));
   public static final Element CERIUM = el("cerium", 58, 0xFFC8CCD0, p(dull(0xFFC8CCD0)).stone("bastnasite"));
   public static final Element PRASEODYMIUM = el("praseodymium", 59, 0xFFC4C8CC, p(dull(0xFFC4C8CC)).stone("bastnasite"));
   public static final Element NEODYMIUM = el("neodymium", 60, 0xFFC2C6CA, p(dull(0xFFC2C6CA)).stone("bastnasite"));
   public static final Element PROMETHIUM = el("promethium", 61, 0xFFC0C4C8, p(dull(0xFFC0C4C8)).stone("uraninite"));
   public static final Element SAMARIUM = el("samarium", 62, 0xFFBEC2C6, p(dull(0xFFBEC2C6)).stone("monazite"));
   public static final Element EUROPIUM = el("europium", 63, 0xFFBCC0C4, p(dull(0xFFBCC0C4)).stone("monazite"));
   public static final Element GADOLINIUM = el("gadolinium", 64, 0xFFBAC0C4, p(dull(0xFFBAC0C4)).stone("monazite"));
   public static final Element TERBIUM = el("terbium", 65, 0xFFB8BCC2, p(dull(0xFFB8BCC2)).stone("xenotime"));
   public static final Element DYSPROSIUM = el("dysprosium", 66, 0xFFB6BAC0, p(dull(0xFFB6BAC0)).stone("xenotime"));
   public static final Element HOLMIUM = el("holmium", 67, 0xFFB4B8BE, p(dull(0xFFB4B8BE)).stone("xenotime"));
   public static final Element ERBIUM = el("erbium", 68, 0xFFB2B6BC, p(dull(0xFFB2B6BC)).stone("xenotime"));
   public static final Element THULIUM = el("thulium", 69, 0xFFB0B4BA, p(dull(0xFFB0B4BA)).stone("xenotime"));
   public static final Element YTTERBIUM = el("ytterbium", 70, 0xFFAEB2B8, p(dull(0xFFAEB2B8)).stone("xenotime"));
   public static final Element LUTETIUM = el("lutetium", 71, 0xFFACB0B6, p(dull(0xFFACB0B6)).stone("xenotime"));
   public static final Element ACTINIUM = el("actinium", 89, 0xFFC4C8CC, p(dull(0xFFC4C8CC)).stone("uraninite"));
   public static final Element THORIUM = el("thorium", 90, 0xFFB8BCC0, p(dull(0xFFB8BCC0), 5.0F, 8.0F, 4.0F, 7.0F).stone("thorianite"));
   public static final Element PROTACTINIUM = el("protactinium", 91, 0xFFB4B8BC, p(dull(0xFFB4B8BC)).stone("uraninite"));
   public static final Element URANIUM = el("uranium", 92, 0xFFA8ACB0, p(0xFF3A4A2A, 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element NEPTUNIUM = el("neptunium", 93, 0xFFA4A8AC, p(dull(0xFFA4A8AC), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element PLUTONIUM = el("plutonium", 94, 0xFFA0A4A8, p(dull(0xFFA0A4A8), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element AMERICIUM = el("americium", 95, 0xFF9CA0A4, p(dull(0xFF9CA0A4), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element CURIUM = el("curium", 96, 0xFF989CA0, p(dull(0xFF989CA0), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element BERKELIUM = el("berkelium", 97, 0xFF94989C, p(dull(0xFF94989C), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element CALIFORNIUM = el("californium", 98, 0xFF909498, p(dull(0xFF909498), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element EINSTEINIUM = el("einsteinium", 99, 0xFF8C9094, p(dull(0xFF8C9094), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element FERMIUM = el("fermium", 100, 0xFF888C90, p(dull(0xFF888C90), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element MENDELEVIUM = el("mendelevium", 101, 0xFF84888C, p(dull(0xFF84888C), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element NOBELIUM = el("nobelium", 102, 0xFF808488, p(dull(0xFF808488), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element LAWRENCIUM = el("lawrencium", 103, 0xFF7C8084, p(dull(0xFF7C8084), 5.0F, 8.0F, 4.0F, 7.0F).stone("uraninite"));
   public static final Element ALUMINUM = el("aluminum", 13, 0xFFCCD0D4, p(0xFFB0B4B8, 4.0F, 6.0F, 4.0F, 6.0F).stone("gibbsite"));
   public static final Element GALLIUM = el("gallium", 31, 0xFFB8C0C8, p(dull(0xFFB8C0C8), 3.0F, 4.0F, 3.0F, 4.0F).stone("gibbsite"));
   public static final Element INDIUM = el("indium", 49, 0xFFC0C6CC, p(dull(0xFFC0C6CC), 3.0F, 4.0F, 3.0F, 4.0F).stone("indite"));
   public static final Element TIN = el("tin", 50, 0xFFC2C8CE, p(0xFF8A8E90, 2.0F, 3.0F, 2.0F, 3.0F).stone("cassiterite"));
   public static final Element THALLIUM = el("thallium", 81, 0xFFB4BAC2, p(dull(0xFFB4BAC2), 3.0F, 4.0F, 3.0F, 4.0F).stone("lorandite"));
   public static final Element LEAD = el("lead", 82, 0xFF7A8088, p(0xFF4A4C52, 2.0F, 4.0F, 2.0F, 4.0F).stone("galena"));
   public static final Element BISMUTH = el("bismuth", 83, 0xFFC4AEB4, p(dull(0xFFC4AEB4), 3.0F, 4.0F, 3.0F, 4.0F).stone("bismuthinite"));
   public static final Element POLONIUM = el("polonium", 84, 0xFFB2B6BA, p(dull(0xFFB2B6BA), 3.0F, 4.0F, 3.0F, 4.0F).stone("uraninite"));
   public static final Element BORON = el("boron", 5, 0xFF4A3B32, p(dull(0xFF4A3B32)).stone("borax"));
   public static final Element SILICON = el("silicon", 14, 0xFF6A6E72, p(dull(0xFF6A6E72)).stone("quartz"));
   public static final Element GERMANIUM = el("germanium", 32, 0xFF8C9094, p(dull(0xFF8C9094)).stone("germanite"));
   public static final Element ARSENIC = el("arsenic", 33, 0xFF74787C, p(dull(0xFF74787C), 3.0F, 4.0F, 3.0F, 4.0F).stone("arsenopyrite"));
   public static final Element ANTIMONY = el("antimony", 51, 0xFF9CA0A4, p(dull(0xFF9CA0A4), 3.0F, 4.0F, 3.0F, 4.0F).stone("stibnite"));
   public static final Element TELLURIUM = el("tellurium", 52, 0xFFAEB2B6, p(dull(0xFFAEB2B6), 3.0F, 4.0F, 3.0F, 4.0F).stone("calaverite"));
   public static final Element HELIUM = el("helium", 2, 0xFFEAF2F4, p(dull(0xFFEAF2F4), 2.0F, 3.0F, 2.0F, 3.0F).stone("uraninite"));
   public static final Element CARBON = el(
      "carbon",
      6,
      0xFF2E2E2E,
      new Element.Existing(() -> Blocks.COAL_BLOCK, null, () -> Items.COAL, () -> Items.CHARCOAL, null),
      p(0xFF2A2A2A, 2.0F, 3.0F, 2.0F, 3.0F).stone("graphite")
   );
   public static final Element NITROGEN = el("nitrogen", 7, 0xFFE4EAEE, p(dull(0xFFE4EAEE), 2.0F, 3.0F, 2.0F, 3.0F).stone("niter"));
   public static final Element OXYGEN = el("oxygen", 8, 0xFFDCE8F0, p(dull(0xFFDCE8F0), 2.0F, 3.0F, 2.0F, 3.0F).stone("quartz"));
   public static final Element FLUORINE = el("fluorine", 9, 0xFFEDE8B8, p(dull(0xFFEDE8B8), 2.0F, 3.0F, 2.0F, 3.0F).stone("fluorite"));
   public static final Element PHOSPHORUS = el("phosphorus", 15, 0xFFE8D48A, p(dull(0xFFE8D48A), 1.5F, 2.0F, 1.5F, 3.0F).stone("apatite"));
   public static final Element SULFUR = el("sulfur", 16, 0xFFE8D44D, p(dull(0xFFE8D44D), 1.5F, 2.0F, 1.5F, 3.0F).stone("pyrite"));
   public static final Element CHLORINE = el("chlorine", 17, 0xFFD8E07A, p(dull(0xFFD8E07A), 2.0F, 3.0F, 2.0F, 3.0F).stone("halite"));
   public static final Element SELENIUM = el("selenium", 34, 0xFF8E7470, p(dull(0xFF8E7470), 2.0F, 3.0F, 2.0F, 3.0F).stone("clausthalite"));
   public static final Element BROMINE = el("bromine", 35, 0xFF8E4A2E, p(dull(0xFF8E4A2E), 1.5F, 2.0F, 1.5F, 2.0F).stone("bromargyrite"));
   public static final Element IODINE = el("iodine", 53, 0xFF6E5570, p(dull(0xFF6E5570), 1.5F, 2.0F, 1.5F, 2.0F).stone("lautarite"));
   public static final Element ASTATINE = el("astatine", 85, 0xFF3A3230, p(dull(0xFF3A3230), 2.0F, 3.0F, 2.0F, 3.0F).stone("uraninite"));
   public static final Element NEON = el("neon", 10, 0xFFEDE8EA, p(dull(0xFFEDE8EA), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element ARGON = el("argon", 18, 0xFFE4E8EC, p(dull(0xFFE4E8EC), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element KRYPTON = el("krypton", 36, 0xFFE0E4EA, p(dull(0xFFE0E4EA), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element XENON = el("xenon", 54, 0xFFDCE0E8, p(dull(0xFFDCE0E8), 2.0F, 3.0F, 2.0F, 3.0F).stone("barite"));
   public static final Element RADON = el("radon", 86, 0xFFD8DCE4, p(dull(0xFFD8DCE4), 2.0F, 3.0F, 2.0F, 3.0F).stone("uraninite"));
   public static final Element RUTHERFORDIUM = el("rutherfordium", 104, 0xFFB0B4B8, p(dull(0xFFB0B4B8), 6.0F, 8.0F, 5.0F, 8.0F).stone("zircon"));
   public static final Element DUBNIUM = el("dubnium", 105, 0xFFACB0B4, p(dull(0xFFACB0B4), 6.0F, 8.0F, 5.0F, 8.0F).stone("tantalite"));
   public static final Element SEABORGIUM = el("seaborgium", 106, 0xFFA8ACB0, p(dull(0xFFA8ACB0), 6.0F, 8.0F, 5.0F, 8.0F).stone("wolframite"));
   public static final Element BOHRIUM = el("bohrium", 107, 0xFFA4A8AC, p(dull(0xFFA4A8AC), 6.0F, 8.0F, 5.0F, 8.0F).stone("molybdenite"));
   public static final Element HASSIUM = el("hassium", 108, 0xFFA0A4A8, p(dull(0xFFA0A4A8), 6.0F, 8.0F, 5.0F, 8.0F).stone("osmiridium"));
   public static final Element MEITNERIUM = el("meitnerium", 109, 0xFF9CA0A4, p(dull(0xFF9CA0A4), 6.0F, 8.0F, 5.0F, 8.0F).stone("osmiridium"));
   public static final Element DARMSTADTIUM = el("darmstadtium", 110, 0xFF989CA0, p(dull(0xFF989CA0), 6.0F, 8.0F, 5.0F, 8.0F).stone("sperrylite"));
   public static final Element ROENTGENIUM = el("roentgenium", 111, 0xFF94989C, p(dull(0xFF94989C), 6.0F, 8.0F, 5.0F, 8.0F).stone("ochrum"));
   public static final Element COPERNICIUM = el("copernicium", 112, 0xFF909498, p(dull(0xFF909498), 6.0F, 8.0F, 5.0F, 8.0F).stone("cinnabar"));
   public static final Element NIHONIUM = el("nihonium", 113, 0xFF8C9094, p(dull(0xFF8C9094), 6.0F, 8.0F, 5.0F, 8.0F).stone("lorandite"));
   public static final Element FLEROVIUM = el("flerovium", 114, 0xFF888C90, p(dull(0xFF888C90), 6.0F, 8.0F, 5.0F, 8.0F).stone("galena"));
   public static final Element MOSCOVIUM = el("moscovium", 115, 0xFF84888C, p(dull(0xFF84888C), 6.0F, 8.0F, 5.0F, 8.0F).stone("stibnite"));
   public static final Element LIVERMORIUM = el("livermorium", 116, 0xFF808488, p(dull(0xFF808488), 6.0F, 8.0F, 5.0F, 8.0F).stone("uraninite"));
   public static final Element TENNESSINE = el("tennessine", 117, 0xFF7C8084, p(dull(0xFF7C8084), 6.0F, 8.0F, 5.0F, 8.0F).stone("lautarite"));
   public static final Element OGANESSON = el("oganesson", 118, 0xFF787C80, p(dull(0xFF787C80), 6.0F, 8.0F, 5.0F, 8.0F).stone("uraninite"));
   public static final Element MITHRIL = el("mithril", 119, 0xFF48B3D9, p(0xFFDD7294, 8.0F, 10.0F, 7.0F, 10.0F).stone("mithrilite"));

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

   private static @Nullable Supplier<Block> createBlock(String path) {
      return () -> Platform.isModLoaded("create") ? (Block)BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("create", path)) : null;
   }

   private static @Nullable Supplier<Item> createItem(String path) {
      return () -> Platform.isModLoaded("create") ? (Item)BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("create", path)) : null;
   }
}
