package work.realdavahs.itopia;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

// TODO:
// * Implement marching square autotiling when drawing a tile based on adjacency query on the 2d array
// * Redefine the array filling algorithm with perlin noise

/** First screen of the application. Displayed after the application is created. */
public class World implements Screen {

    public Itopia game;
    public Viewport viewport;
    public TilesAtlas tilesAtlas;

    public Texture skyBackgroundTexture;

    public int worldWidth, worldHeight;
    private final int[][] tiles;

    public World(Itopia game, int worldWidth, int worldHeight) {

        this.game = game;

        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;

        tiles = new int[worldHeight][worldWidth];

        populateTiles();

        this.viewport = new FitViewport(worldWidth, worldHeight);
        this.tilesAtlas = TilesAtlas.load();

        skyBackgroundTexture = new Texture("backgrounds/sky_night.jpg");
    }

    private void populateTiles() {
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < worldWidth; x++) {
                tiles[y][x] = 1;
            }
        }
    }

    @Override
    public void show() {
        // Prepare your screen here.
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(Color.BLACK);

        viewport.apply();

        game.spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        game.spriteBatch.begin();

        game.spriteBatch.draw(skyBackgroundTexture,
            0, 0,
            this.viewport.getWorldWidth(),
            this.viewport.getWorldHeight()
        );

        for (int y = 0; y < worldHeight; y++) {
            for (int x = 0; x < worldWidth; x++) {
                TileAtlasData tile = tilesAtlas.getTileAtlasData(tiles[y][x]);

                if (!tile.isVisible) {
                    continue;
                }

                game.spriteBatch.draw(
                    tilesAtlas.texture,
                    x, y,
                    1, 1,
                    tilesAtlas.regionWidth * tile.x,
                    tilesAtlas.regionHeight * tile.y,
                    tilesAtlas.regionWidth,
                    tilesAtlas.regionHeight,
                    false, false
                );

            }
        }

        game.spriteBatch.end();

    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;

        viewport.update(width, height, true);
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
        // Destroy screen's assets here.
    }
}
