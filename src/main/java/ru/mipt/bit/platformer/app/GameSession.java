package ru.mipt.bit.platformer.app;

import ru.mipt.bit.platformer.ai.EnemyTankAi;
import ru.mipt.bit.platformer.command.TankMoveService;
import ru.mipt.bit.platformer.graphics.GameWorldGraphics;
import ru.mipt.bit.platformer.input.KeyboardButtonHandler;
import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameWorld;
import ru.mipt.bit.platformer.ui.HealthBarsVisibility;

public class GameSession {
    private final GameWorld gameWorld;
    private final GameWorldGraphics gameWorldGraphics;
    private final KeyboardButtonHandler<Direction> keyboardButtonHandler;
    private final TankMoveService tankMoveService;
    private final EnemyTankAi enemyTankAi;
    private final HealthBarsVisibility healthBarsVisibility;

    public GameSession(
            GameWorld gameWorld,
            GameWorldGraphics gameWorldGraphics,
            KeyboardButtonHandler<Direction> keyboardButtonHandler,
            TankMoveService tankMoveService,
            EnemyTankAi enemyTankAi,
            HealthBarsVisibility healthBarsVisibility
    ) {
        this.gameWorld = gameWorld;
        this.gameWorldGraphics = gameWorldGraphics;
        this.keyboardButtonHandler = keyboardButtonHandler;
        this.tankMoveService = tankMoveService;
        this.enemyTankAi = enemyTankAi;
        this.healthBarsVisibility = healthBarsVisibility;
    }

    public GameWorld gameWorld() {
        return gameWorld;
    }

    public GameWorldGraphics gameWorldGraphics() {
        return gameWorldGraphics;
    }

    public KeyboardButtonHandler<Direction> keyboardButtonHandler() {
        return keyboardButtonHandler;
    }

    public TankMoveService tankMoveService() {
        return tankMoveService;
    }

    public EnemyTankAi enemyTankAi() {
        return enemyTankAi;
    }

    public HealthBarsVisibility healthBarsVisibility() {
        return healthBarsVisibility;
    }
}
