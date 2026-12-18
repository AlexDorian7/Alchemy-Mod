package studios.versel.alchemy.element;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public final class Minerals {
   // Colors approximate each mineral's natural appearance (0xAARRGGBB).
   public static final Mineral ICE = Mineral.register("ice", 1.5F, 6.0F, 0xFFA9C6E8, findExisting("ice"));
   public static final Mineral QUARTZ = Mineral.register("quartz", 1.5F, 6.0F, 0xFFECE9E2, findExisting("quartz_block"));
   public static final Mineral CALCITE = Mineral.register("calcite", 1.5F, 6.0F, 0xFFE3DED6, findExisting("calcite"));
   public static final Mineral CRIMSITE = Mineral.register("crimsite", 1.5F, 6.0F, 0xFFB0565C, findExisting("crimsite"));
   public static final Mineral VERIDIUM = Mineral.register("veridium", 1.5F, 6.0F, 0xFF5E9B7E, findExisting("veridium"));
   public static final Mineral ASURINE = Mineral.register("asurine", 1.5F, 6.0F, 0xFF4A6FA5, findExisting("asurine"));
   public static final Mineral OCHRUM = Mineral.register("ochrum", 1.5F, 6.0F, 0xFFC49A6C, findExisting("ochrum"));
   public static final Mineral URANINITE = Mineral.register("uraninite", 1.5F, 6.0F, 0xFF3A4038, findExisting("uraninite"));
   public static final Mineral SPODUMENE = Mineral.register("spodumene", 1.5F, 6.0F, 0xFFD8C8D8, findExisting("spodumene"));
   public static final Mineral BERYL = Mineral.register("beryl", 1.5F, 6.0F, 0xFF78C2A4, findExisting("beryl"));
   public static final Mineral BORAX = Mineral.register("borax", 1.5F, 6.0F, 0xFFE4E0D8, findExisting("borax"));
   public static final Mineral GRAPHITE = Mineral.register("graphite", 1.5F, 6.0F, 0xFF3A3A3E, findExisting("graphite"));
   public static final Mineral NITER = Mineral.register("niter", 1.5F, 6.0F, 0xFFECE8DC, findExisting("niter"));
   public static final Mineral FLUORITE = Mineral.register("fluorite", 1.5F, 6.0F, 0xFF86C7B4, findExisting("fluorite"));
   public static final Mineral BARITE = Mineral.register("barite", 1.5F, 6.0F, 0xFFD8E0DA, findExisting("barite"));
   public static final Mineral HALITE = Mineral.register("halite", 1.5F, 6.0F, 0xFFE8E4E0, findExisting("halite"));
   public static final Mineral MAGNESITE = Mineral.register("magnesite", 1.5F, 6.0F, 0xFFE8E4DC, findExisting("magnesite"));
   public static final Mineral GIBBSITE = Mineral.register("gibbsite", 1.5F, 6.0F, 0xFFE0DCD4, findExisting("gibbsite"));
   public static final Mineral APATITE = Mineral.register("apatite", 1.5F, 6.0F, 0xFF72B8C8, findExisting("apatite"));
   public static final Mineral PYRITE = Mineral.register("pyrite", 1.5F, 6.0F, 0xFFD8B85A, findExisting("pyrite"));
   public static final Mineral SYLVITE = Mineral.register("sylvite", 1.5F, 6.0F, 0xFFE4CCC4, findExisting("sylvite"));
   public static final Mineral THORTVEITITE = Mineral.register("thortveitite", 1.5F, 6.0F, 0xFF3E3E42, findExisting("thortveitite"));
   public static final Mineral ILMENITE = Mineral.register("ilmenite", 1.5F, 6.0F, 0xFF403C3E, findExisting("ilmenite"));
   public static final Mineral VANADINITE = Mineral.register("vanadinite", 1.5F, 6.0F, 0xFFC8502A, findExisting("vanadinite"));
   public static final Mineral CHROMITE = Mineral.register("chromite", 1.5F, 6.0F, 0xFF443C36, findExisting("chromite"));
   public static final Mineral PYROLUSITE = Mineral.register("pyrolusite", 1.5F, 6.0F, 0xFF46464E, findExisting("pyrolusite"));
   public static final Mineral COBALTITE = Mineral.register("cobaltite", 1.5F, 6.0F, 0xFF8890A8, findExisting("cobaltite"));
   public static final Mineral PENTLANDITE = Mineral.register("pentlandite", 1.5F, 6.0F, 0xFFA88C58, findExisting("pentlandite"));
   public static final Mineral GERMANITE = Mineral.register("germanite", 1.5F, 6.0F, 0xFF9A6E5E, findExisting("germanite"));
   public static final Mineral ARSENOPYRITE = Mineral.register("arsenopyrite", 1.5F, 6.0F, 0xFFC0C8D0, findExisting("arsenopyrite"));
   public static final Mineral CLAUSTHALITE = Mineral.register("clausthalite", 1.5F, 6.0F, 0xFF505056, findExisting("clausthalite"));
   public static final Mineral BROMARGYRITE = Mineral.register("bromargyrite", 1.5F, 6.0F, 0xFFE8DC98, findExisting("bromargyrite"));
   public static final Mineral LEPIDOLITE = Mineral.register("lepidolite", 1.5F, 6.0F, 0xFFC89EC8, findExisting("lepidolite"));
   public static final Mineral CELESTINE = Mineral.register("celestine", 1.5F, 6.0F, 0xFF98BAE0, findExisting("celestine"));
   public static final Mineral XENOTIME = Mineral.register("xenotime", 1.5F, 6.0F, 0xFFC0A060, findExisting("xenotime"));
   public static final Mineral ZIRCON = Mineral.register("zircon", 1.5F, 6.0F, 0xFFCCA860, findExisting("zircon"));
   public static final Mineral COLUMBITE = Mineral.register("columbite", 1.5F, 6.0F, 0xFF403C40, findExisting("columbite"));
   public static final Mineral MOLYBDENITE = Mineral.register("molybdenite", 1.5F, 6.0F, 0xFF646C78, findExisting("molybdenite"));
   public static final Mineral LAURITE = Mineral.register("laurite", 1.5F, 6.0F, 0xFF3E3C3A, findExisting("laurite"));
   public static final Mineral ARGENTITE = Mineral.register("argentite", 1.5F, 6.0F, 0xFF484050, findExisting("argentite"));
   public static final Mineral GREENOCKITE = Mineral.register("greenockite", 1.5F, 6.0F, 0xFFE8C43A, findExisting("greenockite"));
   public static final Mineral INDITE = Mineral.register("indite", 1.5F, 6.0F, 0xFF58565A, findExisting("indite"));
   public static final Mineral CASSITERITE = Mineral.register("cassiterite", 1.5F, 6.0F, 0xFF584C3C, findExisting("cassiterite"));
   public static final Mineral STIBNITE = Mineral.register("stibnite", 1.5F, 6.0F, 0xFF444450, findExisting("stibnite"));
   public static final Mineral CALAVERITE = Mineral.register("calaverite", 1.5F, 6.0F, 0xFFC4AC58, findExisting("calaverite"));
   public static final Mineral LAUTARITE = Mineral.register("lautarite", 1.5F, 6.0F, 0xFFE4D8A8, findExisting("lautarite"));
   public static final Mineral POLLUCITE = Mineral.register("pollucite", 1.5F, 6.0F, 0xFFDCD8D4, findExisting("pollucite"));
   public static final Mineral BASTNASITE = Mineral.register("bastnasite", 1.5F, 6.0F, 0xFFC4A060, findExisting("bastnasite"));
   public static final Mineral MONAZITE = Mineral.register("monazite", 1.5F, 6.0F, 0xFFC4A468, findExisting("monazite"));
   public static final Mineral TANTALITE = Mineral.register("tantalite", 1.5F, 6.0F, 0xFF403C3E, findExisting("tantalite"));
   public static final Mineral WOLFRAMITE = Mineral.register("wolframite", 1.5F, 6.0F, 0xFF463E38, findExisting("wolframite"));
   public static final Mineral OSMIRIDIUM = Mineral.register("osmiridium", 1.5F, 6.0F, 0xFFB4BCC4, findExisting("osmiridium"));
   public static final Mineral SPERRYLITE = Mineral.register("sperrylite", 1.5F, 6.0F, 0xFFC4C8D0, findExisting("sperrylite"));
   public static final Mineral CINNABAR = Mineral.register("cinnabar", 1.5F, 6.0F, 0xFFB83A2C, findExisting("cinnabar"));
   public static final Mineral LORANDITE = Mineral.register("lorandite", 1.5F, 6.0F, 0xFFB04038, findExisting("lorandite"));
   public static final Mineral GALENA = Mineral.register("galena", 1.5F, 6.0F, 0xFF4A4850, findExisting("galena"));
   public static final Mineral BISMUTHINITE = Mineral.register("bismuthinite", 1.5F, 6.0F, 0xFFBEB49A, findExisting("bismuthinite"));
   public static final Mineral THORIANITE = Mineral.register("thorianite", 1.5F, 6.0F, 0xFF3C3A38, findExisting("thorianite"));
   public static final Mineral MITHRILITE = Mineral.register("mithrilite", 1.5F, 6.0F, 0xFFD8DEE8, null);
   private static final Map<String, Mineral> BY_NAME = new HashMap<>();

   private Minerals() {
   }

   public static void register() {
   }

   @Nullable
   public static Supplier<Block> findExisting(String path) {
      return () -> findBlock(path);
   }

   @Nullable
   static Block findBlock(String path) {
      for (Block block : BuiltInRegistries.BLOCK) {
         ResourceLocation key = BuiltInRegistries.BLOCK.getKey(block);
         if (!key.getNamespace().equals("alchemy") && key.getPath().equals(path)) {
            return block;
         }
      }

      return null;
   }

   @Nullable
   public static Mineral byName(String name) {
      return BY_NAME.get(name);
   }

   static {
      for (Mineral mineral : Mineral.getRegistry()) {
         BY_NAME.put(mineral.name(), mineral);
      }
   }
}
