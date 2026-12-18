package studios.versel.alchemy.element;

import dev.architectury.registry.registries.RegistrySupplier;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.item.ModItems;

public final class Mineral {
   private static final ArrayList<Mineral> registry = new ArrayList<>();
   private final String name;
   private final float hardness;
   private final float blastResistance;
   private final int color;
   private final Optional<Supplier<Block>> block;
   @Nullable
   private final Supplier<Block> ownBlock;

   private Mineral(String name, float hardness, float blastResistance, int color, Optional<Supplier<Block>> block) {
      this.name = name;
      this.hardness = hardness;
      this.blastResistance = blastResistance;
      this.color = color;
      if (block.isPresent() && block.get().get() != null) {
         this.block = block;
         this.ownBlock = null;
      } else {
         this.ownBlock = this.registerBlock();
         Supplier<Block> search = block.orElse(() -> Minerals.findBlock(name));
         this.block = Optional.of(() -> {
            Block found = search.get();
            return found != null ? found : this.ownBlock.get();
         });
      }
   }

   @Nullable
   public Supplier<Block> ownBlock() {
      return this.ownBlock;
   }

   private Supplier<Block> registerBlock() {
      RegistrySupplier<Block> block = ModBlocks.BLOCKS
         .register(
            this.name,
            () -> new Block(
               Properties.of()
                  .mapColor(MapColor.STONE)
                  .instrument(NoteBlockInstrument.BASEDRUM)
                  .requiresCorrectToolForDrops()
                  .sound(SoundType.STONE)
                  .strength(this.hardness, this.blastResistance)
            )
         );
      ModItems.item(this.name, ModItems.blockItem(block));
      return block;
   }

   public static Mineral register(String name, float hardness, float blastResistance, int color, @Nullable Supplier<Block> existingBlock) {
      Mineral mineral = new Mineral(name, hardness, blastResistance, color, Optional.ofNullable(existingBlock));
      registry.add(mineral);
      return mineral;
   }

   public String name() {
      return this.name;
   }

   public float hardness() {
      return this.hardness;
   }

   public float blastResistance() {
      return this.blastResistance;
   }

   public int color() {
      return this.color;
   }

   public Optional<Supplier<Block>> block() {
      return this.block;
   }

   @Override
   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else if (obj != null && obj.getClass() == this.getClass()) {
         Mineral that = (Mineral)obj;
         return Objects.equals(this.name, that.name)
            && Float.floatToIntBits(this.hardness) == Float.floatToIntBits(that.hardness)
            && Float.floatToIntBits(this.blastResistance) == Float.floatToIntBits(that.blastResistance)
            && Objects.equals(this.block, that.block);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.name, this.hardness, this.blastResistance, this.block);
   }

   @Override
   public String toString() {
      return "Mineral[name=" + this.name + ", hardness=" + this.hardness + ", blastResistance=" + this.blastResistance + ", color=" + Integer.toHexString(this.color) + ", block=" + this.block + "]";
   }

   public static List<Mineral> getRegistry() {
      return registry;
   }
}
