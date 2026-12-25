package work.realdavahs.itopia;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Itopia extends Game {

    public static final int DEFAULT_WORLD_WIDTH = 20;
    public static final int DEFAULT_WORLD_HEIGHT = 16;

    public SpriteBatch spriteBatch;
    public Texture skyBackgroundTexture;
    public TilesAtlas tilesAtlas;

    @Override
    public void create() {
        spriteBatch = new SpriteBatch();
        skyBackgroundTexture = new Texture("backgrounds/sky_night.jpg");
        tilesAtlas = TilesAtlas.load();

        World world = new World(DEFAULT_WORLD_WIDTH, DEFAULT_WORLD_HEIGHT, "Itopia");
        WorldScreen screen = new WorldScreen(this, DEFAULT_WORLD_WIDTH, DEFAULT_WORLD_HEIGHT, world);
        setScreen(screen);
    }

    @Override
    public void dispose() {
        super.dispose();
        if (screen != null) {
            screen.dispose();
        }
        spriteBatch.dispose();
        skyBackgroundTexture.dispose();
        tilesAtlas.dispose();
    }
}
