package ru.mipt.bit.platformer.command;

import ru.mipt.bit.platformer.model.Direction;
import ru.mipt.bit.platformer.model.GameField;
import ru.mipt.bit.platformer.model.Tank;

import java.util.Collection;

public class TankMoveService {
    private final GameField gameField;
    private final Collection<Tank> tanks;

    public TankMoveService(GameField gameField, Collection<Tank> tanks) {
        this.gameField = gameField;
        this.tanks = tanks;
    }

    public void move(Tank tank, Direction direction) {
        tank.tryStartMove(direction, new TankMovementEnvironment(gameField, tanks, tank));
    }
}
