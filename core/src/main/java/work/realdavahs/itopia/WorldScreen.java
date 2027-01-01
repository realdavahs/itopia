package work.realdavahs.itopia;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;


public class WorldScreen extends ScreenAdapter {

    public static final float VIEWPORT_WIDTH = 12;
    public static final float VIEWPORT_HEIGHT = 8;

    public static final float MIN_CAMERA_ZOOM = 0.5f;
    public static final float MAX_CAMERA_ZOOM = 2f;

    public Itopia game;
    private final World world;
    private final Player player;
    private final Viewport viewport;

    private Vector2 touchPos = new Vector2();

    public WorldScreen(Itopia game, String worldName) {
        this.game = game;
        world = World.load(worldName);

        player = new Player(world.spawnPoint.x, world.spawnPoint.y);

        viewport = new FitViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT);
    }

    @Override
    public void render(float delta) {
        input(delta);
        logic(delta);
        draw();
    }

    private void input(float delta) {

        if (Gdx.input.isButtonPressed(Input.Buttons.LEFT)) {

            // get the right click cursor position in the drawable client area
            // invert the y direction
            touchPos.set(Gdx.input.getX(), Gdx.input.getY());

            // only proceed block placement if the touch is inside the world viewport gl rectangle
            if (touchPos.x >= viewport.getScreenX() && touchPos.x < viewport.getScreenX() + viewport.getScreenWidth() &&
                touchPos.y >= viewport.getScreenY() && touchPos.y < viewport.getScreenY() + viewport.getScreenHeight()) {

                // prevent stale gl rectangle and camera combined matrix
                viewport.apply();

                // get the cursor position in world units
                touchPos = viewport.unproject(touchPos);

                // prevent putting block outside of world
                if (!world.isOutsideWorld(touchPos)) {
                    world.setTile(MathUtils.floor(touchPos.x), MathUtils.floor(touchPos.y), 1);
                }
            }
        }

        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean scrolled(float amountX, float amountY) {
                OrthographicCamera camera = (OrthographicCamera)viewport.getCamera();
                camera.zoom = MathUtils.clamp(camera.zoom + amountY * 2 * delta,
                    MIN_CAMERA_ZOOM, Math.min(MAX_CAMERA_ZOOM, Math.min(world.width / VIEWPORT_WIDTH, world.height / VIEWPORT_HEIGHT)));

                return true; //event handled
            }
        });
    }

    private void logic(float delta) {
        player.update(delta, world);

        // camera follows the player
        OrthographicCamera camera = (OrthographicCamera)viewport.getCamera();

        float effectiveViewportWidth = VIEWPORT_WIDTH * camera.zoom;
        float effectiveViewportHeight = VIEWPORT_HEIGHT * camera.zoom;

        // clamp the camera position so that it won't render outside the world
        camera.position.set(
            MathUtils.clamp(player.position.x + Player.WIDTH / 2, effectiveViewportWidth / 2, world.width - effectiveViewportWidth / 2),
            MathUtils.clamp(player.position.y + Player.HEIGHT / 2, effectiveViewportHeight / 2, world.height - effectiveViewportHeight / 2),
            0
        );
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);

        viewport.apply();

        OrthographicCamera camera = (OrthographicCamera)viewport.getCamera();

        game.spriteBatch.setProjectionMatrix(camera.combined);

        game.spriteBatch.begin();

        float effectiveViewportWidth = VIEWPORT_WIDTH * camera.zoom;
        float effectiveViewportHeight = VIEWPORT_HEIGHT * camera.zoom;

        game.spriteBatch.draw(game.skyBackgroundTexture,
            camera.position.x - effectiveViewportWidth / 2,
            camera.position.y - effectiveViewportHeight / 2,
            effectiveViewportWidth, effectiveViewportHeight
        );

        // Render each tile in the world
        for (int y = 0; y < world.height; y++) {
            for (int x = 0; x < world.width; x++) {
                TileAtlasData tile = game.tilesAtlas.getTileAtlasData(world.getTileId(x, y));

                if (!tile.isVisible) {
                    continue;
                }

                int col = tile.x;
                int row = tile.y;

                if (tile.isMarchingSquare) {
                    int bitmask =
                        (world.isTopSolid(x, y) ? 8 : 0) |
                            (world.isLeftSolid(x, y) ? 4 : 0) |
                            (world.isBottomSolid(x, y) ? 2 : 0) |
                            (world.isRightSolid(x, y) ? 1 : 0);

                    col += bitmask & 3;
                    row += bitmask >> 2;
                }

                game.spriteBatch.draw(
                    game.tilesAtlas.texture,
                    x, y,
                    1, 1,
                    game.tilesAtlas.regionWidth * col,
                    game.tilesAtlas.regionHeight * row,
                    game.tilesAtlas.regionWidth,
                    game.tilesAtlas.regionHeight,
                    false, false
                );

            }
        }

        player.draw(game.spriteBatch);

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
    public void dispose() {
        super.dispose();
        player.dispose();
    }
}
