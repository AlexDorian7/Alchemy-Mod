package studios.versel.alchemy.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import studios.versel.alchemy.block.entity.AlchemyPortEntity;
import studios.versel.alchemy.block.entity.AlchemyTableEntity;
import studios.versel.alchemy.block.states.ModBlockProperties;
import studios.versel.alchemy.client.FluidSpriteHelper;
import studios.versel.alchemy.client.renderer.utils.RenderFluidUtils;
import studios.versel.alchemy.client.renderer.utils.RenderUtils;
import studios.versel.alchemy.client.renderer.utils.TextureAtlasCube;
import studios.versel.alchemy.fluid.FluidTank;

public class AlchemyTableEntityRenderer implements BlockEntityRenderer<AlchemyTableEntity> {
   private static final Quaternionf ISO = new Quaternionf().rotateTo(new Vector3f(1.0F).normalize(), new Vector3f(0.0F, 1.0F, 0.0F));
   private final ItemRenderer itemRenderer;
   private final BlockRenderDispatcher blockRenderDispatcher;
   private final Font font;
   private static final TextureAtlas TEXTURES = Minecraft.getInstance().getModelManager().getAtlas(InventoryMenu.BLOCK_ATLAS);

   public AlchemyTableEntityRenderer(Context context) {
      this.itemRenderer = context.getItemRenderer();
      this.blockRenderDispatcher = context.getBlockRenderDispatcher();
      this.font = Minecraft.getInstance().font;
   }

   public void render(
      AlchemyTableEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay
   ) {
      if (blockEntity.getLevel() != null) {
         if ((Boolean)blockEntity.getBlockState().getValue(ModBlockProperties.COMPLETED)) {
            Level level = blockEntity.getLevel();
            FluidTank leftTank = level.getBlockEntity(blockEntity.leftPortPos) instanceof AlchemyPortEntity leftPort ? leftPort.getTank() : null;
            FluidTank rightTank = level.getBlockEntity(blockEntity.rightPortPos) instanceof AlchemyPortEntity rightPort ? rightPort.getTank() : null;
            BlockState state = blockEntity.getBlockState();
            Direction facing = (Direction)state.getValue(HorizontalDirectionalBlock.FACING);
            poseStack.pushPose();
            poseStack.translate(0.5F, 0.5F, 0.5F);
            poseStack.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
            poseStack.translate(-0.5F, -0.5F, -0.5F);
            poseStack.translate(0.0F, 0.0F, -2.0F);
            poseStack.translate(0.5F, 0.5F, 0.5F);
            poseStack.pushPose();
            poseStack.translate(0.0F, 0.0F, -2.0F);
            renderPipe(poseStack, bufferSource, true);
            poseStack.popPose();
            poseStack.pushPose();
            poseStack.translate(2.0F, 0.0F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
            renderPipe(poseStack, bufferSource, false);
            poseStack.popPose();
            poseStack.pushPose();
            poseStack.translate(-2.0F, 0.0F, 0.0F);
            poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
            renderPipe(poseStack, bufferSource, false);
            poseStack.popPose();
            if (blockEntity.getLevel().getBlockEntity(blockEntity.fuelPortPos) != null
               && blockEntity.getLevel().getBlockEntity(blockEntity.fuelPortPos) instanceof AlchemyPortEntity alchemyPortEntity) {
               this.renderFuel(
                  poseStack, bufferSource, blockEntity.getLevel(), blockEntity.getBlockPos(), packedLight, packedOverlay, alchemyPortEntity.getTank()
               );
            }

            this.renderMagicItem(poseStack, bufferSource, blockEntity, packedLight, packedOverlay, partialTick);
            this.renderMagic(poseStack, bufferSource, null, null, packedLight, packedOverlay, null, null);
            this.renderMixingAnimation(poseStack, bufferSource, blockEntity, level, leftTank, rightTank, partialTick);
            poseStack.popPose();
         }
      }
   }

   private void renderMagic(
      PoseStack poseStack,
      MultiBufferSource buffer,
      BlockAndTintGetter level,
      BlockPos pos,
      int packedLight,
      int packedOverlay,
      FluidTank rightTank,
      FluidTank leftTank
   ) {
      poseStack.pushPose();
      poseStack.mulPose(ISO);
      VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.cutout());
      RenderUtils.renderPart(
         poseStack.last(),
         vertexConsumer,
         new Vector3f(-8.0F),
         new Vector3f(8.0F),
         1.0F,
         1.0F,
         1.0F,
         1.0F,
         TextureAtlasCube.fromAtlas(TEXTURES, ResourceLocation.withDefaultNamespace("block/glass"))
      );
      poseStack.popPose();
   }

