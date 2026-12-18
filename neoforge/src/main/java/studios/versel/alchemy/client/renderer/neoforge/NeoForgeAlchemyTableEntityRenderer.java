package studios.versel.alchemy.client.renderer.neoforge;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.extensions.IBlockEntityRendererExtension;
import studios.versel.alchemy.block.entity.AlchemyTableEntity;
import studios.versel.alchemy.client.renderer.AlchemyTableEntityRenderer;

public class NeoForgeAlchemyTableEntityRenderer extends AlchemyTableEntityRenderer {

    public NeoForgeAlchemyTableEntityRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public AABB getRenderBoundingBox(AlchemyTableEntity blockEntity) {
        return AABB.INFINITE;
    }
}