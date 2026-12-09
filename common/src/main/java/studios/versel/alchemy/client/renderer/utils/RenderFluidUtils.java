package studios.versel.alchemy.client.renderer.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.FastColor;

public class RenderFluidUtils {

    public static void renderFluidVolume(
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            TextureAtlasSprite stillSprite,
            TextureAtlasSprite flowSprite,
            int tint,
            int packedLight,
            int packedOverlay,
            float minX,
            float maxX,
            float minY,
            float maxY,
            float minZ,
            float maxZ
    ) {
        if (maxY <= minY) {
            return;
        }

        float red = FastColor.ARGB32.red(tint) / 255.0F;
        float green = FastColor.ARGB32.green(tint) / 255.0F;
        float blue = FastColor.ARGB32.blue(tint) / 255.0F;
        float alpha = 1; // FastColor.ARGB32.alpha(tint) / 255.0F; // For some reason water gives 0 here

        PoseStack.Pose pose = poseStack.last();

        VertexConsumer consumer = bufferSource.getBuffer(
                RenderType.translucent()
        );

        /*
         * Top face.
         */
        addFluidQuad(
                consumer,
                pose,
                minX, maxY, minZ,
                minX, maxY, maxZ,
                maxX, maxY, maxZ,
                maxX, maxY, minZ,
                stillSprite.getU0(), stillSprite.getV0(),
                stillSprite.getU0(), stillSprite.getV1(),
                stillSprite.getU1(), stillSprite.getV1(),
                stillSprite.getU1(), stillSprite.getV0(),
                red, green, blue, alpha,
                packedLight, packedOverlay,
                0.0F, 1.0F, 0.0F
        );

        /*
         * Bottom face.
         */
        addFluidQuad(
                consumer,
                pose,
                minX, minY, minZ,
                maxX, minY, minZ,
                maxX, minY, maxZ,
                minX, minY, maxZ,
                stillSprite.getU0(), stillSprite.getV0(),
                stillSprite.getU1(), stillSprite.getV0(),
                stillSprite.getU1(), stillSprite.getV1(),
                stillSprite.getU0(), stillSprite.getV1(),
                red, green, blue, alpha,
                packedLight, packedOverlay,
                0.0F, -1.0F, 0.0F
        );

        /*
         * Side faces.
         *
         * Each block of vertical height uses one complete flow texture.
         * The final section uses a proportional portion of the texture.
         */

        // North (-Z).
        renderFlowSide(
                consumer, pose, flowSprite,
                minX, minZ,
                maxX, minZ,
                minY, maxY,
                red, green, blue, alpha,
                packedLight, packedOverlay,
                0.0F, 0.0F, -1.0F
        );

        // South (+Z).
        renderFlowSide(
                consumer, pose, flowSprite,
                maxX, maxZ,
                minX, maxZ,
                minY, maxY,
                red, green, blue, alpha,
                packedLight, packedOverlay,
                0.0F, 0.0F, 1.0F
        );

        // West (-X).
        renderFlowSide(
                consumer, pose, flowSprite,
                minZ, minX,
                maxZ, minX,
                minY, maxY,
                red, green, blue, alpha,
                packedLight, packedOverlay,
                -1.0F, 0.0F, 0.0F
        );

        // East (+X).
        renderFlowSide(
                consumer, pose, flowSprite,
                maxZ, maxX,
                minZ, maxX,
                minY, maxY,
                red, green, blue, alpha,
                packedLight, packedOverlay,
                1.0F, 0.0F, 0.0F
        );
    }

