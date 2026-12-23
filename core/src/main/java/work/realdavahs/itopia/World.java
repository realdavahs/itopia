package work.realdavahs.itopia;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

/** First screen of the application. Displayed after the application is created. */
public class World implements Screen {

    public Itopia game;
    public Viewport viewport;
    public TilesAtlas tilesAtlas;

    public Texture skyBackgroundTexture;

    public World(Itopia game, int worldWidth, int worldHeight) {
        this.game = game;
        this.viewport = new FitViewport(worldWidth, worldHeight);
        this.tilesAtlas = TilesAtlas.load();

        skyBackgroundTexture = new Texture("backgrounds/sky_night.jpg");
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

        TileAtlasData dirt = tilesAtlas.getTileAtlasData(1);

        game.spriteBatch.draw(
            tilesAtlas.texture,
            0, 0,
            1, 1,
            tilesAtlas.regionWidth * dirt.x,
            tilesAtlas.regionHeight * dirt.y,
            tilesAtlas.regionWidth, tilesAtlas.regionHeight,
            false, false
        );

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
