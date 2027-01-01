package work.realdavahs.itopia;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.RandomXS128;
import com.badlogic.gdx.math.Vector2;
import work.realdavahs.itopia.random.Noise1D;
import work.realdavahs.itopia.random.PerlinNoise1D;
import work.realdavahs.itopia.random.Seeds;

public final class World {

    public final String name;

    public final int width;
    public final int height;

    private final int[][] tiles;

    public Vector2 spawnPoint;

    private World(String name, int width, int height, int[][] tiles, Vector2 spawnPoint) {
        this.name = name;
        this.width = width;
        this.height = height;
        this.tiles = tiles;
        this.spawnPoint = spawnPoint;
    }

    public static World generate(String name) {
        long seed = Seeds.fromString(name);

        RandomXS128 prng = new RandomXS128(seed);

        int minimumWidth = ItopiaConfig.AVERAGE_WORLD_WIDTH - ItopiaConfig.WORLD_WIDTH_MAX_DEVIATION;
        int width = minimumWidth + prng.nextInt(2 * ItopiaConfig.WORLD_WIDTH_MAX_DEVIATION + 1);

        int minimumHeight = ItopiaConfig.AVERAGE_WORLD_HEIGHT - ItopiaConfig.WORLD_HEIGHT_MAX_DEVIATION;
        int height = minimumHeight + prng.nextInt(2 * ItopiaConfig.WORLD_HEIGHT_MAX_DEVIATION + 1);

        int[][] tiles = generateTiles(width, height, seed);

        // choose randomly the world spawn x position based on world seed
        int spawnPosX = prng.nextInt(width);

        // find the first air tile bottom-up with given x position
        int spawnPosY = 0;
        for (int y = 0; y < height; y++) {
            if (tiles[y][spawnPosX] == 0) {
                spawnPosY = y;
                break;
            }
        }

        return new World(name, width, height, tiles, new Vector2(spawnPosX, spawnPosY));
    }

    public static World load(String name) {
        // implemented soon: load the world from disk

        // if the world does not exist, generate world instead
        return generate(name);
    }

    private static int[][] generateTiles(int width, int height, long seed) {

        Noise1D heightNoise = new PerlinNoise1D(seed);

        float terrainBase = height / 3.0f;
        float terrainAmplitude = height / 4.0f;
        float scale = 5f;

        int[][] tiles = new int[height][width];

//        for (int y = 0; y < height; y++) {
//            if (y == 4 || y == 5) continue;
//            for (int x = 0; x < width; x++) {
//                tiles[y][x] = 1;
//            }
//        }

        for (int x = 0; x < width; x++) {
            int h = (int)(terrainBase + terrainAmplitude * heightNoise.getNoise(x / scale));
            for (int y = h-1; y >= 0; y--) {
                tiles[y][x] = 1;
            }
        }

        return tiles;
    }

    public int getTileId(int x, int y) {
        return tiles[y][x];
    }

    public void setTile(int x, int y, int id) {
        tiles[y][x] = id;
    }

    public boolean isOutsideWorld(float x, float y) {
        return x < 0 || x >= width || y < 0 || y >= height;
    }

    public boolean isOutsideWorld(Vector2 pos) {
        return isOutsideWorld(pos.x, pos.y);
    }

    public boolean isSolid(int x, int y) {
        if (isOutsideWorld(x, y)) return true;
        return tiles[y][x] != 0;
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