   private void renderMagicItem(
      PoseStack poseStack, MultiBufferSource buffer, AlchemyTableEntity blockEntity, int packedLight, int packedOverlay, float partialTick
   ) {
      ItemStack stack = blockEntity.getItem(0);
      if (!stack.isEmpty()) {
         float age = (float)(blockEntity.getLevel().getGameTime() % 2000L) + partialTick;
         poseStack.pushPose();
         poseStack.translate(0.0F, 0.25F + 0.05F * Mth.sin(age * 0.2F), 0.0F);
         poseStack.mulPose(Axis.YP.rotationDegrees(age * 2.0F % 360.0F));
         poseStack.scale(0.5F, 0.5F, 0.5F);
         this.itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, packedLight, packedOverlay, poseStack, buffer, blockEntity.getLevel(), 0);
         poseStack.popPose();
      }
   }

   private void renderMixingAnimation(
      PoseStack poseStack,
      MultiBufferSource buffer,
      AlchemyTableEntity blockEntity,
      BlockAndTintGetter level,
      FluidTank leftTank,
      FluidTank rightTank,
      float partialTick
   ) {
      if (blockEntity.isProcessing() && blockEntity.getProcessTime() > 0) {
         float age = (float)(blockEntity.getLevel().getGameTime() % 2000L) + partialTick;
         long elapsed = blockEntity.getLevel().getGameTime() - blockEntity.getProcessStartTick() + 1L;
         float progress = Mth.clamp((float)elapsed / blockEntity.getProcessTime(), 0.0F, 1.0F);
         float fade = 1.0F - Mth.clamp((progress - 0.9F) / 0.1F, 0.0F, 1.0F);
         if (!(fade <= 0.0F)) {
            this.renderStream(poseStack, buffer, level, blockEntity.getBlockPos(), leftTank, age, progress, fade, 0.0F);
            this.renderStream(poseStack, buffer, level, blockEntity.getBlockPos(), rightTank, age, progress, fade, (float) Math.PI);
         }
      }
   }

   private void renderStream(
      PoseStack poseStack, MultiBufferSource buffer, BlockAndTintGetter level, BlockPos pos, FluidTank tank, float age, float progress, float fade, float phase
   ) {
      if (tank != null && !tank.isEmpty()) {
         TextureAtlasSprite sprite = FluidSpriteHelper.getStillSprite(tank.getFluid().getFluid());
         if (sprite != null) {
            int tint = FluidSpriteHelper.getTintColor(tank.getFluid().getFluid(), level, pos);
            float red = ARGB32.red(tint) / 255.0F;
            float green = ARGB32.green(tint) / 255.0F;
            float blue = ARGB32.blue(tint) / 255.0F;
            float alpha = FluidSpriteHelper.getTintAlpha(tint) * 0.85F * fade;
            VertexConsumer consumer = buffer.getBuffer(RenderType.translucent());
            TextureAtlasCube cube = fluidCube(sprite);
            int beads = 8;

            for (int i = 0; i < beads; i++) {
               float f = (i + 0.5F) / beads;
               float angle = age * 0.3F + phase + f * 3.0F;
               float y = -0.45F + f * 0.9F;
               float radius = 0.32F * (1.0F - 0.35F * f) * (1.0F - 0.5F * progress);
               poseStack.pushPose();
               poseStack.translate(Mth.cos(angle) * radius, y, Mth.sin(angle) * radius);
               RenderUtils.renderPart(poseStack.last(), consumer, new Vector3f(-1.5F), new Vector3f(1.5F), red, green, blue, alpha, cube);
               poseStack.popPose();
            }
         }
      }
   }

   private static TextureAtlasCube fluidCube(TextureAtlasSprite sprite) {
      TextureAtlasCube.CubeTexture texture = new TextureAtlasCube.CubeTexture(sprite, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F);
      return new TextureAtlasCube(texture, texture, texture, texture, texture, texture);
   }

   private void renderFuel(
      PoseStack poseStack, MultiBufferSource buffer, BlockAndTintGetter level, BlockPos pos, int packedLight, int packedOverlay, FluidTank fuelTank
   ) {
      poseStack.pushPose();
      poseStack.translate(0.0F, -1.5F, 0.0F);
      int tintColor = FluidSpriteHelper.getTintColor(fuelTank.getFluid().getFluid(), level, pos);
      TextureAtlasSprite stillSprite = FluidSpriteHelper.getStillSprite(fuelTank.getFluid().getFluid());
      TextureAtlasSprite flowSprite = FluidSpriteHelper.getFlowSprite(fuelTank.getFluid().getFluid());
      RenderFluidUtils.renderFluidVolume(
         poseStack,
         buffer,
         stillSprite,
         flowSprite,
         tintColor,
         packedLight,
         packedOverlay,
         -1.5F,
         1.5F,
         0.0F,
         (float)fuelTank.getAmount() / (float)fuelTank.getCapacity(),
         -1.5F,
         1.5F
      );
      poseStack.popPose();
   }

   private void renderScreen(PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
      VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.gui());
      vertexConsumer.addVertex(poseStack.last(), 0.0F, 0.0F, 0.0F).setColor(2130706432).setOverlay(packedOverlay).setLight(packedLight);
      vertexConsumer.addVertex(poseStack.last(), 3.0F, 0.0F, 0.0F).setColor(2130706432).setOverlay(packedOverlay).setLight(packedLight);
      vertexConsumer.addVertex(poseStack.last(), 3.0F, 3.0F, 0.0F).setColor(2130706432).setOverlay(packedOverlay).setLight(packedLight);
      vertexConsumer.addVertex(poseStack.last(), 0.0F, 3.0F, 0.0F).setColor(2130706432).setOverlay(packedOverlay).setLight(packedLight);
      poseStack.pushPose();
      poseStack.translate(0.0, 3.0, 0.001);
      poseStack.scale(0.0625F, -0.0625F, 0.0625F);
      this.font
         .drawInBatch(Component.literal("Alchemy"), 0.0F, 0.0F, -1, false, poseStack.last().pose(), buffer, DisplayMode.NORMAL, packedOverlay, packedLight);
      poseStack.popPose();
   }

   private static void renderPipe(PoseStack poseStack, MultiBufferSource buffer, boolean fuel) {
      VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.solid());
      TextureAtlasCube pipe = fuel
         ? TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath("alchemy", "block/alchemy_pipe_fuel"), Direction.EAST)
         : TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath("alchemy", "block/alchemy_pipe"), Direction.EAST);
      TextureAtlasCube smallPipe = fuel
         ? TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath("alchemy", "block/alchemy_pipe_small_fuel"), Direction.EAST)
         : TextureAtlasCube.tube(TEXTURES, ResourceLocation.fromNamespaceAndPath("alchemy", "block/alchemy_pipe_small"), Direction.EAST);
      poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
      RenderUtils.renderPart(poseStack.last(), vertexConsumer, new Vector3f(-8.0F, -8.0F, -8.0F), new Vector3f(0.0F, 8.0F, 8.0F), 1.0F, 1.0F, 1.0F, 1.0F, pipe);
      RenderUtils.renderPart(
         poseStack.last(), vertexConsumer, new Vector3f(0.0F, -5.0F, -5.0F), new Vector3f(8.0F, 5.0F, 5.0F), 1.0F, 1.0F, 1.0F, 1.0F, smallPipe
      );
   }

   public boolean shouldRenderOffScreen(AlchemyTableEntity blockEntity) {
      return true;
   }

   public int getViewDistance() {
      return BlockEntityRenderer.super.getViewDistance();
   }

   public boolean shouldRender(AlchemyTableEntity blockEntity, Vec3 vec3) {
      return BlockEntityRenderer.super.shouldRender(blockEntity, vec3);
   }

   public AABB getRenderBoundingBox(AlchemyTableEntity blockEntity) {
      BlockPos pos = blockEntity.getBlockPos();
      return new AABB(pos.getX() - 2.0, pos.getY() - 1.0, pos.getZ() - 2.0, pos.getX() + 3.0, pos.getY() + 2.0, pos.getZ() + 3.0);
   }
}
