package studios.versel.alchemy.fluid;

import dev.architectury.core.block.ArchitecturyLiquidBlock;
import dev.architectury.core.fluid.ArchitecturyFlowingFluid;
import dev.architectury.core.item.ArchitecturyBucketItem;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.MoltenLiquidBlock;
import studios.versel.alchemy.item.ModItems;

import java.util.Optional;
import java.util.function.Supplier;

public class MoltenFluidEntry {

    private final String name;
    private final int color;

    private final MoltenFluidExtendedAttributes attributes;

    private final RegistrySupplier<ArchitecturyFlowingFluid.Source> molten;
    private final RegistrySupplier<ArchitecturyFlowingFluid.Flowing> moltenFlowing;
    private RegistrySupplier<ArchitecturyLiquidBlock> block;
    private RegistrySupplier<ArchitecturyBucketItem> bucket;
    private final RegistrySupplier<BlockItem> blockItem;

    public MoltenFluidEntry(MoltenFluidEntrySettings settings) {
        this.name = settings.name();
        this.color = settings.color();

        attributes = (MoltenFluidExtendedAttributes) new MoltenFluidExtendedAttributes(this::getFlowing, this::getSource, this.color, settings.coloredFluid()).bucketItemSupplier(() -> ModItems.asItem(bucket)).blockSupplier(() -> block);

        molten = ModFluids.FLUIDS.register("molten_" + name, () -> new ArchitecturyFlowingFluid.Source(attributes));
        moltenFlowing = ModFluids.FLUIDS.register("flowing_molten_" + name, () -> new ArchitecturyFlowingFluid.Flowing(attributes));

        if (settings.blockClass() == null) {
            block = ModBlocks.BLOCKS.register(
                    "molten_" + name,
                    () -> new MoltenLiquidBlock(
                            molten,
                            settings.solidBlock(),
                            Optional.ofNullable(settings.flowingBlock()),
                            getProperties()
                    )
            );
        } else {
            block = ModBlocks.BLOCKS.register(
                    "molten_" + name,
                    () -> {
                        try {
                            return settings.blockClass().getConstructor(Supplier.class, Supplier.class, Optional.class, BlockBehaviour.Properties.class).newInstance(molten,
                                    settings.solidBlock(),
                                    Optional.ofNullable(settings.flowingBlock()),
                                    getProperties());
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
            );
        }
        bucket = ModItems.item("molten_" + name + "_bucket" , ModItems.bucketItem(molten));
        blockItem = ModItems.item("molten_" + name , ModItems.blockItem(block));

    }

    private static BlockBehaviour.@NotNull Properties getProperties() {
        return BlockBehaviour.Properties.of()
                .liquid()
                .noLootTable()
                .noCollission()
                .replaceable()
                .pushReaction(PushReaction.DESTROY)
                .sound(SoundType.EMPTY)
                .mapColor(MapColor.COLOR_CYAN)
                .strength(100)
                .lightLevel(state -> 15);
    }

    public ArchitecturyFlowingFluid.Source getSource() {
        return molten.get();
    }
    public ArchitecturyFlowingFluid.Flowing getFlowing() {
        return moltenFlowing.get();
    }

    public RegistrySupplier<ArchitecturyLiquidBlock> getBlock() {
        return block;
    }

    public RegistrySupplier<ArchitecturyBucketItem> getBucket() {
        return bucket;
    }

    public String getName() {
        return name;
    }

    public int getColor() {
        return color;
    }

    public MoltenFluidAttributes getAttributes() {
        return attributes;
    }

    public RegistrySupplier<BlockItem> getBlockItem() {
        return blockItem;
    }

    public RegistrySupplier<ArchitecturyFlowingFluid.Source> getMolten() {
        return molten;
    }

    public RegistrySupplier<ArchitecturyFlowingFluid.Flowing> getMoltenFlowing() {
        return moltenFlowing;
    }
}
