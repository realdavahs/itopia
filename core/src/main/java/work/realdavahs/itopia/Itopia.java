package work.realdavahs.itopia;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Itopia extends Game {

    public static final int DEFAULT_WORLD_WIDTH = 20;
    public static final int DEFAULT_WORLD_HEIGHT = 16;

    public SpriteBatch spriteBatch;

    @Override
    public void create() {
        spriteBatch = new SpriteBatch();
        setScreen(new WorldScreen(this, DEFAULT_WORLD_WIDTH, DEFAULT_WORLD_HEIGHT));
    }

    @Override
    public void dispose() {
        super.dispose();
        if (screen != null) {
            screen.dispose();
        }
        spriteBatch.dispose();
    }
}
