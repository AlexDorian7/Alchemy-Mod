package studios.versel.alchemy.element;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public final class Minerals {
   public static final Mineral ICE = Mineral.register("ice", 1.5F, 6.0F, findExisting("ice"));
   public static final Mineral QUARTZ = Mineral.register("quartz", 1.5F, 6.0F, findExisting("quartz_block"));
   public static final Mineral CALCITE = Mineral.register("calcite", 1.5F, 6.0F, findExisting("calcite"));
   public static final Mineral CRIMSITE = Mineral.register("crimsite", 1.5F, 6.0F, findExisting("crimsite"));
   public static final Mineral VERIDIUM = Mineral.register("veridium", 1.5F, 6.0F, findExisting("veridium"));
   public static final Mineral ASURINE = Mineral.register("asurine", 1.5F, 6.0F, findExisting("asurine"));
   public static final Mineral OCHRUM = Mineral.register("ochrum", 1.5F, 6.0F, findExisting("ochrum"));
   public static final Mineral URANINITE = Mineral.register("uraninite", 1.5F, 6.0F, findExisting("uraninite"));
   public static final Mineral SPODUMENE = Mineral.register("spodumene", 1.5F, 6.0F, findExisting("spodumene"));
   public static final Mineral BERYL = Mineral.register("beryl", 1.5F, 6.0F, findExisting("beryl"));
   public static final Mineral BORAX = Mineral.register("borax", 1.5F, 6.0F, findExisting("borax"));
   public static final Mineral GRAPHITE = Mineral.register("graphite", 1.5F, 6.0F, findExisting("graphite"));
   public static final Mineral NITER = Mineral.register("niter", 1.5F, 6.0F, findExisting("niter"));
   public static final Mineral FLUORITE = Mineral.register("fluorite", 1.5F, 6.0F, findExisting("fluorite"));
   public static final Mineral BARITE = Mineral.register("barite", 1.5F, 6.0F, findExisting("barite"));
   public static final Mineral HALITE = Mineral.register("halite", 1.5F, 6.0F, findExisting("halite"));
   public static final Mineral MAGNESITE = Mineral.register("magnesite", 1.5F, 6.0F, findExisting("magnesite"));
   public static final Mineral GIBBSITE = Mineral.register("gibbsite", 1.5F, 6.0F, findExisting("gibbsite"));
   public static final Mineral APATITE = Mineral.register("apatite", 1.5F, 6.0F, findExisting("apatite"));
   public static final Mineral PYRITE = Mineral.register("pyrite", 1.5F, 6.0F, findExisting("pyrite"));
   public static final Mineral SYLVITE = Mineral.register("sylvite", 1.5F, 6.0F, findExisting("sylvite"));
   public static final Mineral THORTVEITITE = Mineral.register("thortveitite", 1.5F, 6.0F, findExisting("thortveitite"));
   public static final Mineral ILMENITE = Mineral.register("ilmenite", 1.5F, 6.0F, findExisting("ilmenite"));
   public static final Mineral VANADINITE = Mineral.register("vanadinite", 1.5F, 6.0F, findExisting("vanadinite"));
   public static final Mineral CHROMITE = Mineral.register("chromite", 1.5F, 6.0F, findExisting("chromite"));
   public static final Mineral PYROLUSITE = Mineral.register("pyrolusite", 1.5F, 6.0F, findExisting("pyrolusite"));
   public static final Mineral COBALTITE = Mineral.register("cobaltite", 1.5F, 6.0F, findExisting("cobaltite"));
   public static final Mineral PENTLANDITE = Mineral.register("pentlandite", 1.5F, 6.0F, findExisting("pentlandite"));
   public static final Mineral GERMANITE = Mineral.register("germanite", 1.5F, 6.0F, findExisting("germanite"));
   public static final Mineral ARSENOPYRITE = Mineral.register("arsenopyrite", 1.5F, 6.0F, findExisting("arsenopyrite"));
   public static final Mineral CLAUSTHALITE = Mineral.register("clausthalite", 1.5F, 6.0F, findExisting("clausthalite"));
   public static final Mineral BROMARGYRITE = Mineral.register("bromargyrite", 1.5F, 6.0F, findExisting("bromargyrite"));
   public static final Mineral LEPIDOLITE = Mineral.register("lepidolite", 1.5F, 6.0F, findExisting("lepidolite"));
   public static final Mineral CELESTINE = Mineral.register("celestine", 1.5F, 6.0F, findExisting("celestine"));
   public static final Mineral XENOTIME = Mineral.register("xenotime", 1.5F, 6.0F, findExisting("xenotime"));
   public static final Mineral ZIRCON = Mineral.register("zircon", 1.5F, 6.0F, findExisting("zircon"));
   public static final Mineral COLUMBITE = Mineral.register("columbite", 1.5F, 6.0F, findExisting("columbite"));
   public static final Mineral MOLYBDENITE = Mineral.register("molybdenite", 1.5F, 6.0F, findExisting("molybdenite"));
   public static final Mineral LAURITE = Mineral.register("laurite", 1.5F, 6.0F, findExisting("laurite"));
   public static final Mineral ARGENTITE = Mineral.register("argentite", 1.5F, 6.0F, findExisting("argentite"));
   public static final Mineral GREENOCKITE = Mineral.register("greenockite", 1.5F, 6.0F, findExisting("greenockite"));
   public static final Mineral INDITE = Mineral.register("indite", 1.5F, 6.0F, findExisting("indite"));
   public static final Mineral CASSITERITE = Mineral.register("cassiterite", 1.5F, 6.0F, findExisting("cassiterite"));
   public static final Mineral STIBNITE = Mineral.register("stibnite", 1.5F, 6.0F, findExisting("stibnite"));
   public static final Mineral CALAVERITE = Mineral.register("calaverite", 1.5F, 6.0F, findExisting("calaverite"));
   public static final Mineral LAUTARITE = Mineral.register("lautarite", 1.5F, 6.0F, findExisting("lautarite"));
   public static final Mineral POLLUCITE = Mineral.register("pollucite", 1.5F, 6.0F, findExisting("pollucite"));
   public static final Mineral BASTNASITE = Mineral.register("bastnasite", 1.5F, 6.0F, findExisting("bastnasite"));
   public static final Mineral MONAZITE = Mineral.register("monazite", 1.5F, 6.0F, findExisting("monazite"));
   public static final Mineral TANTALITE = Mineral.register("tantalite", 1.5F, 6.0F, findExisting("tantalite"));
   public static final Mineral WOLFRAMITE = Mineral.register("wolframite", 1.5F, 6.0F, findExisting("wolframite"));
   public static final Mineral OSMIRIDIUM = Mineral.register("osmiridium", 1.5F, 6.0F, findExisting("osmiridium"));
   public static final Mineral SPERRYLITE = Mineral.register("sperrylite", 1.5F, 6.0F, findExisting("sperrylite"));
   public static final Mineral CINNABAR = Mineral.register("cinnabar", 1.5F, 6.0F, findExisting("cinnabar"));
   public static final Mineral LORANDITE = Mineral.register("lorandite", 1.5F, 6.0F, findExisting("lorandite"));
   public static final Mineral GALENA = Mineral.register("galena", 1.5F, 6.0F, findExisting("galena"));
   public static final Mineral BISMUTHINITE = Mineral.register("bismuthinite", 1.5F, 6.0F, findExisting("bismuthinite"));
   public static final Mineral THORIANITE = Mineral.register("thorianite", 1.5F, 6.0F, findExisting("thorianite"));
   public static final Mineral MITHRILITE = Mineral.register("mithrilite", 1.5F, 6.0F, findExisting("mithrilite"));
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
