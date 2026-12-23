package work.realdavahs.itopia;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Itopia extends Game {

    public Texture tilesAtlasTexture;
    public SpriteBatch spriteBatch;

    @Override
    public void create() {

        spriteBatch = new SpriteBatch();
        tilesAtlasTexture = new Texture("atlases/default/tiles/texture.png");

        setScreen(new FirstScreen(this));
    }
}
