package work.realdavahs.itopia;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

public class TilesAtlas implements Disposable {

    public static final String PARENT_DIR = "atlases/tiles";
    public static final String DATA_FILENAME = "data.json";
    public static final String TEXTURE_FILENAME = "texture.png";

    public static final String DEFAULT_ATLAS_NAME = "default";

    public final String name;

    public final Texture texture;

    public final int width;
    public final int height;

    public final int regionWidth;
    public final int regionHeight;

    private final TileAtlasData[] tiles;

    private TilesAtlas(
        String name,
        Texture texture,
        int width, int height,
        int regionWidth, int regionHeight,
        TileAtlasData[] tiles
    ) {
        this.name = name;
        this.texture = texture;
        this.width = width;
        this.height = height;
        this.regionWidth = regionWidth;
        this.regionHeight = regionHeight;

        this.tiles = tiles;
    }

    public static TilesAtlas load(String name) {

        Texture texture = new Texture(PARENT_DIR + "/" + name + "/" + TEXTURE_FILENAME);

        JsonValue data = new JsonReader().parse(Gdx.files.internal(PARENT_DIR + "/" + name + "/" + DATA_FILENAME));

        int width = data.getInt("width");
        int height = data.getInt("height");

        int regionWidth = data.getInt("region_width");
        int regionHeight = data.getInt("region_height");

        JsonValue tilesJson = data.get("tiles");

        TileAtlasData[] tiles = new TileAtlasData[tilesJson.size];

        for (JsonValue tileJson = tilesJson.child; tileJson != null; tileJson = tileJson.next) {
            int id = tileJson.getInt("id");
            boolean isVisible = tileJson.getBoolean("is_visible");

            TileAtlasData tile;

            if (isVisible) {
                int x = tileJson.getInt("x");
                int y = tileJson.getInt("y");
                boolean isMarchingSquare = tileJson.getBoolean("is_marching_square");
                tile = TileAtlasData.createVisible(id, x, y, isMarchingSquare);
            } else {
                tile = TileAtlasData.createInvisible(id);
            }
            tiles[id] = tile;
        }

        return new TilesAtlas(
            name, texture,
            width, height,
            regionWidth, regionHeight,
            tiles
        );
    }

    public static TilesAtlas load() {
        return load(DEFAULT_ATLAS_NAME);
    }

    public TileAtlasData getTileAtlasData(int id) {
        return tiles[id];
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
