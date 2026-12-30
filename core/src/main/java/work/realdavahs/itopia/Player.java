package work.realdavahs.itopia;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Disposable;

public class Player implements Disposable {

    public static final float WIDTH = 1;
    public static final float HEIGHT = 1;

    public static final float JUMP_POWER = 10;
    public static final float FALL_ACCELERATION = 20;

    public static final float SPEED = 4;

    public Vector2 position = new Vector2();
    public Vector2 velocity = new Vector2();

    // bounding box relative to the player position
    public final Rectangle aabb = new Rectangle(0.1f, 0, 0.8f, 1);

    public final Texture texture;

    public final Sound jumpSound;

    public boolean facingRight = true;

    public Player(float x, float y) {
        position.x = x;
        position.y = y;
        texture = new Texture(Gdx.files.internal("atlases/player/default/texture.png"));
        jumpSound = Gdx.audio.newSound(Gdx.files.internal("sounds/jump.wav"));
    }

    // implementation gap by priority:
    // airborne logic hasn't been implemented
    // code with hidden assumption that player width and height are 1
    // hardcoded axis-aligned bounding box (AABB)
    public void update(float delta, World world) {

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && !isAirborne(world)) {
            velocity.y += JUMP_POWER;
            jumpSound.play(1f, MathUtils.random(1f, 1.5f), 0);
        }

        velocity.y -= FALL_ACCELERATION * delta;
        float dy = velocity.y * delta;

        // try applying the vertical movement
        // if it hits the world, cancel the vertical velocity
        // and move partially instead so that it precisely bumps the floor / lands on ceiling
        position.y += dy;
        if (hitsWorld(world)) {
            position.y = dy > 0 ?
                MathUtils.floor(position.y) + HEIGHT - aabb.y - aabb.height :
                MathUtils.ceil(position.y) - aabb.y;
            velocity.y = 0;
        }

        float dx = 0;
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            dx = SPEED * delta;
            facingRight = true;
        } else if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            dx = -SPEED * delta;
            facingRight = false;
        }

        // try applying the horizontal movement
        // if it hits the world, move partially instead so that it precisely bumps the left / right tile
        // skip the calculation if no horizontal movement to save idle computation time
        if (dx != 0) {
            position.x += dx;
            if (hitsWorld(world)) {
                position.x = dx > 0 ?
                    MathUtils.floor(position.x) + WIDTH - aabb.x - aabb.width :
                    MathUtils.ceil(position.x) - aabb.x;
            }
        }
    }

    private boolean hitsWorld(World world) {
        return world.isSolid(MathUtils.floor(position.x + aabb.x), MathUtils.floor(position.y + aabb.y)) ||
            world.isSolid(MathUtils.ceil(position.x + aabb.x + aabb.width - 1), MathUtils.floor(position.y + aabb.y)) ||
            world.isSolid(MathUtils.floor(position.x + aabb.x), MathUtils.ceil(position.y + aabb.y + aabb.height - 1)) ||
            world.isSolid(MathUtils.ceil(position.x + aabb.x + aabb.width - 1), MathUtils.ceil(position.y + aabb.y + aabb.height - 1));
    }

    private boolean isAirborne(World world) {
        return !world.isSolid(MathUtils.floor(position.x + aabb.x), MathUtils.ceil(position.y + aabb.y - 1))
            && !world.isSolid(MathUtils.ceil(position.x + aabb.x + aabb.width - 1), MathUtils.ceil(position.y + aabb.y - 1));
    }

    public void draw(SpriteBatch spriteBatch) {
        spriteBatch.draw(texture, position.x, position.y, WIDTH, HEIGHT, 0, 0, texture.getWidth(), texture.getHeight(), !facingRight, false);
    }

    @Override
    public void dispose() {
        texture.dispose();
        jumpSound.dispose();
    }

}
