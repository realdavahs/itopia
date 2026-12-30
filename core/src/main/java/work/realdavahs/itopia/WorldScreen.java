package work.realdavahs.itopia;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;


public class WorldScreen extends ScreenAdapter {

    public static final float VIEWPORT_WIDTH = 12;
    public static final float VIEWPORT_HEIGHT = 8;

    public Itopia game;
    private final World world;
    private final Player player;
    private final Viewport viewport;

    public WorldScreen(Itopia game, String worldName) {
        this.game = game;
        world = World.load(worldName);

        player = new Player(world.spawnPoint.x, world.spawnPoint.y);

        viewport = new FitViewport(VIEWPORT_WIDTH, VIEWPORT_HEIGHT);
    }

    @Override
    public void render(float delta) {
        logic(delta);
        draw();
    }

    private void logic(float delta) {
        player.update(delta, world);

        // camera follows the player
        Camera camera = viewport.getCamera();

        // clamp the camera position so that it won't render outside the world
        camera.position.set(
            MathUtils.clamp(player.position.x, VIEWPORT_WIDTH / 2, world.width - VIEWPORT_WIDTH / 2),
            MathUtils.clamp(player.position.y, VIEWPORT_HEIGHT / 2, world.height - VIEWPORT_HEIGHT / 2),
            0
        );
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);

        viewport.apply();

        game.spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        game.spriteBatch.begin();

        game.spriteBatch.draw(game.skyBackgroundTexture,
            viewport.getCamera().position.x - VIEWPORT_WIDTH / 2,
            viewport.getCamera().position.y - VIEWPORT_HEIGHT / 2,
            VIEWPORT_WIDTH, VIEWPORT_HEIGHT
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
