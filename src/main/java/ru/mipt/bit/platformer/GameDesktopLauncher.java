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
import ru.mipt.bit.platformer.level.FileLevelLayoutFactory;
import ru.mipt.bit.platformer.level.LevelLayout;
import ru.mipt.bit.platformer.level.LevelLayoutFactory;
import ru.mipt.bit.platformer.level.RandomLevelLayoutFactory;
import ru.mipt.bit.platformer.level.TextLevelLayoutParser;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.MovementEnvironment;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {

    private static final float MOVEMENT_SPEED = 0.4f;
    private static final int DEFAULT_LEVEL_WIDTH = 10;
    private static final int DEFAULT_LEVEL_HEIGHT = 8;
    private static final int RANDOM_TREES_COUNT = 10;
    private static final String LEVEL_MODE_FILE = "file";
    private static final String LEVEL_MODE_RANDOM = "random";
    private static final String LEVEL_MODE_PROPERTY = "level.mode";
    private static final String LEVEL_FILE_RESOURCE = "levels/level-4.txt";

    private Batch batch;
    private MovementEnvironment movementEnvironment;
    private GameFieldGraphics gameFieldGraphics;
    private Tank playerTank;
    private TankGraphics playerTankGraphics;
    private List<TreeObstacleGraphics> treeObstacleGraphicsList;
    private KeyboardButtonHandler<Direction> keyboardButtonHandler;

    @Override
    public void create() {
        batch = new SpriteBatch();
        LevelLayout levelLayout = createLevelLayout();
        movementEnvironment = new GameField(levelLayout.width(), levelLayout.height(), levelLayout.treeObstacles());
        gameFieldGraphics = new GameFieldGraphics(batch);
        treeObstacleGraphicsList = new ArrayList<>();
        for (TreeObstacle treeObstacle : levelLayout.treeObstacles()) {
            treeObstacleGraphicsList.add(new TreeObstacleGraphics(gameFieldGraphics.groundLayer(), treeObstacle));
        }
        playerTank = new Tank(levelLayout.playerStartCoordinates());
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
        for (TreeObstacleGraphics treeObstacleGraphics : treeObstacleGraphicsList) {
            treeObstacleGraphics.render(batch);
        }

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
        for (TreeObstacleGraphics treeObstacleGraphics : treeObstacleGraphicsList) {
            treeObstacleGraphics.dispose();
        }
        playerTankGraphics.dispose();
        gameFieldGraphics.dispose();
        batch.dispose();
    }

    private LevelLayout createLevelLayout() {
        String levelMode = System.getProperty(LEVEL_MODE_PROPERTY, LEVEL_MODE_FILE);
        LevelLayoutFactory factory;
        if (LEVEL_MODE_RANDOM.equalsIgnoreCase(levelMode)) {
            factory = new RandomLevelLayoutFactory(
                    DEFAULT_LEVEL_WIDTH,
                    DEFAULT_LEVEL_HEIGHT,
                    RANDOM_TREES_COUNT,
                    new Random()
            );
        } else {
            factory = new FileLevelLayoutFactory(LEVEL_FILE_RESOURCE, new TextLevelLayoutParser());
        }
        return factory.createLevelLayout();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
