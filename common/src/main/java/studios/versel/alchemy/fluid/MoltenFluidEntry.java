package studios.versel.alchemy.fluid;

import dev.architectury.core.block.ArchitecturyLiquidBlock;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid.Flowing;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid.Source;
import dev.architectury.core.item.ArchitecturyBucketItem;
import dev.architectury.registry.registries.RegistrySupplier;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.MoltenLiquidBlock;
import studios.versel.alchemy.item.ModItems;

public class MoltenFluidEntry {
   private final String name;
   private final int color;
   private final MoltenFluidExtendedAttributes attributes;
   private final RegistrySupplier<Source> molten;
   private final RegistrySupplier<Flowing> moltenFlowing;
   private RegistrySupplier<ArchitecturyLiquidBlock> block;
   private RegistrySupplier<ArchitecturyBucketItem> bucket;
   private final RegistrySupplier<BlockItem> blockItem;

   public MoltenFluidEntry(MoltenFluidEntrySettings settings) {
      this.name = settings.name();
      this.color = settings.color();
      this.attributes = (MoltenFluidExtendedAttributes)new MoltenFluidExtendedAttributes(this::getFlowing, this::getSource, this.color, settings.coloredFluid())
         .bucketItemSupplier(() -> ModItems.asItem(this.bucket))
         .blockSupplier(() -> this.block);
      this.molten = ModFluids.FLUIDS.register("molten_" + this.name, () -> new Source(this.attributes));
      this.moltenFlowing = ModFluids.FLUIDS.register("flowing_molten_" + this.name, () -> new Flowing(this.attributes));
      if (settings.blockClass() == null) {
         this.block = ModBlocks.BLOCKS
            .register(
               "molten_" + this.name,
               () -> new MoltenLiquidBlock(this.molten, settings.solidBlock(), Optional.ofNullable(settings.flowingBlock()), getProperties())
            );
      } else {
         this.block = ModBlocks.BLOCKS
            .register(
               "molten_" + this.name,
               () -> {
                  try {
                     return settings.blockClass()
                        .getConstructor(Supplier.class, Supplier.class, Optional.class, Properties.class)
                        .newInstance(this.molten, settings.solidBlock(), Optional.ofNullable(settings.flowingBlock()), getProperties());
                  } catch (Exception var3) {
                     throw new RuntimeException(var3);
                  }
               }
            );
      }

      this.bucket = ModItems.item("molten_" + this.name + "_bucket", ModItems.bucketItem(this.molten));
      this.blockItem = ModItems.item("molten_" + this.name, ModItems.blockItem(this.block));
   }

   @NotNull
   private static Properties getProperties() {
      return Properties.of()
         .liquid()
         .noLootTable()
         .noCollission()
         .replaceable()
         .pushReaction(PushReaction.DESTROY)
         .sound(SoundType.EMPTY)
         .mapColor(MapColor.COLOR_CYAN)
         .strength(100.0F)
         .lightLevel(state -> 15);
   }

   public Source getSource() {
      return (Source)this.molten.get();
   }

   public Flowing getFlowing() {
      return (Flowing)this.moltenFlowing.get();
   }

   public RegistrySupplier<ArchitecturyLiquidBlock> getBlock() {
      return this.block;
   }

   public RegistrySupplier<ArchitecturyBucketItem> getBucket() {
      return this.bucket;
   }

   public String getName() {
      return this.name;
   }

   public int getColor() {
      return this.color;
   }

   public MoltenFluidAttributes getAttributes() {
      return this.attributes;
   }

   public RegistrySupplier<BlockItem> getBlockItem() {
      return this.blockItem;
   }

   public RegistrySupplier<Source> getMolten() {
      return this.molten;
   }

   public RegistrySupplier<Flowing> getMoltenFlowing() {
      return this.moltenFlowing;
   }
}
