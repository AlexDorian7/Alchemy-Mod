package studios.versel.alchemy.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.architectury.fluid.FluidStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import studios.versel.alchemy.Constants;
import studios.versel.alchemy.block.ModBlocks;
import studios.versel.alchemy.block.entity.AlchemyPortEntity;
import studios.versel.alchemy.block.entity.AlchemyTableEntity;
import studios.versel.alchemy.block.entity.FoundryBlockEntity;
import studios.versel.alchemy.block.entity.FoundryPortEntity;
import studios.versel.alchemy.block.states.ModBlockProperties;
import studios.versel.alchemy.client.FluidSpriteHelper;
import studios.versel.alchemy.client.renderer.utils.RenderFluidUtils;
import studios.versel.alchemy.client.renderer.utils.RenderUtils;
import studios.versel.alchemy.client.renderer.utils.TextureAtlasCube;
import studios.versel.alchemy.fluid.FluidTank;
import studios.versel.alchemy.fluid.ModFluids;

import java.util.function.Supplier;

public class AlchemyTableEntityRenderer
        implements BlockEntityRenderer<AlchemyTableEntity> {

    private static final Quaternionf ISO = new Quaternionf().rotateTo(new Vector3f(1).normalize(), new Vector3f(0,1,0));


    private final ItemRenderer itemRenderer;
    private final BlockRenderDispatcher blockRenderDispatcher;

    private final Font font;

    private static final TextureAtlas TEXTURES = Minecraft.getInstance().getModelManager().getAtlas(InventoryMenu.BLOCK_ATLAS);



    public AlchemyTableEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
        blockRenderDispatcher = context.getBlockRenderDispatcher();

        font = Minecraft.getInstance().font;
    }

    @Override
    public void render(
            AlchemyTableEntity blockEntity,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            int packedOverlay
    ) {
        if (blockEntity.getLevel() == null) {
            return;
        }

        if (!blockEntity.getBlockState().getValue(ModBlockProperties.COMPLETED)) return;

        BlockState state = blockEntity.getBlockState();
        Direction facing = state.getValue(HorizontalDirectionalBlock.FACING);

        poseStack.pushPose();

        // Move origin to the table's center.
        poseStack.translate(0.5F, 0.5F, 0.5F);
        // Rotate the assembly to match the table's facing.
        poseStack.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
        // Move origin back to the table's bottom corner.
        poseStack.translate(-0.5F, -0.5F, -0.5F);

        poseStack.translate(0, 0, -2); // translate to structure center
        poseStack.translate(0.5F, 0.5F, 0.5F);

        poseStack.pushPose();
        poseStack.translate(0, 0, -2);
        renderPipe(poseStack, bufferSource, true);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(2, 0, 0);
        poseStack.mulPose(Axis.YP.rotationDegrees(-90));
        renderPipe(poseStack, bufferSource, false);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(-2, 0, 0);
        poseStack.mulPose(Axis.YP.rotationDegrees(90));
        renderPipe(poseStack, bufferSource, false);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(0, 0, 2);
        poseStack.mulPose(Axis.YP.rotationDegrees(90));
        VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.solid());
        TextureAtlasCube pipe = TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "block/alchemy_control_panel"), Direction.EAST);
        RenderUtils.renderPart(poseStack.last(), vertexConsumer, new Vector3f(0, -24, -24), new Vector3f(8, 24, 24), 1, 1, 1, 1, pipe);
        poseStack.popPose();

        if (blockEntity.getLevel().getBlockEntity(blockEntity.fuelPortPos) != null && blockEntity.getLevel().getBlockEntity(blockEntity.fuelPortPos) instanceof AlchemyPortEntity alchemyPortEntity)
            renderFuel(poseStack, bufferSource, blockEntity.getLevel(), blockEntity.getBlockPos(), packedLight, packedOverlay, alchemyPortEntity.getTank());

        renderMagic(poseStack, bufferSource, null, null, packedLight, packedOverlay, null, null);

        poseStack.pushPose();
        poseStack.translate(-1.5f, -1.5f, 2.125);
        renderScreen(poseStack, bufferSource, packedLight, packedOverlay);
        poseStack.popPose();

        poseStack.popPose();

    }

    private void renderMagic(PoseStack poseStack, MultiBufferSource buffer, BlockAndTintGetter level, BlockPos pos, int packedLight, int packedOverlay, FluidTank rightTank, FluidTank leftTank) {
        poseStack.pushPose();
        poseStack.mulPose(ISO);
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.translucent());
        RenderUtils.renderPart(poseStack.last(), vertexConsumer, new Vector3f(-8), new Vector3f(8), 1, 1, 1, 1, TextureAtlasCube.fromAtlas(TEXTURES, ResourceLocation.withDefaultNamespace("block/glass")));

        poseStack.popPose();
    }

    private void renderFuel(PoseStack poseStack, MultiBufferSource buffer, BlockAndTintGetter level, BlockPos pos, int packedLight, int packedOverlay, FluidTank fuelTank) {
        poseStack.pushPose();
        poseStack.translate(0, -1.5f, 0); // move to bottom middle of glass
        int tintColor = FluidSpriteHelper.getTintColor(fuelTank.getFluid().getFluid(), level, pos);
        TextureAtlasSprite stillSprite = FluidSpriteHelper.getStillSprite(fuelTank.getFluid().getFluid());
        TextureAtlasSprite flowSprite = FluidSpriteHelper.getFlowSprite(fuelTank.getFluid().getFluid());
        RenderFluidUtils.renderFluidVolume(poseStack, buffer, stillSprite, flowSprite, tintColor, packedLight, packedOverlay, -1.5f, 1.5f, 0, (float) fuelTank.getAmount() / fuelTank.getCapacity(), -1.5f, 1.5f);
        poseStack.popPose();
    }

    private void renderScreen(PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.gui());
        vertexConsumer.addVertex(poseStack.last(), 0,0,0).setColor(0x7F000000).setOverlay(packedOverlay).setLight(packedLight); // render black rect
        vertexConsumer.addVertex(poseStack.last(), 3,0,0).setColor(0x7F000000).setOverlay(packedOverlay).setLight(packedLight);
        vertexConsumer.addVertex(poseStack.last(), 3,3,0).setColor(0x7F000000).setOverlay(packedOverlay).setLight(packedLight);
        vertexConsumer.addVertex(poseStack.last(), 0,3,0).setColor(0x7F000000).setOverlay(packedOverlay).setLight(packedLight);

        poseStack.pushPose();
        poseStack.translate(0,3,0.001);
        poseStack.scale(1/16f, -1/16f, 1/16f);
        font.drawInBatch(Component.literal("Alchemy"), 0, 0, 0xFFFFFFFF, false, poseStack.last().pose(), buffer, Font.DisplayMode.NORMAL, packedOverlay, packedLight);
        poseStack.popPose();
    }

    private static void renderPipe(PoseStack poseStack, MultiBufferSource buffer, boolean fuel) {
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.solid());
        TextureAtlasCube pipe = fuel ? TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "block/alchemy_pipe_fuel"), Direction.EAST) : TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "block/alchemy_pipe"), Direction.EAST);
        TextureAtlasCube smallPipe = fuel ? TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "block/alchemy_pipe_small_fuel"), Direction.EAST) : TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "block/alchemy_pipe_small"), Direction.EAST);
        poseStack.mulPose(Axis.YP.rotationDegrees(90));
        RenderUtils.renderPart(poseStack.last(), vertexConsumer, new Vector3f(-8, -8, -8), new Vector3f(0, 8, 8), 1, 1, 1, 1, pipe);
        RenderUtils.renderPart(poseStack.last(), vertexConsumer, new Vector3f(0, -5, -5), new Vector3f(8, 5, 5), 1, 1, 1, 1, smallPipe);

    }


    @Override
    public boolean shouldRenderOffScreen(AlchemyTableEntity blockEntity) {
        return true;
    }

    @Override
    public int getViewDistance() {
        return BlockEntityRenderer.super.getViewDistance();
    }

    @Override
    public boolean shouldRender(AlchemyTableEntity blockEntity, Vec3 vec3) {
        return BlockEntityRenderer.super.shouldRender(blockEntity, vec3);
    }

    // For neoforge
    public AABB getRenderBoundingBox(AlchemyTableEntity blockEntity) {
        BlockPos pos = blockEntity.getBlockPos();

        return new AABB(
                pos.getX() - 2.0D,
                pos.getY() - 1.0D,
                pos.getZ() - 2.0D,
                pos.getX() + 3.0D,
                pos.getY() + 2.0D,
                pos.getZ() + 3.0D
        );
    }
}