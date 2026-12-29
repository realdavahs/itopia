package work.realdavahs.itopia;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player {

    public static final float WIDTH = 1;
    public static final float HEIGHT = 1;

    public static final float SPEED = 4;

    public float x;
    public float y;

    public final Texture texture;

    public boolean facingRight = true;

    public Player(float x, float y) {
        this.x = x;
        this.y = y;
        texture = new Texture(Gdx.files.internal("atlases/player/default/texture.png"));
    }

    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            x += SPEED * delta;
            facingRight = true;
        } else if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            x -= SPEED * delta;
            facingRight = false;
        }
    }

    public void draw(SpriteBatch spriteBatch) {
        spriteBatch.draw(texture, x, y, WIDTH, HEIGHT, 0, 0, texture.getWidth(), texture.getHeight(), !facingRight, false);
    }


}
