package studios.versel.alchemy.client.renderer.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class RenderUtils {
   public static void renderPart(Pose pose, VertexConsumer bufferIn, Vector3f start, Vector3f end, float r, float g, float b, float a) {
      renderPart(pose, bufferIn, start, end, r, g, b, a, 0, 0, 1, 1);
   }

   public static void renderTubeVortex(Pose pose, VertexConsumer bufferIn, Vector3f start, Vector3f end, float r, float g, float b, float a) {
      renderTubeVortex(pose, bufferIn, start, end, r, g, b, a, 0.0F, 0.0F, 1.0F, 1.0F);
   }

   public static void renderPart(
      Pose pose, VertexConsumer bufferIn, Vector3f start, Vector3f end, float r, float g, float b, float a, int u1, int v1, int u2, int v2
   ) {
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(start.y()),
         convert(end.y()),
         convert(end.z()),
         convert(end.z()),
         convert(end.z()),
         convert(end.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         0.0F,
         0.0F,
         1.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(end.y()),
         convert(start.y()),
         convert(start.z()),
         convert(start.z()),
         convert(start.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         0.0F,
         0.0F,
         -1.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(end.x()),
         convert(end.x()),
         convert(end.y()),
         convert(start.y()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         1.0F,
         0.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(start.x()),
         convert(start.y()),
         convert(end.y()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         -1.0F,
         0.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(start.y()),
         convert(start.y()),
         convert(start.z()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         0.0F,
         -1.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(end.y()),
         convert(end.y()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         0.0F,
         1.0F,
         0.0F
      );
   }

   public static void renderPart(
      Pose pose, VertexConsumer bufferIn, Vector3f start, Vector3f end, float r, float g, float b, float a, TextureAtlasCube textures
   ) {
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(start.y()),
         convert(end.y()),
         convert(end.z()),
         convert(end.z()),
         convert(end.z()),
         convert(end.z()),
         r,
         g,
         b,
         a,
         textures.south(),
         0.0F,
         0.0F,
         1.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(end.y()),
         convert(start.y()),
         convert(start.z()),
         convert(start.z()),
         convert(start.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         textures.north(),
         0.0F,
         0.0F,
         -1.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(end.x()),
         convert(end.x()),
         convert(end.y()),
         convert(start.y()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         textures.east(),
         1.0F,
         0.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(start.x()),
         convert(start.y()),
         convert(end.y()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         textures.west(),
         -1.0F,
         0.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(start.y()),
         convert(start.y()),
         convert(start.z()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         r,
         g,
         b,
         a,
         textures.down(),
         0.0F,
         -1.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(end.y()),
         convert(end.y()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         textures.up(),
         0.0F,
         1.0F,
         0.0F
      );
   }

   public static void renderPart(
      Pose pose,
      VertexConsumer bufferIn,
      Vector3f p0,
      Vector3f p1,
      Vector3f p2,
      Vector3f p3,
      Vector3f p4,
      Vector3f p5,
      Vector3f p6,
      Vector3f p7,
      float r,
      float g,
      float b,
      float a,
      TextureAtlasCube textures
   ) {
      renderFace(pose, bufferIn, p0, p1, p5, p4, r, g, b, a, textures.south());
      renderFace(pose, bufferIn, p3, p2, p6, p7, r, g, b, a, textures.north());
      renderFace(pose, bufferIn, p1, p3, p7, p5, r, g, b, a, textures.east());
      renderFace(pose, bufferIn, p2, p0, p4, p6, r, g, b, a, textures.west());
      renderFace(pose, bufferIn, p4, p5, p7, p6, r, g, b, a, textures.up());
      renderFace(pose, bufferIn, p2, p3, p1, p0, r, g, b, a, textures.down());
   }

   public static void renderTubeVortex(
      Pose pose, VertexConsumer bufferIn, Vector3f start, Vector3f end, float r, float g, float b, float a, float u1, float v1, float u2, float v2
   ) {
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(end.x()),
         convert(start.y()),
         convert(end.y()),
         convert(end.z()),
         convert(end.z()),
         convert(end.z()),
         convert(end.z()),
         r,
         g,
         b,
         a,
         u2,
         v1,
         u1,
         v2,
         0.0F,
         0.0F,
         1.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(end.x()),
         convert(start.x()),
         convert(start.y()),
         convert(end.y()),
         convert(start.z()),
         convert(start.z()),
         convert(start.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         0.0F,
         0.0F,
         -1.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(end.x()),
         convert(end.x()),
         convert(start.y()),
         convert(end.y()),
         convert(end.z()),
         convert(start.z()),
         convert(start.z()),
         convert(end.z()),
         r,
         g,
         b,
         a,
         u1,
         v1,
         u2,
         v2,
         1.0F,
         0.0F,
         0.0F
      );
      renderFace(
         pose,
         bufferIn,
         convert(start.x()),
         convert(start.x()),
         convert(start.y()),
         convert(end.y()),
         convert(start.z()),
         convert(end.z()),
         convert(end.z()),
         convert(start.z()),
         r,
         g,
         b,
         a,
         u2,
         v1,
         u1,
         v2,
         -1.0F,
         0.0F,
         0.0F
      );
   }

   public static void renderTubePoly(
      Pose pose, VertexConsumer vertexConsumer, int sides, float radius, float baseHeight, float height, float r, float g, float b, float a
   ) {
      for (int i = 0; i < sides; i++) {
         float alpha = (float)i / sides;
         float alpha1 = (float)(i + 1) / sides;
         float theta = alpha * (float) (Math.PI * 2);
         float theta1 = alpha1 * (float) (Math.PI * 2);
         float x1 = Mth.cos(theta);
         float y1 = Mth.sin(theta);
         float x2 = Mth.cos(theta1);
         float y2 = Mth.sin(theta1);
         vertexConsumer.addVertex(pose, x1 * radius, baseHeight, y1 * radius)
            .setUv(alpha, 0.0F)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, x1, 0.0F, y1);
         vertexConsumer.addVertex(pose, x1 * radius, baseHeight + height, y1 * radius)
            .setUv(alpha, height)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, x1, 0.0F, y1);
         vertexConsumer.addVertex(pose, x2 * radius, baseHeight + height, y2 * radius)
            .setUv(alpha1, height)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, x2, 0.0F, y2);
         vertexConsumer.addVertex(pose, x2 * radius, baseHeight, y2 * radius)
            .setUv(alpha1, 0.0F)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, x2, 0.0F, y2);
      }
   }

   public static void renderTubePolyTrap(
      Pose pose, VertexConsumer vertexConsumer, int sides, float radiusl, float radiush, float baseHeight, float height, float r, float g, float b, float a
   ) {
      renderTubePolyTrap(pose, vertexConsumer, sides, radiusl, radiush, baseHeight, height, r, g, b, a, 0.0F, 0.0F);
   }

   public static void renderTubePolyTrap(
      Pose pose,
      VertexConsumer vertexConsumer,
      int sides,
      float radiusl,
      float radiush,
      float baseHeight,
      float height,
      float r,
      float g,
      float b,
      float a,
      float u,
      float v
   ) {
      for (int i = 0; i < sides; i++) {
         float alpha = (float)i / sides;
         float alpha1 = (float)(i + 1) / sides;
         float theta = alpha * (float) (Math.PI * 2);
         float theta1 = alpha1 * (float) (Math.PI * 2);
         float x1 = Mth.cos(theta);
         float y1 = Mth.sin(theta);
         float x2 = Mth.cos(theta1);
         float y2 = Mth.sin(theta1);
         float slope = height / (radiush - radiusl);
         float perp = -1.0F / slope;
         Vector3f normal1 = new Vector3f(x1, perp, y1);
         Vector3f normal2 = new Vector3f(x2, perp, y2);
         normal1.normalize();
         normal2.normalize();
         vertexConsumer.addVertex(pose, x1 * radiusl, baseHeight, y1 * radiusl)
            .setUv(alpha + u, v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, normal1.x, normal1.y, normal1.z);
         vertexConsumer.addVertex(pose, x1 * radiush, baseHeight + height, y1 * radiush)
            .setUv(alpha + u, height + v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, normal1.x, normal1.y, normal1.z);
         vertexConsumer.addVertex(pose, x2 * radiush, baseHeight + height, y2 * radiush)
            .setUv(alpha1 + u, height + v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, normal2.x, normal2.y, normal2.z);
         vertexConsumer.addVertex(pose, x2 * radiusl, baseHeight, y2 * radiusl)
            .setUv(alpha1 + u, v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, normal2.x, normal2.y, normal2.z);
         vertexConsumer.addVertex(pose, x1 * radiusl, baseHeight, y1 * radiusl)
            .setUv(alpha + u, v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, -normal1.x, -normal1.y, -normal1.z);
         vertexConsumer.addVertex(pose, x2 * radiusl, baseHeight, y2 * radiusl)
            .setUv(alpha1 + u, v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, -normal2.x, -normal2.y, -normal2.z);
         vertexConsumer.addVertex(pose, x2 * radiush, baseHeight + height, y2 * radiush)
            .setUv(alpha1 + u, height + v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, -normal2.x, -normal2.y, -normal2.z);
         vertexConsumer.addVertex(pose, x1 * radiush, baseHeight + height, y1 * radiush)
            .setUv(alpha + u, height + v)
            .setColor(r, g, b, a)
            .setLight(15728880)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setNormal(pose, -normal1.x, -normal1.y, -normal1.z);
      }
   }

   public static void renderLineCube(Pose pose, MultiBufferSource multiBufferSource, Vector3f start, Vector3f end, float r, float g, float b, float a) {
      Vector3f cb = new Vector3f(start.x, start.y, end.z);
      Vector3f cc = new Vector3f(end.x, start.y, end.z);
      Vector3f cd = new Vector3f(end.x, start.y, start.z);
      Vector3f ce = new Vector3f(start.x, end.y, start.z);
      Vector3f cf = new Vector3f(start.x, end.y, end.z);
      Vector3f ch = new Vector3f(end.x, end.y, start.z);
      VertexConsumer vertexConsumer = multiBufferSource.getBuffer(RenderType.lines());
      renderLine(pose, vertexConsumer, start, cb, r, g, b, a);
      renderLine(pose, vertexConsumer, cb, cc, r, g, b, a);
      renderLine(pose, vertexConsumer, cc, cd, r, g, b, a);
      renderLine(pose, vertexConsumer, cd, start, r, g, b, a);
      renderLine(pose, vertexConsumer, ce, cf, r, g, b, a);
      renderLine(pose, vertexConsumer, cf, end, r, g, b, a);
      renderLine(pose, vertexConsumer, end, ch, r, g, b, a);
      renderLine(pose, vertexConsumer, ch, ce, r, g, b, a);
      renderLine(pose, vertexConsumer, start, ce, r, g, b, a);
      renderLine(pose, vertexConsumer, cb, cf, r, g, b, a);
      renderLine(pose, vertexConsumer, cc, end, r, g, b, a);
      renderLine(pose, vertexConsumer, cd, ch, r, g, b, a);
   }

   private static void renderLine(Pose pose, VertexConsumer vertexConsumer, Vector3f start, Vector3f end, float r, float g, float b, float a) {
      float endX = end.x - start.x;
      float endY = end.y - start.y;
      float endZ = end.z - start.z;
      vertexConsumer.addVertex(pose, start.x(), start.y(), start.z()).setColor(r, g, b, a).setNormal(pose, endX, endY, endZ);
      vertexConsumer.addVertex(pose, end.x(), end.y(), end.z()).setColor(r, g, b, a).setNormal(pose, -endX, -endY, -endZ);
   }

   public static void renderLine(PoseStack poseStack, MultiBufferSource multiBufferSource, Vector3f start, Vector3f end, float r, float g, float b, float a) {
      VertexConsumer bufferIn = multiBufferSource.getBuffer(RenderType.lines());
      Matrix4f stackIn = poseStack.last().pose();
      float endX = end.x - start.x;
      float endY = end.y - start.y;
      float endZ = end.z - start.z;
      bufferIn.addVertex(stackIn, start.x(), start.y(), start.z()).setColor(r, g, b, a).setNormal(poseStack.last(), endX, endY, endZ);
      bufferIn.addVertex(stackIn, end.x(), end.y(), end.z()).setColor(r, g, b, a).setNormal(poseStack.last(), -endX, -endY, -endZ);
   }

   public static float convert(float in) {
      return in / 16.0F;
   }

   public static float getY(long time, float partialTicks) {
      float f = (float)time + partialTicks;
      float f1 = (float)Math.sin(f * 0.2F) / 2.0F + 0.5F;
      f1 = (f1 * f1 + f1) * 0.4F;
      return f1 - 1.4F;
   }

   public static void renderFace(
      Pose pose,
      VertexConsumer vertexConsumer,
      float startX,
      float endX,
      float startY,
      float endY,
      float z1,
      float z2,
      float z3,
      float z4,
      float r,
      float g,
      float b,
      float a,
      float u1,
      float v1,
      float u2,
      float v2,
      float nx,
      float ny,
      float nz
   ) {
      vertexConsumer.addVertex(pose, startX, startY, z1)
         .setColor(r, g, b, a)
         .setUv(u1, v1)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, endX, startY, z2)
         .setColor(r, g, b, a)
         .setUv(u2, v1)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, endX, endY, z3)
         .setColor(r, g, b, a)
         .setUv(u2, v2)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, startX, endY, z4)
         .setColor(r, g, b, a)
         .setUv(u1, v2)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, startX, startY, z1)
         .setColor(r, g, b, a)
         .setUv(u1, v1)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
      vertexConsumer.addVertex(pose, startX, endY, z4)
         .setColor(r, g, b, a)
         .setUv(u1, v2)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
      vertexConsumer.addVertex(pose, endX, endY, z3)
         .setColor(r, g, b, a)
         .setUv(u2, v2)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
      vertexConsumer.addVertex(pose, endX, startY, z2)
         .setColor(r, g, b, a)
         .setUv(u2, v1)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
   }

   public static void renderFace(
      Pose pose,
      VertexConsumer vertexConsumer,
      float startX,
      float endX,
      float startY,
      float endY,
      float z1,
      float z2,
      float z3,
      float z4,
      float r,
      float g,
      float b,
      float a,
      TextureAtlasCube.CubeTexture tex,
      float nx,
      float ny,
      float nz
   ) {
      vertexConsumer.addVertex(pose, startX, startY, z1)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u0()), tex.sprite().getV(tex.v0()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, endX, startY, z2)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u1()), tex.sprite().getV(tex.v1()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, endX, endY, z3)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u2()), tex.sprite().getV(tex.v2()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, startX, endY, z4)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u3()), tex.sprite().getV(tex.v3()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, -nx, -ny, -nz);
      vertexConsumer.addVertex(pose, startX, startY, z1)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u0()), tex.sprite().getV(tex.v0()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
      vertexConsumer.addVertex(pose, startX, endY, z4)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u3()), tex.sprite().getV(tex.v3()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
      vertexConsumer.addVertex(pose, endX, endY, z3)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u2()), tex.sprite().getV(tex.v2()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
      vertexConsumer.addVertex(pose, endX, startY, z2)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u1()), tex.sprite().getV(tex.v1()))
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(pose, nx, ny, nz);
   }

   public static void renderFace(
      Pose pose,
      VertexConsumer vertexConsumer,
      Vector3f p0,
      Vector3f p1,
      Vector3f p2,
      Vector3f p3,
      float r,
      float g,
      float b,
      float a,
      TextureAtlasCube.CubeTexture tex
   ) {
      Vector3f edge1 = new Vector3f(p1).sub(p0);
      Vector3f edge2 = new Vector3f(p3).sub(p0);
      Vector3f normal = edge1.cross(edge2).normalize();
      float normalX = normal.x();
      float normalY = normal.y();
      float normalZ = normal.z();
      vertexConsumer.addVertex(pose, p0.x, p0.y, p0.z)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u0()), tex.sprite().getV(tex.v0()))
         .setLight(15728880)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setNormal(pose, normalX, normalY, normalZ);
      vertexConsumer.addVertex(pose, p1.x, p1.y, p1.z)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u1()), tex.sprite().getV(tex.v1()))
         .setLight(15728880)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setNormal(pose, normalX, normalY, normalZ);
      vertexConsumer.addVertex(pose, p2.x, p2.y, p2.z)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u2()), tex.sprite().getV(tex.v2()))
         .setLight(15728880)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setNormal(pose, normalX, normalY, normalZ);
      vertexConsumer.addVertex(pose, p3.x, p3.y, p3.z)
         .setColor(r, g, b, a)
         .setUv(tex.sprite().getU(tex.u3()), tex.sprite().getV(tex.v3()))
         .setLight(15728880)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setNormal(pose, normalX, normalY, normalZ);
   }
}
