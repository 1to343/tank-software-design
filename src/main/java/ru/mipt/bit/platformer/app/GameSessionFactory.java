package ru.mipt.bit.platformer.app;

import com.badlogic.gdx.graphics.g2d.Batch;
import org.springframework.beans.factory.ObjectProvider;
import ru.mipt.bit.platformer.ai.EnemyTankAi;
import ru.mipt.bit.platformer.ai.RandomTankSpawner;
import ru.mipt.bit.platformer.command.TankMoveService;
import ru.mipt.bit.platformer.graphics.GameFieldGraphics;
import ru.mipt.bit.platformer.graphics.GameWorldGraphics;
import ru.mipt.bit.platformer.input.GdxKeyState;
import ru.mipt.bit.platformer.input.KeyboardButtonHandler;
import ru.mipt.bit.platformer.level.FileLevelLayoutFactory;
import ru.mipt.bit.platformer.level.LevelLayout;
import ru.mipt.bit.platformer.level.RandomLevelLayoutFactory;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.model.Tank;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;

import java.util.List;

public class GameSessionFactory {
    private static final int DEFAULT_LEVEL_WIDTH = 10;
    private static final int DEFAULT_LEVEL_HEIGHT = 8;
    private static final int RANDOM_TREES_COUNT = 10;
    private static final int RANDOM_ENEMY_TANKS_COUNT = 3;
    private static final String LEVEL_MODE_FILE = "file";
    private static final String LEVEL_MODE_RANDOM = "random";
    private static final String LEVEL_MODE_PROPERTY = "level.mode";

    private final FileLevelLayoutFactory fileLevelLayoutFactory;
    private final RandomLevelLayoutFactory randomLevelLayoutFactory;
    private final RandomTankSpawner randomTankSpawner;
    private final EnemyTankAi enemyTankAi;
    private final GdxKeyState gdxKeyState;
    private final ObjectProvider<HealthBarsVisibility> healthBarsVisibilityProvider;

    public GameSessionFactory(
            FileLevelLayoutFactory fileLevelLayoutFactory,
            RandomLevelLayoutFactory randomLevelLayoutFactory,
            RandomTankSpawner randomTankSpawner,
            EnemyTankAi enemyTankAi,
            GdxKeyState gdxKeyState,
            ObjectProvider<HealthBarsVisibility> healthBarsVisibilityProvider
    ) {
        this.fileLevelLayoutFactory = fileLevelLayoutFactory;
        this.randomLevelLayoutFactory = randomLevelLayoutFactory;
        this.randomTankSpawner = randomTankSpawner;
        this.enemyTankAi = enemyTankAi;
        this.gdxKeyState = gdxKeyState;
        this.healthBarsVisibilityProvider = healthBarsVisibilityProvider;
    }

    public GameSession create(Batch batch) {
        HealthBarsVisibility healthBarsVisibility = healthBarsVisibilityProvider.getObject();
        LevelLayout levelLayout = createLevelLayout();
        GameField gameField = new GameField(levelLayout.width(), levelLayout.height(), levelLayout.treeObstacles());
        Tank playerTank = new Tank(levelLayout.playerStartCoordinates());
        List<Tank> enemyTanks = randomTankSpawner.spawnEnemies(gameField, levelLayout.playerStartCoordinates(), RANDOM_ENEMY_TANKS_COUNT);

        GameWorld gameWorld = new GameWorld(gameField, playerTank, enemyTanks);
        GameWorldGraphics gameWorldGraphics = new GameWorldGraphics(new GameFieldGraphics(batch), healthBarsVisibility);
        gameWorldGraphics.bind(gameWorld);

        KeyboardButtonHandler<Direction> keyboardHandler = new KeyboardButtonHandler<>(gdxKeyState);
        for (Direction direction : Direction.values()) {
            keyboardHandler.addBinding(direction, direction.keyCodes());
        }

        TankMoveService tankMoveService = new TankMoveService(gameField, gameWorld.allTanks());
        return new GameSession(gameWorld, gameWorldGraphics, keyboardHandler, tankMoveService, enemyTankAi, healthBarsVisibility);
    }

    private LevelLayout createLevelLayout() {
        String levelMode = System.getProperty(LEVEL_MODE_PROPERTY, LEVEL_MODE_FILE);
        if (LEVEL_MODE_RANDOM.equalsIgnoreCase(levelMode)) {
            return randomLevelLayoutFactory.createLevelLayout();
        }
        return fileLevelLayoutFactory.createLevelLayout();
    }
}
