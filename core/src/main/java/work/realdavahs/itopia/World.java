package work.realdavahs.itopia;

import work.realdavahs.itopia.random.Noise1D;
import work.realdavahs.itopia.random.PerlinNoise1D;
import work.realdavahs.itopia.random.Seeds;

public class World {

    public final int width;
    public final int height;

    public final String name;
    public final long seed;

    private final Noise1D heightNoise;

    private final int[][] tiles;

    public World(int width, int height, String name) {
        this.width = width;
        this.height = height;
        this.name = name;
        seed = Seeds.fromString(name);

        heightNoise = new PerlinNoise1D(seed);

        // initialize world full of air tiles
        tiles = new int[height][width];

        generateTiles();
    }

    private void generateTiles() {

        float terrainBase = height / 3.0f;
        float terrainAmplitude = height / 4.0f;
        float scale = 5f;

        for (int x = 0; x < width; x++) {
            int h = (int)(terrainBase + terrainAmplitude * heightNoise.getNoise(x / scale));
            for (int y = h-1; y >= 0; y--) {
                tiles[y][x] = 1;
            }
        }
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