    private static void renderFlowSide(
            VertexConsumer consumer,
            PoseStack.Pose pose,
            TextureAtlasSprite sprite,
            float startHorizontal,
            float startFixed,
            float endHorizontal,
            float endFixed,
            float minY,
            float maxY,
            float red,
            float green,
            float blue,
            float alpha,
            int packedLight,
            int packedOverlay,
            float normalX,
            float normalY,
            float normalZ
    ) {
        float minU = sprite.getU0();
        float minV = sprite.getV0();

        // Sample only the first 16x16 pixels of the 32x32 sprite.
        float maxU = minU + (sprite.getU1() - minU) * 0.5F;
        float maxV = minV + (sprite.getV1() - minV) * 0.5F;

        // Determine the actual width of the face.
        float horizontalWidth = Math.abs(endHorizontal - startHorizontal);

        if (horizontalWidth <= 0.0F) {
            return;
        }

        // Repeat the texture vertically once per face-width world units.
        float currentY = minY;

        while (currentY < maxY) {
            float sectionHeight = Math.min(horizontalWidth, maxY - currentY);
            float nextY = currentY + sectionHeight;

            // Scale V according to the section's height.
            float sectionV = (maxV - minV) * (sectionHeight / horizontalWidth);

            // Flip V vertically.
            float bottomV = minV + sectionV;
            float topV = minV;

            float x1;
            float z1;
            float x2;
            float z2;

            if (normalX != 0.0F) {
                x1 = startFixed;
                z1 = startHorizontal;
                x2 = endFixed;
                z2 = endHorizontal;
            } else {
                x1 = startHorizontal;
                z1 = startFixed;
                x2 = endHorizontal;
                z2 = endFixed;
            }

            if (normalX != 0.0F) {
                addFluidQuad(
                        consumer,
                        pose,
                        x2, currentY, z2,
                        x2, nextY, z2,
                        x1, nextY, z1,
                        x1, currentY, z1,
                        maxU, bottomV,
                        maxU, topV,
                        minU, topV,
                        minU, bottomV,
                        red, green, blue, alpha,
                        packedLight, packedOverlay,
                        normalX, normalY, normalZ
                );
            } else {
                addFluidQuad(
                        consumer,
                        pose,
                        x1, currentY, z1,
                        x1, nextY, z1,
                        x2, nextY, z2,
                        x2, currentY, z2,
                        minU, bottomV,
                        minU, topV,
                        maxU, topV,
                        maxU, bottomV,
                        red, green, blue, alpha,
                        packedLight, packedOverlay,
                        normalX, normalY, normalZ
                );
            }

            currentY = nextY;
        }
    }

    private static void addFluidQuad(
            VertexConsumer consumer,
            PoseStack.Pose pose,
            float x1, float y1, float z1,
            float x2, float y2, float z2,
            float x3, float y3, float z3,
            float x4, float y4, float z4,
            float u1, float v1,
            float u2, float v2,
            float u3, float v3,
            float u4, float v4,
            float red,
            float green,
            float blue,
            float alpha,
            int packedLight,
            int packedOverlay,
            float normalX,
            float normalY,
            float normalZ
    ) {
        consumer.addVertex(pose, x1, y1, z1)
                .setColor(red, green, blue, alpha)
                .setUv(u1, v1)
                .setOverlay(packedOverlay)
                .setLight(packedLight)
                .setNormal(pose, normalX, normalY, normalZ);

        consumer.addVertex(pose, x2, y2, z2)
                .setColor(red, green, blue, alpha)
                .setUv(u2, v2)
                .setOverlay(packedOverlay)
                .setLight(packedLight)
                .setNormal(pose, normalX, normalY, normalZ);

        consumer.addVertex(pose, x3, y3, z3)
                .setColor(red, green, blue, alpha)
                .setUv(u3, v3)
                .setOverlay(packedOverlay)
                .setLight(packedLight)
                .setNormal(pose, normalX, normalY, normalZ);

        consumer.addVertex(pose, x4, y4, z4)
                .setColor(red, green, blue, alpha)
                .setUv(u4, v4)
                .setOverlay(packedOverlay)
                .setLight(packedLight)
                .setNormal(pose, normalX, normalY, normalZ);

    }
}
