package studios.versel.alchemy.fluid;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;
import studios.versel.alchemy.block.MoltenLiquidBlock;

import java.util.Objects;
import java.util.function.Supplier;

public final class MoltenFluidEntrySettings {
    private final String name;
    private final int color;
    private final Supplier<Block> solidBlock;
    private final @Nullable Supplier<Block> flowingBlock;
    private final @Nullable ColoredFluid coloredFluid;
    private final @Nullable Class<? extends MoltenLiquidBlock> blockClass;

    private MoltenFluidEntrySettings(String name, int color, Supplier<Block> solidBlock, @Nullable Supplier<Block> flowingBlock, @Nullable ColoredFluid coloredFluid, @Nullable Class<? extends MoltenLiquidBlock> blockClass) {
        this.name = name;
        this.color = color;
        this.solidBlock = solidBlock;
        this.flowingBlock = flowingBlock;
        this.coloredFluid = coloredFluid;
        this.blockClass = blockClass;
    }

    public String name() {
        return name;
    }

    public int color() {
        return color;
    }

    public Supplier<Block> solidBlock() {
        return solidBlock;
    }

    public @Nullable Supplier<Block> flowingBlock() {
        return flowingBlock;
    }

    public @Nullable ColoredFluid coloredFluid() {
        return coloredFluid;
    }

    public @Nullable Class<? extends MoltenLiquidBlock> blockClass() {
        return blockClass;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (MoltenFluidEntrySettings) obj;
        return Objects.equals(this.name, that.name) &&
                this.color == that.color &&
                Objects.equals(this.solidBlock, that.solidBlock) &&
                Objects.equals(this.flowingBlock, that.flowingBlock) &&
                Objects.equals(this.coloredFluid, that.coloredFluid) &&
                Objects.equals(this.blockClass, that.blockClass);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, color, solidBlock, flowingBlock, coloredFluid, blockClass);
    }

    @Override
    public String toString() {
        return "MoltenFluidEntrySettings[" +
                "name=" + name + ", " +
                "color=" + color + ", " +
                "solidBlock=" + solidBlock + ", " +
                "flowingBlock=" + flowingBlock + ", " +
                "coloredFluid=" + coloredFluid + ", " +
                "blockClass=" + blockClass + ']';
    }

    public static class Builder {
        private String name;
        private int color;
        private Supplier<Block> solidBlock;
        private @Nullable Supplier<Block> flowingBlock = () -> Blocks.COBBLESTONE;
        private @Nullable ColoredFluid coloredFluid = null;
        private @Nullable Class<? extends MoltenLiquidBlock> blockClass = null;

        public static Builder of(String name, int color, Supplier<Block> solidBlock) {
            return new Builder().setName(name).setColor(color).setSolidBlock(solidBlock);
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setColor(int color) {
            this.color = color;
            return this;
        }

        public Builder setSolidBlock(Supplier<Block> solidBlock) {
            this.solidBlock = solidBlock;
            return this;
        }

        public Builder setFlowingBlock(@Nullable Supplier<Block> flowingBlock) {
            this.flowingBlock = flowingBlock;
            return this;
        }

        public Builder setColoredFluid(@Nullable ColoredFluid coloredFluid) {
            this.coloredFluid = coloredFluid;
            return this;
        }

        public Builder setBlockClass(@Nullable Class<? extends MoltenLiquidBlock> blockClass) {
            this.blockClass = blockClass;
            return this;
        }

        public MoltenFluidEntrySettings build() {
            return new MoltenFluidEntrySettings(name, color, solidBlock, flowingBlock, coloredFluid, blockClass);
        }
    }
}

