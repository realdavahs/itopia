package work.realdavahs.itopia;

import com.badlogic.gdx.math.MathUtils;

public class World {
    public final int width;
    public final int height;

    private final int[][] tiles;

    private World(int width, int height, int[][] tiles) {
        this.width = width;
        this.height = height;
        this.tiles = tiles;
    }

    public static World generate(int width, int height) {

        int[][] tiles = new int[height][width];

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = 1;
            }
        }

        for (int x = 0; x < width; x++) {
            tiles[3][x] = MathUtils.randomBoolean() ? 1 : 0;
        }
        return new World(width, height, tiles);
    }

    public int getTileId(int x, int y) {
        return tiles[y][x];
    }

    public boolean isRightSolid(int x, int y) {
        return x >= (width - 1) || tiles[y][x+1] != 0;
    }

    public boolean isLeftSolid(int x, int y) {
        return x <= 0 || tiles[y][x-1] != 0;
    }

    public boolean isTopSolid(int x, int y) {
        return y >= (height - 1) || tiles[y+1][x] != 0;
    }

    public boolean isBottomSolid(int x, int y) {
        return y <= 0 || tiles[y-1][x] != 0;
    }


}
