package studios.versel.alchemy.client.renderer.utils;

import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public record TextureAtlasCube(CubeTexture north, CubeTexture south, CubeTexture east, CubeTexture west, CubeTexture up, CubeTexture down) {

    public static TextureAtlasCube fromAtlas(TextureAtlas atlas, ResourceLocation location) {
        TextureAtlasSprite sprite = atlas.getSprite(location);
        CubeTexture texture = new CubeTexture(
                sprite,
                0, 0,
                1, 0,
                1, 1,
                0, 1
        );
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

    public static CubeTexture createFullTexture(TextureAtlas atlas, ResourceLocation location) {
        return new CubeTexture(
                atlas.getSprite(location),
                0, 0,
                1, 0,
                1, 1,
                0, 1
        );
    }


    public static TextureAtlasCube tube(
            TextureAtlas atlas,
            ResourceLocation location,
            Direction direction
    ) {
        return new TextureAtlasCube(
                direction == Direction.NORTH || direction == Direction.SOUTH ? createFullTexture(atlas, location.withSuffix("_front")) : createFullTexture(atlas, location.withSuffix("_side")),
                direction == Direction.NORTH || direction == Direction.SOUTH ? createFullTexture(atlas, location.withSuffix("_front")) : createFullTexture(atlas, location.withSuffix("_side")),
                direction == Direction.EAST || direction == Direction.WEST ? createFullTexture(atlas, location.withSuffix("_front")) : createFullTexture(atlas, location.withSuffix("_side")),
                direction == Direction.EAST || direction == Direction.WEST ? createFullTexture(atlas, location.withSuffix("_front")) : createFullTexture(atlas, location.withSuffix("_side")),
                direction == Direction.UP || direction == Direction.DOWN ? createFullTexture(atlas, location.withSuffix("_front")) : createFullTexture(atlas, location.withSuffix("_side")),
                direction == Direction.UP || direction == Direction.DOWN ? createFullTexture(atlas, location.withSuffix("_front")) : createFullTexture(atlas, location.withSuffix("_side"))
        );
    }


    public record CubeTexture(
            TextureAtlasSprite sprite,
            float u0, float v0,
            float u1, float v1,
            float u2, float v2,
            float u3, float v3
    ) {
    }
}