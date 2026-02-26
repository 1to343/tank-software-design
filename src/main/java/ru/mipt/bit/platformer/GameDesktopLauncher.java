package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.mipt.bit.platformer.ai.EnemyTankAi;
import ru.mipt.bit.platformer.app.GameSession;
import ru.mipt.bit.platformer.app.GameSessionFactory;
import ru.mipt.bit.platformer.ai.RandomTankSpawner;
import ru.mipt.bit.platformer.command.GameCommand;
import ru.mipt.bit.platformer.command.MoveTankCommand;
import ru.mipt.bit.platformer.command.ShootTankCommand;
import ru.mipt.bit.platformer.command.TankMoveService;
import ru.mipt.bit.platformer.command.ToggleHealthBarsCommand;
import ru.mipt.bit.platformer.graphics.GameWorldGraphics;
import ru.mipt.bit.platformer.config.SpringAppConfig;
import ru.mipt.bit.platformer.input.GdxKeyState;
import ru.mipt.bit.platformer.input.KeyboardButtonHandler;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;

import java.util.ArrayList;
import java.util.List;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {

    private static final float MOVEMENT_SPEED = 0.4f;

    private Batch batch;
    private AnnotationConfigApplicationContext springContext;
    private GameWorld gameWorld;
    private GameWorldGraphics gameWorldGraphics;
    private KeyboardButtonHandler<Direction> keyboardButtonHandler;
    private TankMoveService tankMoveService;
    private EnemyTankAi enemyTankAi;
    private HealthBarsVisibility healthBarsVisibility;

    @Override
    public void create() {
        batch = new SpriteBatch();
        springContext = new AnnotationConfigApplicationContext(SpringAppConfig.class);
        GameSessionFactory gameSessionFactory = springContext.getBean(GameSessionFactory.class);
        GameSession gameSession = gameSessionFactory.create(batch);

        gameWorld = gameSession.gameWorld();
        gameWorldGraphics = gameSession.gameWorldGraphics();
        keyboardButtonHandler = gameSession.keyboardButtonHandler();
        tankMoveService = gameSession.tankMoveService();
        enemyTankAi = gameSession.enemyTankAi();
        healthBarsVisibility = gameSession.healthBarsVisibility();
    }

    @Override
    public void render() {
        // clear the screen
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        // get time passed since the last render
        float deltaTime = Gdx.graphics.getDeltaTime();

        List<GameCommand> commands = createCommandsForFrame();
        for (GameCommand command : commands) {
            command.execute();
        }
        gameWorld.tick(deltaTime, MOVEMENT_SPEED);

        // render each tile of the level
        gameWorldGraphics.renderGround();

        // start recording all drawing commands
        batch.begin();

        gameWorldGraphics.renderObjects(batch);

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
        gameWorldGraphics.dispose();
        batch.dispose();
        if (springContext != null) {
            springContext.close();
        }
    }

    private List<GameCommand> createCommandsForFrame() {
        List<GameCommand> commands = new ArrayList<>();
        keyboardButtonHandler.findPressedAction()
                .ifPresent(direction -> commands.add(new MoveTankCommand(tankMoveService, gameWorld.playerTank(), direction)));
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            commands.add(new ShootTankCommand(gameWorld, gameWorld.playerTank()));
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
            commands.add(new ToggleHealthBarsCommand(healthBarsVisibility));
        }
        commands.addAll(enemyTankAi.createCommands(gameWorld.enemyTanks(), tankMoveService, gameWorld));
        return commands;
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
