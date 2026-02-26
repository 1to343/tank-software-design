package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.graphics.GameFieldGraphics;
import ru.mipt.bit.platformer.graphics.TankGraphics;
import ru.mipt.bit.platformer.graphics.TreeObstacleGraphics;
import ru.mipt.bit.platformer.input.GdxKeyState;
import ru.mipt.bit.platformer.input.KeyboardButtonHandler;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.MovementEnvironment;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.List;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {

    private static final float MOVEMENT_SPEED = 0.4f;
    private static final int LEVEL_WIDTH = 10;
    private static final int LEVEL_HEIGHT = 8;
    private static final GridPoint2 INITIAL_PLAYER_COORDINATES = new GridPoint2(1, 1);
    private static final GridPoint2 TREE_COORDINATES = new GridPoint2(1, 3);

    private Batch batch;
    private MovementEnvironment movementEnvironment;
    private GameFieldGraphics gameFieldGraphics;
    private Tank playerTank;
    private TankGraphics playerTankGraphics;
    private TreeObstacle treeObstacle;
    private TreeObstacleGraphics treeObstacleGraphics;
    private KeyboardButtonHandler<Direction> keyboardButtonHandler;

    @Override
    public void create() {
        batch = new SpriteBatch();
        treeObstacle = new TreeObstacle(TREE_COORDINATES);
        movementEnvironment = new GameField(LEVEL_WIDTH, LEVEL_HEIGHT, List.of(treeObstacle));
        gameFieldGraphics = new GameFieldGraphics(batch);
        treeObstacleGraphics = new TreeObstacleGraphics(gameFieldGraphics.groundLayer(), treeObstacle);
        playerTank = new Tank(INITIAL_PLAYER_COORDINATES);
        playerTankGraphics = new TankGraphics(playerTank);
        keyboardButtonHandler = new KeyboardButtonHandler<>(new GdxKeyState());
        for (Direction direction : Direction.values()) {
            keyboardButtonHandler.addBinding(direction, direction.keyCodes());
        }
    }

    @Override
    public void render() {
        // clear the screen
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        // get time passed since the last render
        float deltaTime = Gdx.graphics.getDeltaTime();

        keyboardButtonHandler.findPressedAction()
                .ifPresent(direction -> playerTank.tryStartMove(direction, movementEnvironment));
        playerTank.update(deltaTime, MOVEMENT_SPEED);

        // render each tile of the level
        gameFieldGraphics.render();

        // start recording all drawing commands
        batch.begin();

        // render player
        playerTankGraphics.render(batch, gameFieldGraphics.tileMovement());

        // render tree obstacle
        treeObstacleGraphics.render(batch);

        // submit all drawing requests
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        // do not react to window resizing
    }

    @Override
    public void pause() {
        // game doesn't get paused
    }

    @Override
    public void resume() {
        // game doesn't get paused
    }

    @Override
    public void dispose() {
        // dispose of all the native resources (classes which implement com.badlogic.gdx.utils.Disposable)
        treeObstacleGraphics.dispose();
        playerTankGraphics.dispose();
        gameFieldGraphics.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
