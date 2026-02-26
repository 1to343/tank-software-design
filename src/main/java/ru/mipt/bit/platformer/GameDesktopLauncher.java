package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.input.KeyboardMovementInput;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.model.TreeObstacle;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {

    private static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;
    private GameField gameField;
    private Tank playerTank;
    private TreeObstacle treeObstacle;
    private KeyboardMovementInput keyboardMovementInput;

    @Override
    public void create() {
        batch = new SpriteBatch();
        gameField = new GameField(batch);
        playerTank = new Tank(new GridPoint2(1, 1));
        treeObstacle = new TreeObstacle(gameField.groundLayer(), new GridPoint2(1, 3));
        keyboardMovementInput = new KeyboardMovementInput();
    }

    @Override
    public void render() {
        // clear the screen
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        // get time passed since the last render
        float deltaTime = Gdx.graphics.getDeltaTime();

        keyboardMovementInput.findPressedDirection()
                .ifPresent(direction -> playerTank.tryStartMove(direction, treeObstacle.coordinates()));
        playerTank.update(deltaTime, MOVEMENT_SPEED, gameField.tileMovement());

        // render each tile of the level
        gameField.render();

        // start recording all drawing commands
        batch.begin();

        // render player
        playerTank.render(batch);

        // render tree obstacle
        treeObstacle.render(batch);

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
        treeObstacle.dispose();
        playerTank.dispose();
        gameField.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
