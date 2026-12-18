package studios.versel.alchemy.client.renderer.utils;

import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public record TextureAtlasCube(
   TextureAtlasCube.CubeTexture north,
   TextureAtlasCube.CubeTexture south,
   TextureAtlasCube.CubeTexture east,
   TextureAtlasCube.CubeTexture west,
   TextureAtlasCube.CubeTexture up,
   TextureAtlasCube.CubeTexture down
) {
   public static TextureAtlasCube fromAtlas(TextureAtlas atlas, ResourceLocation location) {
      TextureAtlasSprite sprite = atlas.getSprite(location);
      TextureAtlasCube.CubeTexture texture = new TextureAtlasCube.CubeTexture(sprite, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F);
      return new TextureAtlasCube(texture, texture, texture, texture, texture, texture);
   }

   public static TextureAtlasCube fromAtlasSided(TextureAtlas atlas, ResourceLocation location) {
      return new TextureAtlasCube(
         createFullTexture(atlas, location.withSuffix("_north")),
         createFullTexture(atlas, location.withSuffix("_south")),
         createFullTexture(atlas, location.withSuffix("_east")),
         createFullTexture(atlas, location.withSuffix("_west")),
         createFullTexture(atlas, location.withSuffix("_up")),
         createFullTexture(atlas, location.withSuffix("_down"))
      );
   }

   public static TextureAtlasCube.CubeTexture createFullTexture(TextureAtlas atlas, ResourceLocation location) {
      return new TextureAtlasCube.CubeTexture(atlas.getSprite(location), 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F);
   }

   public static TextureAtlasCube tube(TextureAtlas atlas, ResourceLocation location, Direction direction) {
      return new TextureAtlasCube(
         direction != Direction.NORTH && direction != Direction.SOUTH
            ? createFullTexture(atlas, location.withSuffix("_side"))
            : createFullTexture(atlas, location.withSuffix("_front")),
         direction != Direction.NORTH && direction != Direction.SOUTH
            ? createFullTexture(atlas, location.withSuffix("_side"))
            : createFullTexture(atlas, location.withSuffix("_front")),
         direction != Direction.EAST && direction != Direction.WEST
            ? createFullTexture(atlas, location.withSuffix("_side"))
            : createFullTexture(atlas, location.withSuffix("_front")),
         direction != Direction.EAST && direction != Direction.WEST
            ? createFullTexture(atlas, location.withSuffix("_side"))
            : createFullTexture(atlas, location.withSuffix("_front")),
         direction != Direction.UP && direction != Direction.DOWN
            ? createFullTexture(atlas, location.withSuffix("_side"))
            : createFullTexture(atlas, location.withSuffix("_front")),
         direction != Direction.UP && direction != Direction.DOWN
            ? createFullTexture(atlas, location.withSuffix("_side"))
            : createFullTexture(atlas, location.withSuffix("_front"))
      );
   }

   public record CubeTexture(TextureAtlasSprite sprite, float u0, float v0, float u1, float v1, float u2, float v2, float u3, float v3) {
   }
}
